package com.student.democrud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.democrud.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    
}