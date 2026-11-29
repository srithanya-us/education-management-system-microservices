package com.example.student_service.controller;


import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_service.dto.StudentsDTO;
import com.example.student_service.model.Student;
import com.example.student_service.service.StudentsService;

import jakarta.validation.Valid;


@RestController
public class StudentsController {

    private StudentsService service;

    public StudentsController(
            StudentsService service) {

        this.service = service;
    }

    @PostMapping("/students")
    public String saveStudent(
            @Valid @RequestBody Student student) {

        return service.saveStudent(student);
    }
    @PostMapping("/students/bulk")
    public String saveStudents(
            @RequestBody List<Student> students) {

        return service.saveStudents(students);
    }

    @GetMapping("/students")
    public List<StudentsDTO> getStudents() {

        return service.getStudents();
    }

    @GetMapping("/students/{id}")
    public Student getStudent(
            @PathVariable int id) {

        return service.getStudent(id);
    }

    @PutMapping("/students/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        return service.updateStudent(
                id,
                student);
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(
            @PathVariable int id) {

        return service.deleteStudent(id);
    }
}