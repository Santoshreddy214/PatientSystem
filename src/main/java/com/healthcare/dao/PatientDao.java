package com.healthcare.dao;

import java.util.List;

import com.healthcare.entity.Patient;

public interface PatientDao {
	
	void save(Patient patinet);
	void update(Patient patient);
	void delete(int id);
	Patient getbyId(int id);
	List<Patient> getAll();
	
}
