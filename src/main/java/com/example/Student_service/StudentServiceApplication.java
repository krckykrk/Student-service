package com.example.Student_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class StudentServiceApplication implements CommandLineRunner{

	@Autowired
	private AppUserRepository appUserRepository;
	@Autowired
	private PasswordEncoder pe;
	
	public static void main(String[] args) {
		SpringApplication.run(StudentServiceApplication.class, args);
	}
	@Bean
	public RestTemplate restt() {
		return new RestTemplate();
	}
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		if(appUserRepository.findByUsername("submanager").isEmpty() ) {
		AppUser ap1=new AppUser( "submanager", pe.encode("sub123"), "SUBMANAGER");			
		appUserRepository.save(ap1);
		System.out.println("submanager added successfully");
		}
		if( appUserRepository.findByUsername("manager").isEmpty()) {
			AppUser ap2=new AppUser("manager", pe.encode("man123"), "MANAGER");
		    appUserRepository.save(ap2);			
			System.out.println("manager added successfully");
			}
		if( appUserRepository.findByUsername("chairman").isEmpty()) {
			AppUser ap2=new AppUser("chairman", pe.encode("ch123"), "CHAIRMAN");
		    appUserRepository.save(ap2);			
			System.out.println("chairman added successfully");
			}
		else {
			System.out.println("user already exist");
		}
	}

}
