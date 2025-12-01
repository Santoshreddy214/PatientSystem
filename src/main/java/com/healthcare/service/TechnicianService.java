package com.healthcare.service;

import java.util.List;

import com.healthcare.entity.Technician;

public interface TechnicianService {
	
	void saveTechnician(Technician technician);
	void updateTechnician(Technician technician);
	void deleteTechnician(int id);
	Technician getbyTechnicianId(int id);
	List<Technician> getAllTechnicians();
	
}
