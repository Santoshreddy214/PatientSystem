package com.healthcare.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "doctors")
public class Doctor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@NotBlank(message = "Name is required")
	@Column(nullable = false)
	private String name;
	
	@NotBlank(message = "Specialization is required")
	@Column(nullable = false)
	private String specialization;
	
	@OneToOne
	@JoinColumn(name="user_id")
	private User user;
	
	@OneToMany(mappedBy = "doctor", cascade = {CascadeType.PERSIST,CascadeType.MERGE})
	private List<PatientAssignment> patientsAssignments=new ArrayList<>();
	
	@OneToMany(mappedBy = "doctor", cascade = {CascadeType.PERSIST,CascadeType.MERGE})
	private List<TestRequest> testRequests=new ArrayList<>();

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<PatientAssignment> getPatientsAssignments() {
		return patientsAssignments;
	}

	public void setPatientsAssignments(List<PatientAssignment> patientsAssignments) {
		this.patientsAssignments = patientsAssignments;
	}

	public List<TestRequest> getTestRequests() {
		return testRequests;
	}

	public void setTestRequests(List<TestRequest> testRequests) {
		this.testRequests = testRequests;
	}
	
	
	
}
