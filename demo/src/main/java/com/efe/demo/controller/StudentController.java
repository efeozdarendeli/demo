package com.efe.demo.controller;

import com.efe.demo.entity.Student;
import com.efe.demo.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@CrossOrigin
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public Student register(@RequestBody Student student) {
        return service.register(student);
    }

    @PostMapping("/login")
    public Student login(@RequestBody Student student) {
        return service.login(student.getEmail(), student.getPassword());
    }

    @PostMapping("/{id}/grades")
    public Student addGrades(
            @PathVariable Long id,
            @RequestParam int midterm,
            @RequestParam int finalExam
    ) {
        return service.saveGrades(id, midterm, finalExam);
    }
}
