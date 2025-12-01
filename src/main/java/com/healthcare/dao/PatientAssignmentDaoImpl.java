package com.healthcare.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.healthcare.entity.Doctor;
import com.healthcare.entity.PatientAssignment;

@Repository
public class PatientAssignmentDaoImpl implements PatientAssignmentDao{
	
	@Autowired
	private SessionFactory sessionFactory;
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}
	
	@Override
	public void save(PatientAssignment patientAssignment) {
		// TODO Auto-generated method stub
		getSession().persist(patientAssignment);
	}

	@Override
	public void update(PatientAssignment patientAssignment) {
		// TODO Auto-generated method stub
		getSession().merge(patientAssignment);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		PatientAssignment patientAssignment=getbyId(id);
		if(patientAssignment!=null) getSession().remove(patientAssignment);
	}

	@Override
	public PatientAssignment getbyId(int id) {
		// TODO Auto-generated method stub
		return getSession().find(PatientAssignment.class, id);
	}

	@Override
	public List<PatientAssignment> getAll() {
		// TODO Auto-generated method stub
		return getSession().createQuery("from PatientAssignment",PatientAssignment.class).list();
	}

	@Override
	public List<PatientAssignment> getAllPatientAssignmentstoDoctor(Doctor doctor) {
		// TODO Auto-generated method stub
		String hql="FROM PatientAssignment pa WHERE pa.doctor = :doctor";
		return getSession().createQuery(hql,PatientAssignment.class).setParameter("doctor", doctor).getResultList();
	}

}
