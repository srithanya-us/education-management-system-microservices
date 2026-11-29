package com.example.attendance_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.attendance_service.model.Attendance;


@Repository
public interface AttendanceRepository
        extends JpaRepository<Attendance,Long> {

}
