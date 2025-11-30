package com.carvisit.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarDTO {
    private Long id;
    private Long userId;
    private String matricule;
    private Integer ageVoiture;
    private String modele;
}

