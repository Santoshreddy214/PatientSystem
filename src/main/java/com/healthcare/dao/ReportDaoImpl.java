package com.healthcare.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.healthcare.entity.Report;

@Repository
public class ReportDaoImpl implements ReportDao{

	@Autowired
	private SessionFactory sessionFactory;
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}
	
	@Override
	public void save(Report report) {
		// TODO Auto-generated method stub
		getSession().persist(report);
	}

	@Override
	public void update(Report report) {
		// TODO Auto-generated method stub
		getSession().merge(report);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		Report report=getbyId(id);
		if(report!=null) getSession().remove(report);
	}

	@Override
	public Report getbyId(int id) {
		// TODO Auto-generated method stub
		return getSession().find(Report.class, id);
	}

	@Override
	public List<Report> getAll() {
		// TODO Auto-generated method stub
		return getSession().createQuery("From Report",Report.class).list();
	}

}
