package com.example.attendance_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.attendance_service.dto.AttendanceDTO;
import com.example.attendance_service.model.Attendance;
import com.example.attendance_service.repository.AttendanceRepository;


@Service
public class AttendanceService {

    private AttendanceRepository repository;

    public AttendanceService(
            AttendanceRepository repository) {

        this.repository = repository;
    }

    public String saveAttendance(
            Attendance attendance) {

        repository.save(attendance);

        return "Attendance Saved Successfully";
    }
    
    public String saveAttendance(
            List<Attendance> attendance) {

        repository.saveAll(attendance);

        return "Attendance Saved Successfully";
    }

    public Attendance getAttendance(
            long id) {

        Attendance attendance =
                repository.findById(id)
                          .orElse(null);

        if(attendance == null) {

            throw new RuntimeException(
                    "Attendance Not Found");
        }

        return attendance;
    }

    public List<AttendanceDTO> getAttendances() {

        List<Attendance> attendances =
                repository.findAll();

        List<AttendanceDTO> dtoList =
                new ArrayList<>();

        for(Attendance attendance : attendances) {

            AttendanceDTO dto =
                    new AttendanceDTO();

            dto.setStudentId(
                    attendance.getStudentId());

            double percentage =
                    (attendance.getAttendedClasses()
                    * 100.0)
                    / attendance.getTotalClasses();

            dto.setAttendancePercentage(
                    percentage);

            dtoList.add(dto);
        }

        return dtoList;
    }

    public String updateAttendance(
            long id,
            Attendance attendance) {

        Attendance existingAttendance =
                repository.findById(id)
                          .orElse(null);

        if(existingAttendance == null) {

            throw new RuntimeException(
                    "Attendance Not Found");
        }

        existingAttendance.setStudentId(
                attendance.getStudentId());

        existingAttendance.setTotalClasses(
                attendance.getTotalClasses());

        existingAttendance.setAttendedClasses(
                attendance.getAttendedClasses());

        repository.save(existingAttendance);

        return "Attendance Updated Successfully";
    }

    public String deleteAttendance(
            long id) {

        Attendance existingAttendance =
                repository.findById(id)
                          .orElse(null);

        if(existingAttendance == null) {

            throw new RuntimeException(
                    "Attendance Not Found");
        }

        repository.deleteById(id);

        return "Attendance Deleted Successfully";
    }
}