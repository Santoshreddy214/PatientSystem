package com.healthcare.dao;

import java.util.List;

import com.healthcare.entity.Doctor;
import com.healthcare.entity.Technician;
import com.healthcare.entity.TestRequest;

public interface TestRequestDao {
	
	void save(TestRequest testRequest);
	void update(TestRequest testRequest);
	void delete(int id);
	TestRequest getbyId(int id);
	List<TestRequest> getAll();
	List<TestRequest> getRequestsByTechnician(Technician technician);
	List<TestRequest> getRequestsByDoctor(Doctor doctor);
	List<TestRequest> getCompletedTestsByPatient(int patientId);
	
}
