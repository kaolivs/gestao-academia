package com.greenwayfit.api.dto;

import jakarta.validation.constraints.NotBlank;

public class TrainingCreateDTO {
    @NotBlank
    private String name;
    @NotBlank
    private String description;
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
