
	package com.example.Student_service;

	import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

	import com.fasterxml.jackson.databind.ObjectMapper;
	import org.junit.jupiter.api.Test;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
	import org.springframework.boot.test.context.SpringBootTest;
	import org.springframework.http.MediaType;
	import org.springframework.test.web.servlet.MockMvc;
	import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

	@SpringBootTest
	@AutoConfigureMockMvc
	public class StudentControllerTest {

	    @Autowired
	    private MockMvc mockMvc;

	    @Autowired
	    private ObjectMapper objectMapper;

	    @Test
	    public void testSaveStudent() throws Exception {
	        StudentProfile profile = new StudentProfile();
	        profile.setAddress("TN");
	        profile.setPhone_no("99899899");

	        Student student = new Student();
	        student.setName("r2");
	        student.setEmail("r2@gmail.com");
	        student.setStudentprofile(profile);

	        // Set the student in profile to avoid null
	        profile.setStudent(student);

	        mockMvc.perform(MockMvcRequestBuilders.post("/sc/saveStudent")
	                .contentType(MediaType.APPLICATION_JSON)
	                .content(objectMapper.writeValueAsString(student)))
	                .andExpect(status().isOk())
	                .andExpect(jsonPath("$.name").value("r2"))
	                .andExpect(jsonPath("$.studentprofile.address").value("TN"));
	    }

	    @Test
	    public void testGetAllStudents() throws Exception {
	        mockMvc.perform(MockMvcRequestBuilders.get("/sc/getallstudents"))
	                .andExpect(status().isOk());
	    }

	    @Test
	    public void testGetCourses() throws Exception {
	        mockMvc.perform(MockMvcRequestBuilders.get("/sc/getcourses"))
	                .andExpect(status().isOk());
	    }
	}


