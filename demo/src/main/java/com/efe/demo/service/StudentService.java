package com.efe.demo.service;

import com.efe.demo.entity.Student;
import com.efe.demo.repository.repository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final repository repository;

    public StudentService(repository repository) {
        this.repository = repository;
    }

    public Student register(Student student) {
        return repository.save(student);
    }

    public Student login(String email, String password) {
        return repository.findByEmailAndPassword(email, password);
    }

    public Student saveGrades(Long studentId, int midterm, int finalExam) {
        Student student = repository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Öğrenci bulunamadı"));

        double average = midterm * 0.4 + finalExam * 0.6;
        student.setAverage(average);
        student.setLetterGrade(calculateLetter(average));

        return repository.save(student);
    }

    private String calculateLetter(double avg) {
        if (avg >= 90) return "A";
        if (avg >= 80) return "A-";
        if (avg >= 75) return "B+";
        if (avg >= 70) return "B";
        if (avg >= 65) return "B-";
        if (avg >= 60) return "C+";
        if (avg >= 50) return "C";
        return "F";
    }
}
