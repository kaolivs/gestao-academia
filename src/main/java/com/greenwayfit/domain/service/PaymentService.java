package com.greenwayfit.domain.service;

import com.greenwayfit.api.dto.PaymentCreateDTO;
import com.greenwayfit.api.dto.PaymentOutDTO;
import com.greenwayfit.domain.entity.Payment;
import com.greenwayfit.domain.entity.PaymentStatus;
import com.greenwayfit.domain.entity.Student;
import com.greenwayfit.domain.exception.NotFoundException;
import com.greenwayfit.domain.repository.PaymentRepository;
import com.greenwayfit.domain.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final StudentRepository studentRepository;
    public PaymentService(PaymentRepository paymentRepository, StudentRepository studentRepository) {
        this.paymentRepository = paymentRepository;
        this.studentRepository = studentRepository;
    }
    @Transactional
    public PaymentOutDTO create(PaymentCreateDTO dto) {
        Student s = studentRepository.findById(dto.getStudentId()).orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
        Payment p = new Payment();
        p.setStudent(s);
        p.setAmount(dto.getAmount());
        p.setStatus(dto.getStatus() != null ? dto.getStatus() : PaymentStatus.PENDING);
        p.setDateTime(LocalDateTime.now());
        return toOut(paymentRepository.save(p));
    }
    @Transactional(readOnly = true)
    public List<PaymentOutDTO> list() {
        return paymentRepository.findAll().stream().map(this::toOut).toList();
    }
    @Transactional(readOnly = true)
    public PaymentOutDTO get(Long id) {
        return toOut(paymentRepository.findById(id).orElseThrow(() -> new NotFoundException("Pagamento não encontrado")));
    }
    private PaymentOutDTO toOut(Payment p) {
        PaymentOutDTO o = new PaymentOutDTO();
        o.setId(p.getId());
        o.setStudentId(p.getStudent().getId());
        o.setAmount(p.getAmount());
        o.setStatus(p.getStatus());
        o.setDateTime(p.getDateTime());
        return o;
    }
}
