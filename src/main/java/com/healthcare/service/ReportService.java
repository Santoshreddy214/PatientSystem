package com.healthcare.service;

import java.util.List;

import com.healthcare.entity.Report;

public interface ReportService {
	
	void saveReport(Report report);
	void updateReport(Report report);
	void deleteReport(int id);
	Report getbyReportId(int id);
	List<Report> getAllReports();
	
}
