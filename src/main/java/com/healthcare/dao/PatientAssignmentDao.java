package com.healthcare.dao;

import java.util.List;

import com.healthcare.entity.Doctor;
import com.healthcare.entity.PatientAssignment;

public interface PatientAssignmentDao {
	
	void save(PatientAssignment patientAssignment);
	void update(PatientAssignment patientAssignment);
	void delete(int id);
	PatientAssignment getbyId(int id);
	List<PatientAssignment> getAll();
	
	List<PatientAssignment> getAllPatientAssignmentstoDoctor(Doctor doctor);
	
}
