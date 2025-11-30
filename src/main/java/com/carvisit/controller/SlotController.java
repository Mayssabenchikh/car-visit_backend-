package com.carvisit.controller;

import com.carvisit.dto.DateVisiteDTO;
import com.carvisit.dto.SlotCreateRequest;
import com.carvisit.service.DateVisiteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/centers/{centerId}/slots")
@CrossOrigin(origins = "http://localhost:3000")
public class SlotController {
    
    @Autowired
    private DateVisiteService dateVisiteService;
    
    @PostMapping
    @PreAuthorize("hasRole('CENTER')")
    public ResponseEntity<DateVisiteDTO> createSlot(
            @PathVariable Long centerId,
            @Valid @RequestBody SlotCreateRequest request) {
        try {
            DateVisiteDTO slot = dateVisiteService.createSlot(centerId, request.getDate());
            return ResponseEntity.ok(slot);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<DateVisiteDTO>> getSlotsByCenter(@PathVariable Long centerId) {
        return ResponseEntity.ok(dateVisiteService.getSlotsByCenter(centerId));
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('CENTER')")
    public ResponseEntity<Void> deleteSlot(@PathVariable Long id) {
        try {
            dateVisiteService.deleteSlot(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

