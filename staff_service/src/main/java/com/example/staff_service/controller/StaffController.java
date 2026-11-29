package com.example.staff_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.staff_service.dto.StaffDTO;
import com.example.staff_service.model.Staff;
import com.example.staff_service.service.StaffService;

@RestController
public class StaffController {

    private StaffService service;

    public StaffController(
            StaffService service) {

        this.service = service;
    }

    @PostMapping("/staff")
    public String saveStaff(
            @RequestBody Staff staff) {

        return service.saveStaff(staff);
    }

    @PostMapping("/staff/bulk")
    public String saveStaff(
            @RequestBody List<Staff> staff) {

        return service.saveStaff(staff);
    }

    @GetMapping("/staff")
    public List<StaffDTO> getAllStaff() {

        return service.getAllStaff();
    }

    @GetMapping("/staff/{id}")
    public Staff getStaff(
            @PathVariable int id) {

        return service.getStaff(id);
    }

    @PutMapping("/staff/{id}")
    public String updateStaff(
            @PathVariable int id,
            @RequestBody Staff staff) {

        return service.updateStaff(
                id,
                staff);
    }

    @DeleteMapping("/staff/{id}")
    public String deleteStaff(
            @PathVariable int id) {

        return service.deleteStaff(id);
    }
}