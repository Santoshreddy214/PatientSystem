package com.healthcare.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.healthcare.dao.ReportDao;
import com.healthcare.dao.TechnicianDao;
import com.healthcare.dao.TestRequestDao;
import com.healthcare.entity.Report;
import com.healthcare.entity.Technician;
import com.healthcare.entity.TestRequest;
import com.healthcare.enums.Status;

@Service
@Transactional
public class ReportServiceImpl implements ReportService{
	
	@Autowired
	private ReportDao reportDao;
	
	@Autowired
    private TestRequestDao testRequestDao;

    @Autowired
    private TechnicianDao technicianDao;
	
	@Override
	public void saveReport(Report report) {
		// TODO Auto-generated method stub
		reportDao.save(report);
	}

	@Override
	public void updateReport(Report report) {
		// TODO Auto-generated method stub
		reportDao.update(report);
	}

	@Override
	public void deleteReport(int id) {
		// TODO Auto-generated method stub
		reportDao.delete(id);
	}

	@Override
	@Transactional(readOnly = true)
	public Report getbyReportId(int id) {
		// TODO Auto-generated method stub
		return reportDao.getbyId(id);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Report> getAllReports() {
		// TODO Auto-generated method stub
		return reportDao.getAll();
	}
	
	public void uploadReport(int testRequestId, MultipartFile file, int technicianId, String uploadDir) throws IOException {
        TestRequest tr = testRequestDao.getbyId(testRequestId);
        if (tr == null) throw new IllegalArgumentException("TestRequest not found: " + testRequestId);

        Technician tech = technicianDao.getbyId(technicianId);
        if (tech == null) throw new IllegalArgumentException("Technician not found: " + technicianId);

        // Optional: ensure technician is assigned to this request
        if (tr.getTechnician() != null && tr.getTechnician().getId() != technicianId) {
            throw new IllegalStateException("Technician is not assigned to this test request");
        }

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Empty file");
        }

        // Ensure upload directory exists
        Path dirPath = Paths.get(uploadDir);
        Files.createDirectories(dirPath);

        // Create a safe unique filename
        String original = file.getOriginalFilename();
        String filename = System.currentTimeMillis() + "_" + (original == null ? "report" : original.replaceAll("\\s+", "_"));
        Path target = dirPath.resolve(filename);
        Files.copy(file.getInputStream(), target);

        // Create and save Report entity
        Report report = new Report();
        report.setFilepath(target.toString());
        report.setUploadeddate(LocalDateTime.now());
        report.setTechnician(tech);

        // Link report <-> testRequest
        report.setTestRequest(tr);
        tr.setReport(report);

        // Persist report (because TestRequest -> Report is cascade = PERSIST/MERGE depending on your config,
        // but saving the report explicitly is safe)
        reportDao.save(report);

        // Update test request status
        tr.setStatus(Status.COMPLETED);
        testRequestDao.update(tr);
    }

}
