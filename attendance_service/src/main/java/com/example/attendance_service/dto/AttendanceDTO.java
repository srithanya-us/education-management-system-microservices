package com.example.attendance_service.dto;

public class AttendanceDTO {

    private int studentId;

    private double attendancePercentage;

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(
            int studentId) {

        this.studentId = studentId;
    }

    public double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(
            double attendancePercentage) {

        this.attendancePercentage =
                attendancePercentage;
    }
}