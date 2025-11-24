package com.example.postgreSQLRestDemo;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class StudentProfile {
	
	@Id
	@GeneratedValue
	private Integer studentProfileId;
	private String bio;
	
	@OneToOne
	@JoinColumn(name="schoolId")
	@JsonBackReference
	private Student student;

	public Integer getStudentProfileId() {
		return studentProfileId;
	}

	public void setStudentProfileId(Integer studentProfileId) {
		this.studentProfileId = studentProfileId;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public StudentProfile() {
	}
	
	
}
