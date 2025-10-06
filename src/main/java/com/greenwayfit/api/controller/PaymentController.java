package com.greenwayfit.api.controller;

import com.greenwayfit.api.dto.PaymentCreateDTO;
import com.greenwayfit.api.dto.PaymentOutDTO;
import com.greenwayfit.domain.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1/payments")
@Tag(name = "Pagamentos", description = "Registro de pagamentos")
public class PaymentController {
    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    @PostMapping
    @Operation(summary = "Registrar pagamento", description = "Registra um novo pagamento para um aluno")
    public ResponseEntity<PaymentOutDTO> create(@Valid @RequestBody PaymentCreateDTO dto, UriComponentsBuilder uriBuilder) {
        PaymentOutDTO out = paymentService.create(dto);
        URI uri = uriBuilder.path("/api/v1/payments/{id}").buildAndExpand(out.getId()).toUri();
        return ResponseEntity.created(uri).body(out);
    }
    @GetMapping
    @Operation(summary = "Listar pagamentos", description = "Lista todos os pagamentos")
    public ResponseEntity<List<PaymentOutDTO>> list() {
        return ResponseEntity.ok(paymentService.list());
    }
    @GetMapping("/{id}")
    @Operation(summary = "Buscar pagamento", description = "Busca um pagamento pelo ID")
    public ResponseEntity<PaymentOutDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.get(id));
    }
}
