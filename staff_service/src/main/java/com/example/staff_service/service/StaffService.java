package com.example.staff_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.staff_service.dto.StaffDTO;
import com.example.staff_service.model.Staff;
import com.example.staff_service.repository.StaffRepository;

@Service
public class StaffService {

    private StaffRepository repository;

    public StaffService(
            StaffRepository repository) {

        this.repository = repository;
    }

    public String saveStaff(
            Staff staff) {

        repository.save(staff);

        return "Staff Saved Successfully";
    }

    public String saveStaff(
            List<Staff> staff) {

        repository.saveAll(staff);

        return "Staff Saved Successfully";
    }

    public Staff getStaff(
            int staffId) {

        Staff staff =
                repository.findById(staffId)
                          .orElse(null);

        if(staff == null) {

            throw new RuntimeException(
                    "Staff Not Found");
        }

        return staff;
    }

    public List<StaffDTO> getAllStaff() {

        List<Staff> staffs =
                repository.findAll();

        List<StaffDTO> dtoList =
                new ArrayList<>();

        for(Staff staff : staffs) {

            StaffDTO dto =
                    new StaffDTO();

            dto.setStaffName(
                    staff.getStaffName());

            dto.setDepartment(
                    staff.getDepartment());

            dto.setDesignation(
                    staff.getDesignation());

            dtoList.add(dto);
        }

        return dtoList;
    }

    public String updateStaff(
            int staffId,
            Staff staff) {

        Staff existingStaff =
                repository.findById(staffId)
                          .orElse(null);

        if(existingStaff == null) {

            throw new RuntimeException(
                    "Staff Not Found");
        }

        existingStaff.setStaffName(
                staff.getStaffName());

        existingStaff.setDepartment(
                staff.getDepartment());

        existingStaff.setDesignation(
                staff.getDesignation());

        existingStaff.setSalary(
                staff.getSalary());

        repository.save(existingStaff);

        return "Staff Updated Successfully";
    }

    public String deleteStaff(
            int staffId) {

        Staff existingStaff =
                repository.findById(staffId)
                          .orElse(null);

        if(existingStaff == null) {

            throw new RuntimeException(
                    "Staff Not Found");
        }

        repository.deleteById(staffId);

        return "Staff Deleted Successfully";
    }

    public double calculateBonus(
            double salary) {

        return salary * 0.10;
    }
}