package com.greenwayfit.api.controller;

import com.greenwayfit.api.dto.TrainingCreateDTO;
import com.greenwayfit.api.dto.TrainingOutDTO;
import com.greenwayfit.api.dto.TrainingUpdateDTO;
import com.greenwayfit.domain.service.TrainingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net URI;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1/trainings")
@Tag(name = "Treinos", description = "Gerenciamento de treinos")
public class TrainingController {
    private final TrainingService trainingService;
    public TrainingController(TrainingService trainingService) {
        this.trainingService = trainingService;
    }
    @PostMapping
    @Operation(summary = "Criar treino", description = "Cadastra um novo treino")
    public ResponseEntity<TrainingOutDTO> create(@Valid @RequestBody TrainingCreateDTO dto, UriComponentsBuilder uriBuilder) {
        TrainingOutDTO out = trainingService.create(dto);
        URI uri = uriBuilder.path("/api/v1/trainings/{id}").buildAndExpand(out.getId()).toUri();
        return ResponseEntity.created(uri).body(out);
    }
    @GetMapping
    @Operation(summary = "Listar treinos", description = "Lista todos os treinos")
    public ResponseEntity<List<TrainingOutDTO>> list() {
        return ResponseEntity.ok(trainingService.list());
    }
    @GetMapping("/{id}")
    @Operation(summary = "Buscar treino", description = "Busca um treino pelo ID")
    public ResponseEntity<TrainingOutDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(trainingService.get(id));
    }
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar treino", description = "Atualiza um treino")
    public ResponseEntity<TrainingOutDTO> update(@PathVariable Long id, @Valid @RequestBody TrainingUpdateDTO dto) {
        return ResponseEntity.ok(trainingService.update(id, dto));
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "Remover treino", description = "Remove um treino não associado a alunos")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        trainingService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
