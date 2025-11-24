package com.example.postgreSQLRestDemo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
private StudentRepository studentRepository;
	
	public StudentController(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}
	
	@PostMapping("/student")
	public Student create(@RequestBody Student student) {
		return studentRepository.save(student);
	}
	
	@GetMapping("/student")
	public List<Student> getSchools() {
		return studentRepository.findAll();
	}
}
