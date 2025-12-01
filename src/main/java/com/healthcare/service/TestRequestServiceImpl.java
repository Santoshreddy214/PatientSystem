package com.healthcare.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.healthcare.dao.DoctorDao;
import com.healthcare.dao.PatientDao;
import com.healthcare.dao.TechnicianDao;
import com.healthcare.dao.TestRequestDao;
import com.healthcare.entity.Doctor;
import com.healthcare.entity.Patient;
import com.healthcare.entity.Technician;
import com.healthcare.entity.TestRequest;
import com.healthcare.enums.Status;

@Service
@Transactional
public class TestRequestServiceImpl implements TestRequestService{
	
	@Autowired
	private TestRequestDao testRequestDao;
	
	@Autowired
    private DoctorDao doctorDao;

    @Autowired
    private PatientDao patientDao;

    @Autowired
    private TechnicianDao technicianDao;
	
	@Override
	public void saveTestRequest(TestRequest testRequest) {
		// TODO Auto-generated method stub
		testRequestDao.save(testRequest);
	}

	@Override
	public void updateTestRequest(TestRequest testRequest) {
		// TODO Auto-generated method stub
		testRequestDao.update(testRequest);
	}

	@Override
	public void deleteTestRequest(int id) {
		// TODO Auto-generated method stub
		testRequestDao.delete(id);
	}

	@Override
	@Transactional(readOnly = true)
	public TestRequest getbyTestRequestId(int id) {
		// TODO Auto-generated method stub
		return testRequestDao.getbyId(id);
	}

	@Override
	@Transactional(readOnly = true)
	public List<TestRequest> getAllTestRequests() {
		// TODO Auto-generated method stub
		return testRequestDao.getAll();
	}

	@Override
	public List<TestRequest> getRequestsByTechnician(Technician technician) {
		// TODO Auto-generated method stub
		return testRequestDao.getRequestsByTechnician(technician);
	}

	@Override
	public List<TestRequest> getRequestsByDoctor(Doctor doctor) {
		// TODO Auto-generated method stub
		return testRequestDao.getRequestsByDoctor(doctor);
	}
	
	public void requestTest(int doctorId, int patientId, String testName, Integer technicianId) {
        Doctor doctor = doctorDao.getbyId(doctorId);
        Patient patient = patientDao.getbyId(patientId);

        if (doctor == null) throw new IllegalArgumentException("Doctor not found: " + doctorId);
        if (patient == null) throw new IllegalArgumentException("Patient not found: " + patientId);
        if (testName == null || testName.trim().isEmpty())
            throw new IllegalArgumentException("Test name is required");

        TestRequest tr = new TestRequest();
        tr.setDoctor(doctor);
        tr.setPatient(patient);
        tr.setTestName(testName.trim());
        tr.setStatus(Status.PENDING);
        tr.setRequestDate(LocalDateTime.now());

        if (technicianId != null) {
            Technician tech = technicianDao.getbyId(technicianId);
            if (tech == null) throw new IllegalArgumentException("Technician not found: " + technicianId);
            tr.setTechnician(tech);
        }

        testRequestDao.save(tr);
    }
	
	@Transactional(readOnly = true)
    public List<TestRequest> findRequestsByDoctor(int doctorId) {
        Doctor doctor = doctorDao.getbyId(doctorId);
        if (doctor == null) return List.of();
        return testRequestDao.getRequestsByDoctor(doctor);
    }

	@Override
	public List<TestRequest> getCompletedTestsByPatient(int patientId) {
		// TODO Auto-generated method stub
		return testRequestDao.getCompletedTestsByPatient(patientId);
	}

}
