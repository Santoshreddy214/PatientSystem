package com.healthcare.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.healthcare.entity.Technician;

@Repository
public class TechnicianDaoImpl implements TechnicianDao{
	
	@Autowired
	private SessionFactory sessionFactory;
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}
	
	@Override
	public void save(Technician technician) {
		// TODO Auto-generated method stub
		getSession().persist(technician);
		
	}

	@Override
	public void update(Technician technician) {
		// TODO Auto-generated method stub
		getSession().merge(technician);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		Technician technician=getbyId(id);
		if(technician!=null) getSession().remove(technician);
	}

	@Override
	public Technician getbyId(int id) {
		// TODO Auto-generated method stub
		return getSession().find(Technician.class, id);
	}

	@Override
	public List<Technician> getAll() {
		// TODO Auto-generated method stub
		return getSession().createQuery("from Technician",Technician.class).list();
	}

}
