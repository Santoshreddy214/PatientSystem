package com.healthcare.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.healthcare.dao.DoctorDao;
import com.healthcare.entity.Doctor;

@Service
@Transactional
public class DoctorServiceImpl implements DoctorService{
	
	@Autowired
	private DoctorDao doctorDao;
	
	@Override
	public void saveDoctor(Doctor doctor) {
		// TODO Auto-generated method stub
		doctorDao.save(doctor);
	}

	@Override
	public void updateDoctor(Doctor doctor) {
		// TODO Auto-generated method stub
		doctorDao.update(doctor);
	}

	@Override
	public void deleteDoctor(int id) {
		// TODO Auto-generated method stub
		doctorDao.delete(id);
	}

	@Override
	@Transactional(readOnly = true)
	public Doctor getbyDoctorId(int id) {
		// TODO Auto-generated method stub
		return doctorDao.getbyId(id);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Doctor> getAllDoctors() {
		// TODO Auto-generated method stub
		return doctorDao.getAll();
	}

}
