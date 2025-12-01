package com.healthcare.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.healthcare.entity.Prescription;

@Repository
public class PrescriptionDaoImpl implements PrescriptionDao {
	
	@Autowired
	private SessionFactory sessionFactory;
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}
	
	@Override
	public void save(Prescription prescription) {
		// TODO Auto-generated method stub
		getSession().persist(prescription);
	}

	@Override
	public void update(Prescription prescription) {
		// TODO Auto-generated method stub
		getSession().merge(prescription);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		Prescription prescription=getbyId(id);
		if(prescription!=null) getSession().remove(prescription);
	}

	@Override
	public Prescription getbyId(int id) {
		// TODO Auto-generated method stub
		return getSession().find(Prescription.class, id);
	}

	@Override
	public List<Prescription> getAll() {
		// TODO Auto-generated method stub
		return getSession().createQuery("From Prescription",Prescription.class).list();
	}

}
