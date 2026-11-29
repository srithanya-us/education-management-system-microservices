package com.example.attendance_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.attendance_service.dto.AttendanceDTO;
import com.example.attendance_service.model.Attendance;
import com.example.attendance_service.service.AttendanceService;


@RestController
public class AttendanceController {

    private AttendanceService service;

    public AttendanceController(
            AttendanceService service) {

        this.service = service;
    }

    @PostMapping("/attendance")
    public String saveAttendance(
            @RequestBody Attendance attendance) {

        return service.saveAttendance(
                attendance);
    }
    
    @PostMapping("/attendance/bulk")
    public String saveAttendance(
            @RequestBody List<Attendance> attendance) {

        return service.saveAttendance(attendance);
    }

    @GetMapping("/attendance")
    public List<AttendanceDTO> getAttendances() {

        return service.getAttendances();
    }

    @GetMapping("/attendance/{id}")
    public Attendance getAttendance(
            @PathVariable long id) {

        return service.getAttendance(id);
    }

    @PutMapping("/attendance/{id}")
    public String updateAttendance(
            @PathVariable long id,
            @RequestBody Attendance attendance) {

        return service.updateAttendance(
                id,
                attendance);
    }

    @DeleteMapping("/attendance/{id}")
    public String deleteAttendance(
            @PathVariable long id) {

        return service.deleteAttendance(id);
    }
}