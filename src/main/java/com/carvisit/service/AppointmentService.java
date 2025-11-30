package com.carvisit.service;

import com.carvisit.dto.AdminAppointmentCreateRequest;
import com.carvisit.dto.AppointmentCreateRequest;
import com.carvisit.dto.AppointmentDTO;
import com.carvisit.model.*;
import com.carvisit.repository.AppointmentRepository;
import com.carvisit.repository.CarRepository;
import com.carvisit.repository.CenterRepository;
import com.carvisit.repository.DateVisiteRepository;
import com.carvisit.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentService {
    
    @Autowired
    private AppointmentRepository appointmentRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CenterRepository centerRepository;
    
    @Autowired
    private CarRepository carRepository;
    
    @Autowired
    private DateVisiteRepository dateVisiteRepository;
    
    @Transactional
    public AppointmentDTO createAppointment(Long userId, AppointmentCreateRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Center center = centerRepository.findById(request.getCenterId())
                .orElseThrow(() -> new RuntimeException("Center not found"));
        
        Car car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));
        
        if (!car.getUser().getId().equals(userId)) {
            throw new RuntimeException("Car does not belong to user");
        }
        
        DateVisite dateVisite = dateVisiteRepository.findById(request.getDateVisiteId())
                .orElseThrow(() -> new RuntimeException("Date visite not found"));
        
        Appointment appointment = new Appointment();
        appointment.setUser(user);
        appointment.setCenter(center);
        appointment.setCar(car);
        appointment.setDateVisite(dateVisite);
        appointment.setStatus(AppointmentStatus.PENDING);
        
        appointment = appointmentRepository.save(appointment);
        return toDTO(appointment);
    }
    
    public List<AppointmentDTO> getAppointmentsByUser(Long userId) {
        return appointmentRepository.findByUserId(userId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<AppointmentDTO> getAppointmentsByCenter(Long centerId) {
        return appointmentRepository.findByCenterId(centerId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<AppointmentDTO> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public AppointmentDTO createAppointmentAsAdmin(AdminAppointmentCreateRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Center center = centerRepository.findById(request.getCenterId())
                .orElseThrow(() -> new RuntimeException("Center not found"));
        
        Car car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));
        
        if (!car.getUser().getId().equals(request.getUserId())) {
            throw new RuntimeException("Car does not belong to the specified user");
        }
        
        DateVisite dateVisite = dateVisiteRepository.findById(request.getDateVisiteId())
                .orElseThrow(() -> new RuntimeException("Date visite not found"));
        
        Appointment appointment = new Appointment();
        appointment.setUser(user);
        appointment.setCenter(center);
        appointment.setCar(car);
        appointment.setDateVisite(dateVisite);
        appointment.setStatus(AppointmentStatus.PENDING);
        
        appointment = appointmentRepository.save(appointment);
        return toDTO(appointment);
    }
    
    @Transactional
    public AppointmentDTO updateAppointmentStatus(Long id, AppointmentStatus status) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        
        appointment.setStatus(status);
        appointment = appointmentRepository.save(appointment);
        return toDTO(appointment);
    }
    
    @Transactional
    public void deleteAppointment(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new RuntimeException("Appointment not found");
        }
        appointmentRepository.deleteById(id);
    }
    
    private AppointmentDTO toDTO(Appointment appointment) {
        AppointmentDTO dto = new AppointmentDTO();
        dto.setId(appointment.getId());
        dto.setUserId(appointment.getUser().getId());
        dto.setUserName(appointment.getUser().getName());
        dto.setCenterId(appointment.getCenter().getId());
        dto.setCenterName(appointment.getCenter().getName());
        dto.setCarId(appointment.getCar().getId());
        dto.setCarMatricule(appointment.getCar().getMatricule());
        dto.setDateVisiteId(appointment.getDateVisite().getId());
        dto.setDateVisite(appointment.getDateVisite().getDate());
        dto.setStatus(appointment.getStatus());
        dto.setCreatedAt(appointment.getCreatedAt());
        dto.setUpdatedAt(appointment.getUpdatedAt());
        return dto;
    }
}
