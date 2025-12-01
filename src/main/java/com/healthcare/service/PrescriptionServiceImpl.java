package com.healthcare.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.healthcare.dao.PrescriptionDao;
import com.healthcare.entity.Prescription;

@Service
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService{
	
	@Autowired
	private PrescriptionDao prescriptionDao;

	@Override
	public void savePrescription(Prescription prescription) {
		// TODO Auto-generated method stub
		prescriptionDao.save(prescription);
	}

	@Override
	public void updatePrescription(Prescription prescription) {
		// TODO Auto-generated method stub
		prescriptionDao.update(prescription);
	}

	@Override
	public void deletePrescription(int id) {
		// TODO Auto-generated method stub
		prescriptionDao.delete(id);
	}

	@Override
	@Transactional(readOnly = true)
	public Prescription getbyPrescriptionId(int id) {
		// TODO Auto-generated method stub
		return prescriptionDao.getbyId(id);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Prescription> getAllPrescriptions() {
		// TODO Auto-generated method stub
		return prescriptionDao.getAll();
	}

	@Override
	public List<Prescription> getPrescriptionsByPatientId(int patientId) {
		// TODO Auto-generated method stub
		return null;
	}
}
