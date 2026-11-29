package com.example.marks_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Marks {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private int marksId;
	
	private int studentId;
	
	@NotBlank
	private String subject;
	
	private double internalMark;
	
	private double semesterMark;

	public int getMarksId() {
		return marksId;
	}

	public void setMarksId(int marksId) {
		this.marksId = marksId;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public double getInternalMark() {
		return internalMark;
	}

	public void setInternalMark(double internalMark) {
		this.internalMark = internalMark;
	}

	public double getSemesterMark() {
		return semesterMark;
	}

	public void setSemesterMark(double semesterMark) {
		this.semesterMark = semesterMark;
	}

}
