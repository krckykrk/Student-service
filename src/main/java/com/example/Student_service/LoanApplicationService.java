package com.example.Student_service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoanApplicationService {

	private LoanApplicationRepository lrepo;
	@Autowired
	private EmailService ems;

	@Autowired
	public void setLrepo(LoanApplicationRepository lrepo) {
		this.lrepo = lrepo;
	}
	
	public LoanApplication submitApplication(LoanApplication l) {
		l.setStatus("submitted");
		return lrepo.save(l);
	}
	public List<LoanApplication> listApplication() {
		return (List<LoanApplication>) lrepo.findAll();
	}
	
	public LoanApplication SubManagerUpdateApplication(long id, String status, String remarks) {
		LoanApplication loan=lrepo.findById(id).orElseThrow();
		loan.setStatus("sub manager:"+status);
		loan.setRemarks(remarks);
		//krckykrk@gmail.com
		ems.sendmail("krckykrk@gmail.com", "Sub_Manager Decision", "loan "+id+" "+loan.getStatus()+" remarks:"+remarks);
		return lrepo.save(loan);
	}
	
	public LoanApplication managerUpdateApplication(long id, String status, String remarks) {
		LoanApplication loan=lrepo.findById(id).orElseThrow();
		loan.setStatus("manager:"+status);
		loan.setRemarks(remarks);
		//krckykrk@gmail.com
		ems.sendmail("krckykrk@gmail.com", "Manager Decision", "loan "+id+" "+loan.getStatus()+" remarks:"+remarks);
		return lrepo.save(loan);
	}
	
	public LoanApplication chairmanUpdateApplication(long id, String status, String remarks) {
		LoanApplication loan=lrepo.findById(id).orElseThrow();
		loan.setStatus("Chairman:"+status);
		loan.setRemarks(remarks);
		//krckykrk@gmail.com
		ems.sendmail("krckykrk@gmail.com", "Chairman Decision", "loan "+id+" "+loan.getStatus()+" remarks:"+remarks);
		return lrepo.save(loan);
	}
	
	
}
