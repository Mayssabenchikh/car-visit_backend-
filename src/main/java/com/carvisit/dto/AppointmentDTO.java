package com.carvisit.dto;

import com.carvisit.model.AppointmentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentDTO {
    private Long id;
    private Long userId;
    private String userName;
    private Long centerId;
    private String centerName;
    private Long carId;
    private String carMatricule;
    private Long dateVisiteId;
    private LocalDateTime dateVisite;
    private AppointmentStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

