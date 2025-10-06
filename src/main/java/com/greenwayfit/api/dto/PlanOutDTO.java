package com.greenwayfit.api.dto;

import java.math.BigDecimal;

public class PlanOutDTO {
    private Long id;
    private String name;
    private Integer durationMonths;
    private BigDecimal price;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getDurationMonths() { return durationMonths; }
    public void setDurationMonths(Integer durationMonths) { this.durationMonths = durationMonths; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
