package com.example.Student_service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoanApplicationController {

	private LoanApplicationService ls;

	@Autowired
	public void setLs(LoanApplicationService ls) {
		this.ls = ls;
	}
	 

	@PostMapping("/submitApplication")
	public ResponseEntity<?> submitApplication(@RequestBody LoanApplication l) {
		return ResponseEntity.ok().body(ls.submitApplication(l));
	}
	@GetMapping("/listApplication")
	public ResponseEntity<?> listApplication() {
		return ResponseEntity.ok().body(ls.listApplication());
	}
	@PutMapping("/updateApplication/SubManagerUpdateApplication")
	public ResponseEntity<?> SubManagerUpdateApplication(@RequestParam long id,@RequestParam String status,@RequestParam String remarks) {
		return ResponseEntity.ok().body(ls.SubManagerUpdateApplication(id, status, remarks));
	}
	
	@PutMapping("/updateApplication/ManagerUpdateApplication")
	public ResponseEntity<?> managerUpdateApplication(@RequestParam long id,@RequestParam String status,@RequestParam String remarks) {
		return ResponseEntity.ok().body(ls.managerUpdateApplication(id, status, remarks));
	}
	
	@PutMapping("/updateApplication/chairmanUpdateApplication")
	public ResponseEntity<?> chairmanUpdateApplication(@RequestParam long id,@RequestParam String status,@RequestParam String remarks) {
		return ResponseEntity.ok().body(ls.chairmanUpdateApplication(id, status, remarks));
	}
	
}
