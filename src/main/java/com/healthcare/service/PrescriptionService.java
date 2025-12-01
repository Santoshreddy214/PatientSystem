package com.healthcare.service;

import java.util.List;

import com.healthcare.entity.Prescription;

public interface PrescriptionService {
	
	void savePrescription(Prescription prescription);
	void updatePrescription(Prescription prescription);
	void deletePrescription(int id);
	Prescription getbyPrescriptionId(int id);
	List<Prescription> getAllPrescriptions();
	List<Prescription> getPrescriptionsByPatientId(int patientId);
	
}
