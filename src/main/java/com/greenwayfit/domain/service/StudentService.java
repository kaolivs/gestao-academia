package com.greenwayfit.domain.service;

import com.greenwayfit.api.dto.StudentCreateDTO;
import com.greenwayfit.api.dto.StudentOutDTO;
import com.greenwayfit.api.dto.StudentUpdateDTO;
import com.greenwayfit.domain.entity.Plan;
import com.greenwayfit.domain.entity.Student;
import com.greenwayfit.domain.entity.Training;
import com.greenwayfit.domain.exception.NotFoundException;
import com.greenwayfit.domain.repository.PlanRepository;
import com.greenwayfit.domain.repository.StudentRepository;
import com.greenwayfit.domain.repository.TrainingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final PlanRepository planRepository;
    private final TrainingRepository trainingRepository;
    public StudentService(StudentRepository studentRepository, PlanRepository planRepository, TrainingRepository trainingRepository) {
        this.studentRepository = studentRepository;
        this.planRepository = planRepository;
        this.trainingRepository = trainingRepository;
    }
    @Transactional
    public StudentOutDTO create(StudentCreateDTO dto) {
        Student s = new Student();
        s.setName(dto.getName());
        if (dto.getPlanId() != null) {
            Plan p = planRepository.findById(dto.getPlanId()).orElseThrow(() -> new NotFoundException("Plano não encontrado"));
            s.setPlan(p);
        }
        if (dto.getTrainingIds() != null && !dto.getTrainingIds().isEmpty()) {
            Set<Training> trainings = dto.getTrainingIds().stream().map(id -> trainingRepository.findById(id)
                    .orElseThrow(() -> new NotFoundException("Treino não encontrado"))).collect(Collectors.toSet());
            s.setTrainings(trainings);
        }
        Student saved = studentRepository.save(s);
        return toOut(saved);
    }
    @Transactional(readOnly = true)
    public List<StudentOutDTO> list() {
        return studentRepository.findAll().stream().map(this::toOut).toList();
    }
    @Transactional(readOnly = true)
    public StudentOutDTO get(Long id) {
        return toOut(studentRepository.findById(id).orElseThrow(() -> new NotFoundException("Aluno não encontrado")));
    }
    @Transactional
    public StudentOutDTO update(Long id, StudentUpdateDTO dto) {
        Student s = studentRepository.findById(id).orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
        s.setName(dto.getName());
        if (dto.getActive() != null) s.setActive(dto.getActive());
        if (dto.getPlanId() != null) {
            Plan p = planRepository.findById(dto.getPlanId()).orElseThrow(() -> new NotFoundException("Plano não encontrado"));
            s.setPlan(p);
        }
        if (dto.getTrainingIds() != null) {
            Set<Training> trainings = dto.getTrainingIds().stream().map(tid -> trainingRepository.findById(tid)
                    .orElseThrow(() -> new NotFoundException("Treino não encontrado"))).collect(Collectors.toSet());
            s.setTrainings(trainings);
        }
        return toOut(studentRepository.save(s));
    }
    @Transactional
    public void inactivate(Long id) {
        Student s = studentRepository.findById(id).orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
        s.setActive(false);
    }
    private StudentOutDTO toOut(Student s) {
        StudentOutDTO o = new StudentOutDTO();
        o.setId(s.getId());
        o.setName(s.getName());
        o.setActive(s.isActive());
        if (s.getPlan() != null) {
            o.setPlanId(s.getPlan().getId());
            o.setPlanName(s.getPlan().getName());
        }
        Set<Long> trIds = s.getTrainings().stream().map(Training::getId).collect(Collectors.toSet());
        o.setTrainingIds(trIds);
        return o;
    }
}
