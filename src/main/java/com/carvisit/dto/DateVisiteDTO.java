package com.carvisit.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DateVisiteDTO {
    private Long id;
    private Long centerId;
    private LocalDateTime date;
}

