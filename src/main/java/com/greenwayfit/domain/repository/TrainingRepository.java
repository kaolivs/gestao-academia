package com.greenwayfit.domain.repository;

import com.greenwayfit.domain.entity.Training;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainingRepository extends JpaRepository<Training, Long> { }
