package com.example.marks_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.marks_service.dto.MarksDTO;
import com.example.marks_service.dto.StudentDTO;
import com.example.marks_service.model.Marks;
import com.example.marks_service.service.MarksService;

@RestController
public class MarksController {

    private MarksService service;

    public MarksController(
            MarksService service) {

        this.service = service;
    }

    @PostMapping("/marks")
    public String saveMarks(
            @RequestBody Marks mark) {

        return service.saveMarks(mark);
    }

    @PostMapping("/marks/bulk")
    public String saveMarks(
            @RequestBody List<Marks> marks) {

        return service.saveMarks(marks);
    }

    @GetMapping("/marks/{id}")
    public Marks getMarks(
            @PathVariable int id) {

        return service.getMarks(id);
    }

    @GetMapping("/marks")
    public List<MarksDTO> getAllMarks() {

        return service.getAllMarks();
    }

    @PutMapping("/marks/{id}")
    public String updateMarks(
            @PathVariable int id,
            @RequestBody Marks mark) {

        return service.updateMarks(
                id,
                mark);
    }

    @DeleteMapping("/marks/{id}")
    public String deleteMarks(
            @PathVariable int id) {

        return service.deleteMarks(id);
    }
    @GetMapping("/marks/student/{id}")
    public StudentDTO getStudentDetails(
            @PathVariable int id) {

        return service.getStudentDetails(
                id);
    }
}