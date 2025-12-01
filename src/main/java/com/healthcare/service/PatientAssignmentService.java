package com.healthcare.service;

import java.util.List;

import com.healthcare.entity.Doctor;
import com.healthcare.entity.PatientAssignment;

public interface PatientAssignmentService {
	
	void savePatientAssignment(PatientAssignment patientAssignment);
	void updatePatientAssignment(PatientAssignment patientAssignment);
	void deletePatientAssignment(int id);
	PatientAssignment getbyPatientAssignmentId(int id);
	List<PatientAssignment> getAllPatientAssignments();
	
	List<PatientAssignment> getAllPatientAssignmentstoDoctor(Doctor doctor);
	
}
