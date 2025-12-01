package com.healthcare.entity;

import java.util.ArrayList;
import java.util.List;

import com.healthcare.enums.Gender;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "patients")
public class Patient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@NotBlank(message = "Patient name is required")
	@Column(nullable = false)
	private String name;
	
	@NotBlank(message="Email is required")
	@Email(message = "Enter a valid email")
	@Column(nullable = false)
	private String email;
	
	@NotBlank(message = "Phone Number is required")
	@Pattern(regexp = "^[6-9]\\d{9}$",message = "Phone number must be 10 digits")
	@Column(nullable = false)
	private String phone;
	
	@NotNull(message="Age is required")
	@Min(value=0,message = "Age cannot be negative")
	@Column(nullable = false)
	private int age;
	
	@Enumerated(EnumType.STRING)
	@NotNull(message = "Gender is required")
	@Column(nullable = false)
	private Gender gender;
	
	@NotBlank(message = "Address is required")
	@Column(nullable = false)
	private String address;
	
	@OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<PatientAssignment> assignments = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<TestRequest> testRequests = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<Prescription> prescriptions = new ArrayList<>();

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<PatientAssignment> getAssignments() {
		return assignments;
	}

	public void setAssignments(List<PatientAssignment> assignments) {
		this.assignments = assignments;
	}

	public List<TestRequest> getTestRequests() {
		return testRequests;
	}

	public void setTestRequests(List<TestRequest> testRequests) {
		this.testRequests = testRequests;
	}

	public List<Prescription> getPrescriptions() {
		return prescriptions;
	}

	public void setPrescriptions(List<Prescription> prescriptions) {
		this.prescriptions = prescriptions;
	}

}
