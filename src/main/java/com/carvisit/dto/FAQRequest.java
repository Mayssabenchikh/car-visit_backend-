package com.carvisit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class FAQRequest {
    @NotBlank(message = "Question is required")
    @Size(max = 500, message = "Question cannot exceed 500 characters")
    private String question;

    @NotBlank(message = "Answer is required")
    @Size(max = 2000, message = "Answer cannot exceed 2000 characters")
    private String answer;

    private Integer displayOrder = 0;

    private Boolean active = true;
}

