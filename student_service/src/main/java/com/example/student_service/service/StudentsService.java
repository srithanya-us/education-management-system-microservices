package com.example.student_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.student_service.dto.StudentsDTO;
import com.example.student_service.model.Student;
import com.example.student_service.repository.StudentsRepository;


@Service
public class StudentsService {

    private StudentsRepository repository;

    public StudentsService(
            StudentsRepository repository) {

        this.repository = repository;
    }

    public String saveStudent(
            Student student) {

        repository.save(student);

        return "Student Saved Successfully";
    }

    public Student getStudent(
            int id) {

        Student student =
                repository.findById(id)
                          .orElse(null);

        if(student == null) {
            throw new RuntimeException(
                    "Student Not Found");
        }

        return student;
    }

    public List<StudentsDTO> getStudents() {

        List<Student> students =
                repository.findAll();

        List<StudentsDTO> dtoList =
                new ArrayList<>();

        for(Student student : students) {

            StudentsDTO dto =
                    new StudentsDTO();

            dto.setStudentName(
                    student.getStudentName());

            dto.setCollege(
                    student.getCollege());

            dto.setDepartment(
                    student.getDepartment());

            dto.setYear(
                    student.getYear());

            dtoList.add(dto);
        }

        return dtoList;
    }

    public String updateStudent(
            int id,
            Student student) {

        Student existingStudent =
                repository.findById(id)
                          .orElse(null);

        if(existingStudent == null) {

            throw new RuntimeException(
                    "Student Not Found");
        }

        existingStudent.setStudentName(
                student.getStudentName());

        existingStudent.setCollege(
                student.getCollege());

        existingStudent.setDepartment(
                student.getDepartment());

        existingStudent.setYear(
                student.getYear());

        existingStudent.setEmail(
                student.getEmail());

        existingStudent.setPhoneNumber(
                student.getPhoneNumber());

        repository.save(existingStudent);

        return "Student Updated Successfully";
    }
    public String saveStudents(
            List<Student> students) {

        repository.saveAll(students);

        return "Students Saved Successfully";
    }
    
    public String deleteStudent(
            int id) {

        Student existingStudent =
                repository.findById(id)
                          .orElse(null);

        if(existingStudent == null) {

            throw new RuntimeException(
                    "Student Not Found");
        }

        repository.deleteById(id);

        return "Student Deleted Successfully";
    }
}