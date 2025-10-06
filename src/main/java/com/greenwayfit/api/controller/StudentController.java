package com.greenwayfit.api.controller;

import com.greenwayfit.api.dto.StudentCreateDTO;
import com.greenwayfit.api.dto.StudentOutDTO;
import com.greenwayfit.api.dto.StudentUpdateDTO;
import com.greenwayfit.domain.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1/students")
@Tag(name = "Alunos", description = "Gerenciamento de alunos")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @PostMapping
    @Operation(summary = "Criar aluno", description = "Cadastra um novo aluno")
    public ResponseEntity<StudentOutDTO> create(@Valid @RequestBody StudentCreateDTO dto, UriComponentsBuilder uriBuilder) {
        StudentOutDTO out = studentService.create(dto);
        URI uri = uriBuilder.path("/api/v1/students/{id}").buildAndExpand(out.getId()).toUri();
        return ResponseEntity.created(uri).body(out);
    }
    @GetMapping
    @Operation(summary = "Listar alunos", description = "Lista todos os alunos")
    public ResponseEntity<List<StudentOutDTO>> list() {
        return ResponseEntity.ok(studentService.list());
    }
    @GetMapping("/{id}")
    @Operation(summary = "Buscar aluno", description = "Busca um aluno pelo ID")
    public ResponseEntity<StudentOutDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.get(id));
    }
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar aluno", description = "Atualiza os dados de um aluno")
    public ResponseEntity<StudentOutDTO> update(@PathVariable Long id, @Valid @RequestBody StudentUpdateDTO dto) {
        return ResponseEntity.ok(studentService.update(id, dto));
    }
    @PatchMapping("/{id}/inactivate")
    @Operation(summary = "Inativar aluno", description = "Inativa o aluno")
    public ResponseEntity<Void> inactivate(@PathVariable Long id) {
        studentService.inactivate(id);
        return ResponseEntity.noContent().build();
    }
}
