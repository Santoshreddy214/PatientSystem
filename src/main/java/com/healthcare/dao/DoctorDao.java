package com.healthcare.dao;

import java.util.List;

import com.healthcare.entity.Doctor;

public interface DoctorDao {
	
	void save(Doctor doctor);
	void update(Doctor doctor);
	void delete(int id);
	Doctor getbyId(int id);
	List<Doctor> getAll();
	
}
