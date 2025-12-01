package com.healthcare.dao;

import java.util.List;

import com.healthcare.entity.Technician;

public interface TechnicianDao {
	
	void save(Technician technician);
	void update(Technician technician);
	void delete(int id);
	Technician getbyId(int id);
	List<Technician> getAll();
	
}
