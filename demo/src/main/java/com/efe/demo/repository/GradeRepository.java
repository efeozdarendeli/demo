package com.efe.demo.repository;

import com.efe.demo.entity.grade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GradeRepository extends JpaRepository<grade, Long> {
}
