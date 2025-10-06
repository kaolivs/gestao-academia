package com.greenwayfit.api.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.Set;

public class StudentCreateDTO {
    @NotBlank
    private String name;
    private Long planId;
    private Set<Long> trainingIds;
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }
    public Set<Long> getTrainingIds() { return trainingIds; }
    public void setTrainingIds(Set<Long> trainingIds) { this.trainingIds = trainingIds; }
}
