package com.healthcare.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.healthcare.entity.Doctor;
import com.healthcare.entity.Technician;
import com.healthcare.entity.TestRequest;
import com.healthcare.enums.Status;

@Repository
public class TestRequestDaoImpl implements TestRequestDao {
	
	@Autowired
	private SessionFactory sessionFactory;
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}

	@Override
	public void save(TestRequest testRequest) {
		// TODO Auto-generated method stub
		getSession().persist(testRequest);
	}

	@Override
	public void update(TestRequest testRequest) {
		// TODO Auto-generated method stub
		getSession().merge(testRequest);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		TestRequest testRequest=getbyId(id);
		if(testRequest!=null) getSession().remove(testRequest);
	}

	@Override
	public TestRequest getbyId(int id) {
		// TODO Auto-generated method stub
		return getSession().find(TestRequest.class, id);
	}

	@Override
	public List<TestRequest> getAll() {
		// TODO Auto-generated method stub
		return getSession().createQuery("from TestRequest",TestRequest.class).list();
	}

	@Override
	public List<TestRequest> getRequestsByTechnician(Technician technician) {
		// TODO Auto-generated method stub
		String hql = "from TestRequest where technician = :tech";
        return getSession().createQuery(hql, TestRequest.class)
                .setParameter("tech", technician)
                .getResultList();
	}

	@Override
	public List<TestRequest> getRequestsByDoctor(Doctor doctor) {
		// TODO Auto-generated method stub
		String hql = "from TestRequest where doctor = :doc";
        return getSession()
                .createQuery(hql, TestRequest.class)
                .setParameter("doc", doctor)
                .getResultList();
	}

	@Override
	public List<TestRequest> getCompletedTestsByPatient(int patientId) {
		// TODO Auto-generated method stub
		
		String hql="from TestRequest tr where tr.patient.id=:pid and tr.status=:status";
		return getSession().createQuery(hql,TestRequest.class)
						   .setParameter("pid", patientId)
						   .setParameter("status",Status.COMPLETED)
						   .getResultList();
	}
	
}
