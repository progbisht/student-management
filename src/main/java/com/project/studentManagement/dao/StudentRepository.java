package com.project.studentManagement.dao;

import com.project.studentManagement.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    public Student findById(int studentId);
}
