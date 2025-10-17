package com.project.studentManagement.controllers;

import com.project.studentManagement.models.Student;
import com.project.studentManagement.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/student")
    public ResponseEntity<List<Student>> getAllStudents(){

        List<Student> students = this.studentService.getAllStudents();

        if(students.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("student/{studentId}")
    public ResponseEntity<Student> getStudent(@PathVariable("studentId") int studentId){
        Student student = this.studentService.getStudent(studentId);

        if(student == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/student")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student newStudent = this.studentService.createStudent(student);

        if(newStudent == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
