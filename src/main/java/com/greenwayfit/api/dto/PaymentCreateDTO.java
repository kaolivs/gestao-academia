package com.greenwayfit.api.dto;

import com.greenwayfit.domain.entity.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class PaymentCreateDTO {
    @NotNull
    private Long studentId;
    @NotNull
    private BigDecimal amount;
    private PaymentStatus status;
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
}
