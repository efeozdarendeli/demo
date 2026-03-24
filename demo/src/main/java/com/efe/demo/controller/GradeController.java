package com.efe.demo.controller;

import com.efe.demo.entity.grade;
import com.efe.demo.service.GradeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/grades")
@CrossOrigin
public class GradeController {

    private final GradeService service;

    public GradeController(GradeService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public grade addGrade(@RequestBody grade grade) {
        return service.saveGrade(grade);
    }
}
