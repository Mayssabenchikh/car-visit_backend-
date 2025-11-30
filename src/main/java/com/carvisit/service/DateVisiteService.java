package com.carvisit.service;

import com.carvisit.dto.DateVisiteDTO;
import com.carvisit.model.Center;
import com.carvisit.model.DateVisite;
import com.carvisit.repository.CenterRepository;
import com.carvisit.repository.DateVisiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DateVisiteService {
    
    @Autowired
    private DateVisiteRepository dateVisiteRepository;
    
    @Autowired
    private CenterRepository centerRepository;
    
    @Transactional
    public DateVisiteDTO createSlot(Long centerId, LocalDateTime date) {
        Center center = centerRepository.findById(centerId)
                .orElseThrow(() -> new RuntimeException("Center not found"));
        
        DateVisite dateVisite = new DateVisite();
        dateVisite.setCenter(center);
        dateVisite.setDate(date);
        
        dateVisite = dateVisiteRepository.save(dateVisite);
        return toDTO(dateVisite);
    }
    
    public List<DateVisiteDTO> getSlotsByCenter(Long centerId) {
        return dateVisiteRepository.findByCenterId(centerId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void deleteSlot(Long id) {
        if (!dateVisiteRepository.existsById(id)) {
            throw new RuntimeException("Slot not found");
        }
        dateVisiteRepository.deleteById(id);
    }
    
    public DateVisite getSlotById(Long id) {
        return dateVisiteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
    }
    
    private DateVisiteDTO toDTO(DateVisite dateVisite) {
        DateVisiteDTO dto = new DateVisiteDTO();
        dto.setId(dateVisite.getId());
        dto.setCenterId(dateVisite.getCenter().getId());
        dto.setDate(dateVisite.getDate());
        return dto;
    }
}

