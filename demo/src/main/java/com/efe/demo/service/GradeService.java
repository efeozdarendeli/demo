package com.efe.demo.service;

import com.efe.demo.entity.grade;
import com.efe.demo.repository.GradeRepository;
import org.springframework.stereotype.Service;

@Service
public class GradeService {

    private final GradeRepository repo;

    public GradeService(GradeRepository repo) {
        this.repo = repo;
    }

    public grade saveGrade(grade grade) {
        return repo.save(grade);
    }
}
