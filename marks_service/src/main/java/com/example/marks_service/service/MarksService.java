package com.example.marks_service.service;

import org.springframework.stereotype.Service;

import com.example.marks_service.dto.MarksDTO;
import com.example.marks_service.dto.StudentDTO;
import com.example.marks_service.model.Marks;
import com.example.marks_service.repository.MarksRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.client.RestTemplate;

@Service
public class MarksService {
	
	public MarksRepository repository;
	
	public MarksService(MarksRepository repository) {
		this.repository=repository;
	}
	
	public String saveMarks(Marks mark) {
		repository.save(mark);
		return"Marks saved Successfully";
	}
	
	public String saveMarks(List<Marks> mark) {
		
		repository.saveAll(mark);
		
		return"Marks saved Successfully";
	}

	public Marks getMarks(int marksId) {
		
		Marks mark=repository.findById(marksId).orElse(null);
		
		if (mark==null) {
			throw new RuntimeException ("Marks not found");
		}
		return mark;
	}
	
	public String calculateGrade(
			double internalMark,
			double semesterMark) {

	    double total =
	    		internalMark + semesterMark;

	    if(total >= 90)
	        return "A";

	    if(total >= 80)
	        return "B";

	    if(total >= 70)
	        return "C";

	    return "D";
	}
	
	public String updateMarks(int marksId, Marks mark) {
		
		Marks existingMarks = repository.findById(marksId).orElse(null);
		
		if (existingMarks == null) {
			throw new RuntimeException("Marks not found");
		}
		
		existingMarks.setStudentId(mark.getStudentId());
		
		existingMarks.setInternalMark(mark.getInternalMark());

		existingMarks.setSemesterMark(mark.getSemesterMark());
		
		existingMarks.setSubject( mark.getSubject());
		
		repository.save(existingMarks);
		
		return "Marks Updated Successfully";
	}

	public String deleteMarks(int marksId) {
		
		Marks existingMarks = repository.findById(marksId).orElse(null);
		
		if (existingMarks == null) {
			throw new RuntimeException("Marks not found");
		} 
		
		repository.deleteById(marksId);
		return "Successfully deleted";
		
	}
	public List<MarksDTO> getAllMarks() {

	    List<Marks> marks =
	            repository.findAll();

	    List<MarksDTO> dtoList =
	            new ArrayList<>();

	    for(Marks mark : marks) {

	        MarksDTO dto =
	                new MarksDTO();

	        dto.setStudentId(
	                mark.getStudentId());

	        dto.setSubject(
	                mark.getSubject());

	        dto.setGrade(
	                calculateGrade(
	                        mark.getInternalMark(),
	                        mark.getSemesterMark()));

	        dtoList.add(dto);
	    }

	    return dtoList;
	}
	public boolean isPassed(
	        double internalMark,
	        double semesterMark) {

	    double total =
	            internalMark + semesterMark;

	    return total >= 40;
	}
	public StudentDTO getStudentDetails(
	        int studentId) {

	    RestTemplate restTemplate =
	            new RestTemplate();

	    String url =
	            "http://localhost:8084/students/"
	            + studentId;

	    StudentDTO student =
	            restTemplate.getForObject(
	                    url,
	                    StudentDTO.class);

	    return student;
	}
}
