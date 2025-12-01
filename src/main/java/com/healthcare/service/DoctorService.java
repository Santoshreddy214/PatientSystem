package com.healthcare.service;

import java.util.List;

import com.healthcare.entity.Doctor;

public interface DoctorService {
	
	void saveDoctor(Doctor doctor);
	void updateDoctor(Doctor doctor);
	void deleteDoctor(int id);
	Doctor getbyDoctorId(int id);
	List<Doctor> getAllDoctors();
	
}
