package com.carvisit.dto;

import com.carvisit.model.AppointmentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StatusUpdateRequest {
    @NotNull
    private AppointmentStatus status;
}

