package com.healthcare.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.healthcare.entity.Patient;
import com.healthcare.entity.PatientAssignment;
import com.healthcare.service.DoctorService;
import com.healthcare.service.PatientAssignmentService;
import com.healthcare.service.PatientService;
import com.healthcare.service.TechnicianService;

@Controller
@RequestMapping("/receptionist")
public class ReceptionistController {
	
	@Autowired private PatientService patientService;
	@Autowired private DoctorService doctorService;
	@Autowired private TechnicianService technicianService;
	@Autowired private PatientAssignmentService assignmentService;
	
	@GetMapping("/dashboard")
	public String dashboard() {
		return "receptionist-dashboard";
	}
	
	@GetMapping("/patients")
	public String listPatients(Model model) {
		model.addAttribute("patients",patientService.getAllPatients());
		return "patients-list";
	}
	
	@GetMapping("/patients/add")
	public String addPatientForm(Model model) {
		model.addAttribute("patient",new Patient());
		return "patient-form";
	}
	
	@PostMapping("/patients/save")
	public String savePatient(@ModelAttribute("patient") Patient patient) {
		if(patient.getId()==0) patientService.savePatient(patient);
		else patientService.updatePatient(patient);
		return "redirect:/receptionist/patients";
	}
	
	@GetMapping("/patients/edit/{id}")
	public String editPatient(@PathVariable("id") int id,Model model) {
		model.addAttribute("patient",patientService.getbyPatientId(id));
		return "patient-form";
	}
	
	@GetMapping("/patients/delete/{id}")
    public String deletePatient(@PathVariable int id) {
        patientService.deletePatient(id);
        return "redirect:/receptionist/patients";
    }
	
	 @GetMapping("/assign")
	 public String assignDoctorForm(Model model) {
	    model.addAttribute("assign", new PatientAssignment());
	    model.addAttribute("patients", patientService.getAllPatients());
	    model.addAttribute("doctors", doctorService.getAllDoctors());
	    return "assign-doctor";
	    }
	 @PostMapping("/assign/save")
	 public String saveAssignment(@ModelAttribute("assign") PatientAssignment assignment) {
	    assignmentService.savePatientAssignment(assignment);
	    return "redirect:/receptionist/patients";
	 }
}
