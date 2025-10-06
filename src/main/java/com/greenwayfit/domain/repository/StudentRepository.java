package com.greenwayfit.domain.repository;

import com.greenwayfit.domain.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> { }
