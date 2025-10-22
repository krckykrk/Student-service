package com.example.Student_service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
public class UserRequestController {

	@GetMapping("/validateUserRequest")
	public ResponseEntity<?> validateUserRequest(@Valid @RequestBody UserRequest u){
		return ResponseEntity.ok().body(u);
	}
}
