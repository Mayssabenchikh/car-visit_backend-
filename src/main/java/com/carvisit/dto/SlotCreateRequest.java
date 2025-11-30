package com.carvisit.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SlotCreateRequest {
    @NotNull
    private LocalDateTime date;
}

