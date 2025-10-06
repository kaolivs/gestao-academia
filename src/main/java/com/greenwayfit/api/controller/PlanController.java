package com.greenwayfit.api.controller;

import com.greenwayfit.api.dto.PlanCreateDTO;
import com.greenwayfit.api.dto.PlanOutDTO;
import com.greenwayfit.api.dto.PlanUpdateDTO;
import com.greenwayfit.domain.service.PlanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1/plans")
@Tag(name = "Planos", description = "Gerenciamento de planos")
public class PlanController {
    private final PlanService planService;
    public PlanController(PlanService planService) {
        this.planService = planService;
    }
    @PostMapping
    @Operation(summary = "Criar plano", description = "Cadastra um novo plano")
    public ResponseEntity<PlanOutDTO> create(@Valid @RequestBody PlanCreateDTO dto, UriComponentsBuilder uriBuilder) {
        PlanOutDTO out = planService.create(dto);
        URI uri = uriBuilder.path("/api/v1/plans/{id}").buildAndExpand(out.getId()).toUri();
        return ResponseEntity.created(uri).body(out);
    }
    @GetMapping
    @Operation(summary = "Listar planos", description = "Lista todos os planos")
    public ResponseEntity<List<PlanOutDTO>> list() {
        return ResponseEntity.ok(planService.list());
    }
    @GetMapping("/{id}")
    @Operation(summary = "Buscar plano", description = "Busca um plano pelo ID")
    public ResponseEntity<PlanOutDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(planService.get(id));
    }
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar plano", description = "Atualiza um plano")
    public ResponseEntity<PlanOutDTO> update(@PathVariable Long id, @Valid @RequestBody PlanUpdateDTO dto) {
        return ResponseEntity.ok(planService.update(id, dto));
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "Remover plano", description = "Remove um plano")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        planService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
