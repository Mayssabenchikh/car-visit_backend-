package com.carvisit.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CarCreateRequest {
    @NotBlank
    private String matricule;
    
    private Integer ageVoiture;
    
    private String modele;
}

