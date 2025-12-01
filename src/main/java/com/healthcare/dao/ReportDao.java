package com.healthcare.dao;

import java.util.List;

import com.healthcare.entity.Report;

public interface ReportDao {
	
	void save(Report report);
	void update(Report report);
	void delete(int id);
	Report getbyId(int id);
	List<Report> getAll();
	
}
