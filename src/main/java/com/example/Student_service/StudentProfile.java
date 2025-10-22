package com.example.Student_service;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfile {

	@Id
	private Long id;
	private String address;
	private String phone_no;
	
	@OneToOne
	@MapsId
	@JoinColumn(name="student_id")
	@JsonBackReference
	private Student student;
}
