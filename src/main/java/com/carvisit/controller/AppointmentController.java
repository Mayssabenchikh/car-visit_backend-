package com.carvisit.controller;

import com.carvisit.dto.AdminAppointmentCreateRequest;
import com.carvisit.dto.AppointmentCreateRequest;
import com.carvisit.dto.AppointmentDTO;
import com.carvisit.dto.StatusUpdateRequest;
import com.carvisit.model.Role;
import com.carvisit.service.AppointmentService;
import com.carvisit.service.AuthHelperService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "http://localhost:3000")
public class AppointmentController {
    
    @Autowired
    private AppointmentService appointmentService;
    
    @Autowired
    private AuthHelperService authHelperService;
    
    @PostMapping
    public ResponseEntity<AppointmentDTO> createAppointment(@Valid @RequestBody AppointmentCreateRequest request) {
        try {
            Long userId = authHelperService.getCurrentUserId();
            AppointmentDTO appointment = appointmentService.createAppointment(userId, request);
            return ResponseEntity.ok(appointment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<AppointmentDTO>> getAppointments() {
        try {
            Role role = authHelperService.getCurrentUser().getRole();
            List<AppointmentDTO> appointments;
            
            if (role == Role.ADMIN) {
                appointments = appointmentService.getAllAppointments();
            } else if (role == Role.CENTER) {
                com.carvisit.model.User user = authHelperService.getCurrentUser();
                if (user.getCenter() == null) {
                    throw new RuntimeException("Center user must be associated with a center");
                }
                Long centerId = user.getCenter().getId();
                appointments = appointmentService.getAppointmentsByCenter(centerId);
            } else {
                Long userId = authHelperService.getCurrentUserId();
                appointments = appointmentService.getAppointmentsByUser(userId);
            }
            
            return ResponseEntity.ok(appointments);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('CENTER') or hasRole('ADMIN')")
    public ResponseEntity<AppointmentDTO> updateAppointmentStatus(
            @PathVariable Long id,
            @Valid @RequestBody StatusUpdateRequest request) {
        try {
            AppointmentDTO appointment = appointmentService.updateAppointmentStatus(id, request.getStatus());
            return ResponseEntity.ok(appointment);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AppointmentDTO> createAppointmentAsAdmin(@Valid @RequestBody AdminAppointmentCreateRequest request) {
        try {
            AppointmentDTO appointment = appointmentService.createAppointmentAsAdmin(request);
            return ResponseEntity.ok(appointment);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        try {
            appointmentService.deleteAppointment(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}


