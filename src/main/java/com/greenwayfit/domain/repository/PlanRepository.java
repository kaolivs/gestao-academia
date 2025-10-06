package com.greenwayfit.domain.repository;

import com.greenwayfit.domain.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepository extends JpaRepository<Plan, Long> { }
