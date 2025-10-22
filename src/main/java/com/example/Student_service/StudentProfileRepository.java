package com.example.Student_service;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface StudentProfileRepository extends CrudRepository<StudentProfile, Long> {

}
