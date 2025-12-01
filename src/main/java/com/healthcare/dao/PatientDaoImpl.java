package com.healthcare.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.healthcare.entity.Patient;

@Repository
public class PatientDaoImpl implements PatientDao{
	
	@Autowired
	private SessionFactory sessionFactory;
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}
	
	@Override
	public void save(Patient patinet) {
		// TODO Auto-generated method stub
		getSession().persist(patinet);
	}

	@Override
	public void update(Patient patient) {
		// TODO Auto-generated method stub
		getSession().merge(patient);
		
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		Patient patient=getbyId(id);
		if(patient!=null) {
			getSession().remove(patient);
		}
		
	}

	@Override
	public Patient getbyId(int id) {
		// TODO Auto-generated method stub
		return getSession().find(Patient.class, id);
	}

	@Override
	public List<Patient> getAll() {
		// TODO Auto-generated method stub
		return getSession().createQuery("from Patient",Patient.class).list();
	}

}
