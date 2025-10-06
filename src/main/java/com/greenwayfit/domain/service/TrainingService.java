package com.greenwayfit.domain.service;

import com.greenwayfit.api.dto.TrainingCreateDTO;
import com.greenwayfit.api.dto.TrainingOutDTO;
import com.greenwayfit.api.dto.TrainingUpdateDTO;
import com.greenwayfit.domain.entity.Training;
import com.greenwayfit.domain.exception.BusinessException;
import com.greenwayfit.domain.exception.NotFoundException;
import com.greenwayfit.domain.repository.TrainingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TrainingService {
    private final TrainingRepository trainingRepository;
    public TrainingService(TrainingRepository trainingRepository) {
        this.trainingRepository = trainingRepository;
    }
    @Transactional
    public TrainingOutDTO create(TrainingCreateDTO dto) {
        Training t = new Training();
        t.setName(dto.getName());
        t.setDescription(dto.getDescription());
        return toOut(trainingRepository.save(t));
    }
    @Transactional(readOnly = true)
    public List<TrainingOutDTO> list() {
        return trainingRepository.findAll().stream().map(this::toOut).toList();
    }
    @Transactional(readOnly = true)
    public TrainingOutDTO get(Long id) {
        return toOut(trainingRepository.findById(id).orElseThrow(() -> new NotFoundException("Treino não encontrado")));
    }
    @Transactional
    public TrainingOutDTO update(Long id, TrainingUpdateDTO dto) {
        Training t = trainingRepository.findById(id).orElseThrow(() -> new NotFoundException("Treino não encontrado"));
        t.setName(dto.getName());
        t.setDescription(dto.getDescription());
        return toOut(trainingRepository.save(t));
    }
    @Transactional
    public void delete(Long id) {
        Training t = trainingRepository.findById(id).orElseThrow(() -> new NotFoundException("Treino não encontrado"));
        if (!t.getStudents().isEmpty()) throw new BusinessException("Não é possível remover treino associado a alunos");
        trainingRepository.delete(t);
    }
    private TrainingOutDTO toOut(Training t) {
        TrainingOutDTO o = new TrainingOutDTO();
        o.setId(t.getId());
        o.setName(t.getName());
        o.setDescription(t.getDescription());
        o.setStudentCount(t.getStudents().size());
        return o;
    }
}
