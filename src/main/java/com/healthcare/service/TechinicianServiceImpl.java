package com.healthcare.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.healthcare.dao.TechnicianDao;
import com.healthcare.entity.Technician;

@Service
@Transactional
public class TechinicianServiceImpl implements TechnicianService{
	
	@Autowired
	private TechnicianDao technicianDao;
	
	@Override
	public void saveTechnician(Technician technician) {
		// TODO Auto-generated method stub
		technicianDao.save(technician);
	}

	@Override
	public void updateTechnician(Technician technician) {
		// TODO Auto-generated method stub
		technicianDao.update(technician);
	}

	@Override
	public void deleteTechnician(int id) {
		// TODO Auto-generated method stub
		technicianDao.delete(id);
	}

	@Override
	@Transactional(readOnly = true)
	public Technician getbyTechnicianId(int id) {
		// TODO Auto-generated method stub
		return technicianDao.getbyId(id);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Technician> getAllTechnicians() {
		// TODO Auto-generated method stub
		return technicianDao.getAll();
	}

}
