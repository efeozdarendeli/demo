package com.efe.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;

    private String department;
    private LocalDate birthDate;

    // getter - setter
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    private Integer midterm;
    private Integer finalExam;
    private Double average;
    private String letterGrade;

    public Integer getMidterm() { return midterm; }
    public void setMidterm(Integer midterm) { this.midterm = midterm; }

    public Integer getFinalExam() { return finalExam; }
    public void setFinalExam(Integer finalExam) { this.finalExam = finalExam; }

    public Double getAverage() { return average; }
    public void setAverage(Double average) { this.average = average; }

    public String getLetterGrade() { return letterGrade; }
    public void setLetterGrade(String letterGrade) { this.letterGrade = letterGrade; }

}




