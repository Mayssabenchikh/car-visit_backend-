package com.carvisit.controller;

import com.carvisit.dto.CenterCreateRequest;
import com.carvisit.dto.CenterDTO;
import com.carvisit.service.CenterService;
import com.carvisit.service.AuthHelperService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/centers")
@CrossOrigin(origins = "http://localhost:3000")
public class CenterController {
    
    @Autowired
    private CenterService centerService;
    
    @Autowired
    private AuthHelperService authHelperService;
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CenterDTO> createCenter(@Valid @RequestBody CenterCreateRequest request) {
        try {
            CenterDTO center = centerService.createCenter(request);
            return ResponseEntity.ok(center);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<CenterDTO>> getAllCenters() {
        return ResponseEntity.ok(centerService.getAllCenters());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CenterDTO> getCenterById(@PathVariable Long id) {
        try {
            CenterDTO center = centerService.getCenterById(id);
            return ResponseEntity.ok(center);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('CENTER')")
    public ResponseEntity<CenterDTO> updateCenter(@PathVariable Long id, @Valid @RequestBody CenterCreateRequest request) {
        try {
            CenterDTO center = centerService.updateCenter(id, request);
            return ResponseEntity.ok(center);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/my-center")
    @PreAuthorize("hasRole('CENTER')")
    public ResponseEntity<CenterDTO> getMyCenter() {
        try {
            com.carvisit.model.User user = authHelperService.getCurrentUser();
            if (user.getCenter() == null) {
                return ResponseEntity.notFound().build();
            }
            CenterDTO center = centerService.getCenterById(user.getCenter().getId());
            return ResponseEntity.ok(center);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/my-center")
    @PreAuthorize("hasRole('CENTER')")
    public ResponseEntity<CenterDTO> updateMyCenter(@Valid @RequestBody CenterCreateRequest request) {
        try {
            com.carvisit.model.User user = authHelperService.getCurrentUser();
            if (user.getCenter() == null) {
                return ResponseEntity.notFound().build();
            }
            CenterDTO center = centerService.updateCenter(user.getCenter().getId(), request);
            return ResponseEntity.ok(center);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCenter(@PathVariable Long id) {
        try {
            centerService.deleteCenter(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

