package com.greenwayfit.domain.service;

import com.greenwayfit.api.dto.PlanCreateDTO;
import com.greenwayfit.api.dto.PlanOutDTO;
import com.greenwayfit.api.dto.PlanUpdateDTO;
import com.greenwayfit.domain.entity.Plan;
import com.greenwayfit.domain.exception.NotFoundException;
import com.greenwayfit.domain.repository.PlanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PlanService {
    private final PlanRepository planRepository;
    public PlanService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }
    @Transactional
    public PlanOutDTO create(PlanCreateDTO dto) {
        Plan p = new Plan();
        p.setName(dto.getName());
        p.setDurationMonths(dto.getDurationMonths());
        p.setPrice(dto.getPrice());
        return toOut(planRepository.save(p));
    }
    @Transactional(readOnly = true)
    public List<PlanOutDTO> list() {
        return planRepository.findAll().stream().map(this::toOut).toList();
    }
    @Transactional(readOnly = true)
    public PlanOutDTO get(Long id) {
        return toOut(planRepository.findById(id).orElseThrow(() -> new NotFoundException("Plano não encontrado")));
    }
    @Transactional
    public PlanOutDTO update(Long id, PlanUpdateDTO dto) {
        Plan p = planRepository.findById(id).orElseThrow(() -> new NotFoundException("Plano não encontrado"));
        p.setName(dto.getName());
        p.setDurationMonths(dto.getDurationMonths());
        p.setPrice(dto.getPrice());
        return toOut(planRepository.save(p));
    }
    @Transactional
    public void delete(Long id) {
        if (!planRepository.existsById(id)) throw new NotFoundException("Plano não encontrado");
        planRepository.deleteById(id);
    }
    private PlanOutDTO toOut(Plan p) {
        PlanOutDTO o = new PlanOutDTO();
        o.setId(p.getId());
        o.setName(p.getName());
        o.setDurationMonths(p.getDurationMonths());
        o.setPrice(p.getPrice());
        return o;
    }
}
