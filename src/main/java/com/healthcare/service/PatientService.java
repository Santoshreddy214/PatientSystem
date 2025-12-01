package com.healthcare.service;

import java.util.List;

import com.healthcare.entity.Patient;

public interface PatientService {
	
	void savePatient(Patient patinet);
	void updatePatient(Patient patient);
	void deletePatient(int id);
	Patient getbyPatientId(int id);
	List<Patient> getAllPatients();
	
	
}
