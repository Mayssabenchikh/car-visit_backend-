package com.carvisit.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdminAppointmentCreateRequest {
    @NotNull
    private Long userId;
    
    @NotNull
    private Long centerId;
    
    @NotNull
    private Long carId;
    
    @NotNull
    private Long dateVisiteId;
}

