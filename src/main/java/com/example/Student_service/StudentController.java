package com.example.Student_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/sc")
public class StudentController {

	@Autowired
	private StudentRepository srepo;
	@Autowired
	private RestTemplate rest;
	
	@PostMapping("/saveStudent")
	public ResponseEntity<Student> saveStudent(@RequestBody Student student){
		StudentProfile sp=student.getStudentprofile();
		sp.setStudent(student);
		
		return ResponseEntity.ok().body(srepo.save(student));
		
	}
	
	@GetMapping("/getallstudents")
	public ResponseEntity<?> getallstudents(){
		return ResponseEntity.ok().body(srepo.findAll());
	}
	@GetMapping("/getallstudents/{id}")
	public ResponseEntity<?> getallstudents(@PathVariable long id){
		return ResponseEntity.ok().body(srepo.findById(id));
	}
	@GetMapping("/getcourses")
	public ResponseEntity<?> getcourses(){
		String url="http://localhost:8082/getcourses";
		ResponseEntity<CourseDTO[]> c=rest.getForEntity(url, CourseDTO[].class);
		return ResponseEntity.ok().body(c.getBody());
	}
}
