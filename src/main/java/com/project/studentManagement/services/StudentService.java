package com.project.studentManagement.services;

import com.project.studentManagement.dao.StudentRepository;
import com.project.studentManagement.models.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents(){
        return this.studentRepository.findAll();
    }

    public Student getStudent(int studentId){
        return this.studentRepository.findById(studentId);
    }

    public Student createStudent(Student student){
        return this.studentRepository.save(student);
    }

    public void deleteStudent(int studentId){
        this.studentRepository.deleteById(studentId);
    }

    public void updateStudent(Student student, int studentId){
        student.setStudentId(studentId);
        this.studentRepository.save(student);
    }

}
