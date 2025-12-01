package com.healthcare.dao;

import java.util.List;

import com.healthcare.entity.Prescription;

public interface PrescriptionDao {
	
	void save(Prescription prescription);
	void update(Prescription prescription);
	void delete(int id);
	Prescription getbyId(int id);
	List<Prescription> getAll();
	
}
