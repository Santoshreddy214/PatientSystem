package com.healthcare.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.healthcare.dao.PatientDao;
import com.healthcare.entity.Patient;

@Service
@Transactional
public class PatientServiceImpl implements PatientService{
	
	@Autowired
	private PatientDao patientDao;
	
	@Override
	public void savePatient(Patient patinet) {
		// TODO Auto-generated method stub
		patientDao.save(patinet);
	}

	@Override
	public void updatePatient(Patient patient) {
		// TODO Auto-generated method stub
		patientDao.update(patient);
	}

	@Override
	public void deletePatient(int id) {
		// TODO Auto-generated method stub
		patientDao.delete(id);
	}

	@Override
	@Transactional(readOnly = true)
	public Patient getbyPatientId(int id) {
		// TODO Auto-generated method stub
		return patientDao.getbyId(id);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Patient> getAllPatients() {
		// TODO Auto-generated method stub
		return patientDao.getAll();
	}

}
