package com.carvisit.controller;

import com.carvisit.dto.CarCreateRequest;
import com.carvisit.dto.CarDTO;
import com.carvisit.model.Role;
import com.carvisit.service.AuthHelperService;
import com.carvisit.service.CarService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@CrossOrigin(origins = "http://localhost:3000")
public class CarController {
    
    @Autowired
    private CarService carService;
    
    @Autowired
    private AuthHelperService authHelperService;
    
    @PostMapping
    public ResponseEntity<CarDTO> createCar(@Valid @RequestBody CarCreateRequest request) {
        try {
            Long userId = authHelperService.getCurrentUserId();
            CarDTO car = carService.createCar(userId, request);
            return ResponseEntity.ok(car);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<CarDTO>> getCars() {
        try {
            Role role = authHelperService.getCurrentUser().getRole();
            if (role == Role.ADMIN) {
                return ResponseEntity.ok(carService.getAllCars());
            } else {
                Long userId = authHelperService.getCurrentUserId();
                return ResponseEntity.ok(carService.getCarsByUser(userId));
            }
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CarDTO> getCarById(@PathVariable Long id) {
        try {
            CarDTO car = carService.getCarById(id);
            return ResponseEntity.ok(car);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CarDTO> updateCar(
            @PathVariable Long id,
            @Valid @RequestBody CarCreateRequest request) {
        try {
            CarDTO car = carService.updateCar(id, request);
            return ResponseEntity.ok(car);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        try {
            carService.deleteCar(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

