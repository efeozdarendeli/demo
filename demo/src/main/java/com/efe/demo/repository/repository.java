package com.efe.demo.repository;

import com.efe.demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface repository extends JpaRepository<Student, Long> {

    Student findByEmailAndPassword(String email, String password);

}


