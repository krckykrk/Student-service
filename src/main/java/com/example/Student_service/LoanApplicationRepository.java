package com.example.Student_service;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface LoanApplicationRepository extends CrudRepository<LoanApplication, Long> {

}
