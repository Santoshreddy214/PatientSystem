package com.healthcare.service;

import java.io.ObjectInputFilter.Status;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.healthcare.dao.DoctorDao;
import com.healthcare.dao.PatientAssignmentDao;
import com.healthcare.dao.PatientDao;
import com.healthcare.entity.Doctor;
import com.healthcare.entity.Patient;
import com.healthcare.entity.PatientAssignment;

@Service
@Transactional
public class PatientAssignmentServiceImpl implements PatientAssignmentService {
	
	@Autowired
	private PatientAssignmentDao patientAssignmentDao;
	
	@Autowired
    private PatientDao patientDao;

    @Autowired
    private DoctorDao doctorDao;
	
	@Override
	public void savePatientAssignment(PatientAssignment patientAssignment) {
		// TODO Auto-generated method stub
		patientAssignmentDao.save(patientAssignment);
	}

	@Override
	public void updatePatientAssignment(PatientAssignment patientAssignment) {
		// TODO Auto-generated method stub
		patientAssignmentDao.update(patientAssignment);
	}

	@Override
	public void deletePatientAssignment(int id) {
		// TODO Auto-generated method stub
		patientAssignmentDao.delete(id);
	}

	@Override
	@Transactional(readOnly = true)
	public PatientAssignment getbyPatientAssignmentId(int id) {
		// TODO Auto-generated method stub
		return patientAssignmentDao.getbyId(id);
	}

	@Override
	@Transactional(readOnly = true)
	public List<PatientAssignment> getAllPatientAssignments() {
		// TODO Auto-generated method stub
		return patientAssignmentDao.getAll();
	}
	
	public void assignDoctorToPatient(int patientId, int doctorId) {
        Patient patient = patientDao.getbyId(patientId);
        Doctor doctor = doctorDao.getbyId(doctorId);

        if (patient == null) {
            throw new IllegalArgumentException("Patient not found with id: " + patientId);
        }
        if (doctor == null) {
            throw new IllegalArgumentException("Doctor not found with id: " + doctorId);
        }

        PatientAssignment assignment = new PatientAssignment();
        assignment.setPatient(patient);
        assignment.setDoctor(doctor);
        assignment.setAssignedDate(LocalDate.now());

        patientAssignmentDao.save(assignment);
    }

	@Override
	public List<PatientAssignment> getAllPatientAssignmentstoDoctor(Doctor doctor) {
		// TODO Auto-generated method stub
		return patientAssignmentDao.getAllPatientAssignmentstoDoctor(doctor);
	}

}
