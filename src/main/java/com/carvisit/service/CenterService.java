package com.carvisit.service;

import com.carvisit.dto.CenterCreateRequest;
import com.carvisit.dto.CenterDTO;
import com.carvisit.model.Center;
import com.carvisit.model.Role;
import com.carvisit.model.User;
import com.carvisit.repository.CenterRepository;
import com.carvisit.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CenterService {
    
    @Autowired
    private CenterRepository centerRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private GeolocationService geolocationService;
    
    @Transactional
    public CenterDTO createCenter(CenterCreateRequest request) {
        // Check if center name already exists
        if (centerRepository.existsByNameIgnoreCase(request.getName())) {
            throw new RuntimeException("Center name already exists");
        }
        
        // Check if email already exists
        if (userRepository.existsByEmail(request.getUserEmail())) {
            throw new RuntimeException("Email already exists");
        }
        
        // Validate password for creation (required)
        if (request.getUserPassword() == null || request.getUserPassword().trim().isEmpty()) {
            throw new RuntimeException("Password is required for creating a center");
        }
        
        // Create user for the center
        User user = new User();
        user.setName(request.getUserName());
        user.setEmail(request.getUserEmail());
        user.setPassword(passwordEncoder.encode(request.getUserPassword()));
        user.setPhone(request.getUserPhone());
        user.setRole(Role.CENTER);
        user = userRepository.save(user);
        
        // Create center
        Center center = new Center();
        center.setName(request.getName());
        center.setAddress(request.getAddress());
        center.setCity(request.getCity());
        
        // Use provided coordinates or get from geolocation service
        if (request.getLatitude() != null && request.getLongitude() != null) {
            center.setLatitude(request.getLatitude());
            center.setLongitude(request.getLongitude());
        } else {
            // Get coordinates from geolocation service
            GeolocationService.Coordinates coords = geolocationService.getCoordinates(
                    request.getAddress(), request.getCity());
            if (coords != null) {
                center.setLatitude(coords.getLatitude());
                center.setLongitude(coords.getLongitude());
            }
        }
        
        // Link user to center
        center.setUser(user);
        
        center = centerRepository.save(center);
        return toDTO(center);
    }
    
    public List<CenterDTO> getAllCenters() {
        return centerRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public CenterDTO getCenterById(Long id) {
        Center center = centerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Center not found"));
        return toDTO(center);
    }
    
    @Transactional
    public CenterDTO updateCenter(Long id, CenterCreateRequest request) {
        Center center = centerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Center not found"));
        
        // Check if center name is being changed and if new name already exists
        if (!center.getName().equalsIgnoreCase(request.getName()) && 
            centerRepository.existsByNameIgnoreCase(request.getName())) {
            throw new RuntimeException("Center name already exists");
        }
        
        center.setName(request.getName());
        center.setAddress(request.getAddress());
        center.setCity(request.getCity());
        
        // Update coordinates
        if (request.getLatitude() != null && request.getLongitude() != null) {
            center.setLatitude(request.getLatitude());
            center.setLongitude(request.getLongitude());
        } else {
            // Get coordinates from geolocation service
            GeolocationService.Coordinates coords = geolocationService.getCoordinates(
                    request.getAddress(), request.getCity());
            if (coords != null) {
                center.setLatitude(coords.getLatitude());
                center.setLongitude(coords.getLongitude());
            }
        }
        
        // Update user information if provided
        if (center.getUser() != null) {
            User user = center.getUser();
            if (request.getUserName() != null && !request.getUserName().isEmpty()) {
                user.setName(request.getUserName());
            }
            if (request.getUserEmail() != null && !request.getUserEmail().isEmpty()) {
                // Check if email is being changed and if new email already exists
                if (!user.getEmail().equals(request.getUserEmail()) && 
                    userRepository.existsByEmail(request.getUserEmail())) {
                    throw new RuntimeException("Email already exists");
                }
                user.setEmail(request.getUserEmail());
            }
            if (request.getUserPassword() != null && !request.getUserPassword().isEmpty()) {
                user.setPassword(passwordEncoder.encode(request.getUserPassword()));
            }
            if (request.getUserPhone() != null) {
                user.setPhone(request.getUserPhone());
            }
            userRepository.save(user);
        }
        
        center = centerRepository.save(center);
        return toDTO(center);
    }
    
    @Transactional
    public void deleteCenter(Long id) {
        Center center = centerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Center not found"));
        
        // Delete the associated user (cascade will handle it, but we do it explicitly for clarity)
        if (center.getUser() != null) {
            userRepository.delete(center.getUser());
        }
        
        centerRepository.deleteById(id);
    }
    
    private CenterDTO toDTO(Center center) {
        CenterDTO dto = new CenterDTO();
        dto.setId(center.getId());
        dto.setName(center.getName());
        dto.setAddress(center.getAddress());
        dto.setCity(center.getCity());
        dto.setLatitude(center.getLatitude());
        dto.setLongitude(center.getLongitude());
        return dto;
    }
}

