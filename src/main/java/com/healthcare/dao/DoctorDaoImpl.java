package com.healthcare.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.healthcare.entity.Doctor;

@Repository
public class DoctorDaoImpl implements DoctorDao {
	
	@Autowired
	private SessionFactory sessionFactory;
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}
	
	@Override
	public void save(Doctor doctor) {
		// TODO Auto-generated method stub
		getSession().persist(doctor);
		
	}

	@Override
	public void update(Doctor doctor) {
		// TODO Auto-generated method stub
		getSession().merge(doctor);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		Doctor doctor=getbyId(id);
		if(doctor!=null) getSession().remove(doctor);
		
	}

	@Override
	public Doctor getbyId(int id) {
		// TODO Auto-generated method stub
		return getSession().find(Doctor.class, id);
	}

	@Override
	public List<Doctor> getAll() {
		// TODO Auto-generated method stub
		return getSession().createQuery("from Doctor",Doctor.class).list();
	}

}
