package com.example.Student_service;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class DepartmentController {

	@Autowired
	private DepartmentRepository drepo;
	@Autowired
	private RestTemplate rest;
	
	@PostMapping("/savedepartment")
	private ResponseEntity<?> savedepartment(@RequestBody Department d){
		return ResponseEntity.ok().body(drepo.save(d));
		
	}
	@GetMapping("/getAllDepartment")
	private ResponseEntity<?> getAllDepartment(){
		return ResponseEntity.ok().body(drepo.findAll());
	}
	@GetMapping("/getemployeeanddepartments/{departmentid}")
	public ResponseEntity<?> getemployeeanddepartments(@PathVariable long departmentid) {
		Department response=drepo.findById(departmentid).orElse(null);
		DepartmentResponse dr=new DepartmentResponse();
		dr.setId(response.getId());
		dr.setName(response.getName());
		System.out.println("getemployeeanddepartments");
		Employee[] emp=rest.getForObject("http://localhost:8082/getemployeebyDepartmentid/"+departmentid, Employee[].class);
		dr.setEmployee(Arrays.asList(emp));
		return ResponseEntity.ok().body(dr);
	}
}
