package com.carvisit.service;

import com.carvisit.dto.CarCreateRequest;
import com.carvisit.dto.CarDTO;
import com.carvisit.model.Car;
import com.carvisit.model.User;
import com.carvisit.repository.CarRepository;
import com.carvisit.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarService {
    
    @Autowired
    private CarRepository carRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Transactional
    public CarDTO createCar(Long userId, CarCreateRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Car car = new Car();
        car.setUser(user);
        car.setMatricule(request.getMatricule());
        car.setAgeVoiture(request.getAgeVoiture());
        car.setModele(request.getModele());
        
        car = carRepository.save(car);
        return toDTO(car);
    }
    
    public List<CarDTO> getCarsByUser(Long userId) {
        return carRepository.findByUserId(userId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<CarDTO> getAllCars() {
        return carRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public CarDTO getCarById(Long id) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));
        return toDTO(car);
    }
    
    @Transactional
    public CarDTO updateCar(Long id, CarCreateRequest request) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));
        
        car.setMatricule(request.getMatricule());
        car.setAgeVoiture(request.getAgeVoiture());
        car.setModele(request.getModele());
        
        car = carRepository.save(car);
        return toDTO(car);
    }
    
    @Transactional
    public void deleteCar(Long id) {
        if (!carRepository.existsById(id)) {
            throw new RuntimeException("Car not found");
        }
        carRepository.deleteById(id);
    }
    
    private CarDTO toDTO(Car car) {
        CarDTO dto = new CarDTO();
        dto.setId(car.getId());
        dto.setUserId(car.getUser().getId());
        dto.setMatricule(car.getMatricule());
        dto.setAgeVoiture(car.getAgeVoiture());
        dto.setModele(car.getModele());
        return dto;
    }
}

