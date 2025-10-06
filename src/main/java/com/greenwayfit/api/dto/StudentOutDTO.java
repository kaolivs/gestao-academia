package com.greenwayfit.api.dto;

import java.util.Set;

public class StudentOutDTO {
    private Long id;
    private String name;
    private boolean active;
    private Long planId;
    private String planName;
    private Set<Long> trainingIds;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }
    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }
    public Set<Long> getTrainingIds() { return trainingIds; }
    public void setTrainingIds(Set<Long> trainingIds) { this.trainingIds = trainingIds; }
}
