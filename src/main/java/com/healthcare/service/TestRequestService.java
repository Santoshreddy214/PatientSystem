package com.healthcare.service;

import java.util.List;

import com.healthcare.entity.Doctor;
import com.healthcare.entity.Technician;
import com.healthcare.entity.TestRequest;

public interface TestRequestService {

	void saveTestRequest(TestRequest testRequest);
	void updateTestRequest(TestRequest testRequest);
	void deleteTestRequest(int id);
	TestRequest getbyTestRequestId(int id);
	List<TestRequest> getAllTestRequests();
	
	List<TestRequest> getRequestsByTechnician(Technician technician);
	List<TestRequest> getRequestsByDoctor(Doctor doctor);
	
	List<TestRequest> getCompletedTestsByPatient(int patientId);
	
}
