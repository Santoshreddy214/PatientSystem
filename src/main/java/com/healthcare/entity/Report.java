package com.healthcare.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "reports")
public class Report {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String filepath;
	private LocalDateTime uploadeddate;
	
	 @ManyToOne
	 @JoinColumn(name = "technician_id")
	 private Technician technician;

	  @OneToOne
	  @JoinColumn(name = "test_request_id")
	  private TestRequest testRequest;

	  public int getId() {
		  return id;
	  }

	  public void setId(int id) {
		  this.id = id;
	  }

	  public String getFilepath() {
		  return filepath;
	  }

	  public void setFilepath(String filepath) {
		  this.filepath = filepath;
	  }

	  public LocalDateTime getUploadeddate() {
		  return uploadeddate;
	  }

	  public void setUploadeddate(LocalDateTime uploadeddate) {
		  this.uploadeddate = uploadeddate;
	  }

	  public Technician getTechnician() {
		  return technician;
	  }

	  public void setTechnician(Technician technician) {
		  this.technician = technician;
	  }

	  public TestRequest getTestRequest() {
		  return testRequest;
	  }

	  public void setTestRequest(TestRequest testRequest) {
		  this.testRequest = testRequest;
	  }
	  
}
