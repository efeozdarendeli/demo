package com.efe.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "grades")
public class grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;

    private int vize;
    private int finalExam;

    private double average;

    private String letterGrade;

    public Long getId() { return id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public int getVize() { return vize; }
    public void setVize(int vize) { this.vize = vize; }

    public int getFinalExam() { return finalExam; }
    public void setFinalExam(int finalExam) { this.finalExam = finalExam; }

    public double getAverage() { return average; }
    public void setAverage(double average) { this.average = average; }

    public String getLetterGrade() { return letterGrade; }
    public void setLetterGrade(String letterGrade) { this.letterGrade = letterGrade; }
}
