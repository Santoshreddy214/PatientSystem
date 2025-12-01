package com.healthcare.controller;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.healthcare.entity.Doctor;
import com.healthcare.entity.Patient;
import com.healthcare.entity.PatientAssignment;
import com.healthcare.entity.Prescription;
import com.healthcare.entity.Report;
import com.healthcare.entity.TestRequest;
import com.healthcare.entity.User;
import com.healthcare.enums.Status;
import com.healthcare.service.EmailService;
import com.healthcare.service.PatientAssignmentService;
import com.healthcare.service.PatientService;
import com.healthcare.service.PrescriptionService;
import com.healthcare.service.ReportService;
import com.healthcare.service.TechnicianService;
import com.healthcare.service.TestRequestService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/doctor")
public class DoctorController {
	
	@Autowired private TestRequestService testRequestService;
    @Autowired private ReportService reportService;
    @Autowired private PrescriptionService prescriptionService;
    @Autowired private PatientAssignmentService patientAssignmentService;
    @Autowired private TechnicianService technicianService;
    @Autowired private EmailService emailService;
    @Autowired private PatientService patientService;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedUser");
        Doctor doctor = user.getDoctor();
        List<PatientAssignment> assignedPatients = patientAssignmentService.getAllPatientAssignmentstoDoctor(doctor);
        model.addAttribute("assignedPatients", assignedPatients);
        return "doctor-dashboard";
    }

    @GetMapping("/request-test/{patientId}")
    public String requestTestForm(@PathVariable("patientId") int patientId, Model model) {
        TestRequest tr = new TestRequest();
        model.addAttribute("testRequest", tr);
        model.addAttribute("technicians",technicianService.getAllTechnicians());
        model.addAttribute("patientId", patientId);
        return "doctor-request-test";
    }

    @PostMapping("/request-test/save")
    public String saveTestRequest(@ModelAttribute("testRequest") TestRequest testRequest,
                                  HttpSession session) {
        testRequest.setStatus(Status.PENDING);
        Doctor doctor = ((User) session.getAttribute("loggedUser")).getDoctor();
        testRequest.setDoctor(doctor);
        testRequestService.saveTestRequest(testRequest);
        return "redirect:/doctor/dashboard";
    }

    @GetMapping("/prescribe/{patientId}")
    public String prescribeForm(@PathVariable("patientId") int patientId, Model model) {
        model.addAttribute("prescription", new Prescription());
        model.addAttribute("patientId", patientId);
        return "doctor-prescribe";
    }

    @PostMapping("/prescribe/save")
    public String savePrescription(@ModelAttribute("prescription") Prescription prescription,HttpSession session) {
        Doctor doctor=((User) session.getAttribute("loggedUser")).getDoctor();
        prescription.setDoctor(doctor);
    		prescriptionService.savePrescription(prescription);
    		
    		//emailService.sendEmail("santoshreddy1413@gmail.com", "Demo", "Hello this for testing", null);
    		sendEmail(prescription);
    		
    		return "redirect:/doctor/dashboard";
    }
    
    @GetMapping("/test-results")
    public String viewComletedTests(HttpSession session, Model model) {
    		User user=(User) session.getAttribute("loggedUser");
    		Doctor doctor=user.getDoctor();
    		
    		List<TestRequest> tests=testRequestService.getRequestsByDoctor(doctor);
    		model.addAttribute("tests",tests);
    		return "doctor-test-results";
    }
    
    public void sendEmail(Prescription prescription) {
    		System.out.println("Entered into emial method");
    		if(prescription.getPatient()==null)return;
    		
    		Patient patient=patientService.getbyPatientId(prescription.getPatient().getId());
    		
    		String patientEmail=patient.getEmail();
    		if(patientEmail==null || patientEmail.isEmpty()) return;
    		
    		String subject="Helath Report";
    		StringBuilder body=new StringBuilder();
    		body.append("Dear").append(patient.getName()).append(",\n\n");
    		body.append("Your prescription:\n");
    		body.append(prescription.getMedicines()).append("\n\n");
    		if(prescription.getAdvice()!=null && !prescription.getAdvice().isBlank()) {
    			body.append("Doctor Advice:"+prescription.getAdvice()).append("\n\n");
    		}
    		body.append("Best Regards,\n");
    		body.append("HelathCare Team.");
    		
    		List<TestRequest> completedTests=testRequestService.getCompletedTestsByPatient(prescription.getPatient().getId());
    		List<File> attachments=new ArrayList<>();
    		String rootPath=System.getProperty("user.dir");
    		
    		for (TestRequest tr : completedTests) {
    		    Report r = tr.getReport();
    		    if (r != null) {
    		        File reportFile = new File(rootPath + "/uploads/reports/" + r.getFilepath());
    		        if (reportFile.exists()) {
    		            attachments.add(reportFile);
    		        }
    		    }
    		}
    		
    		emailService.sendEmail(patientEmail, subject, body.toString(), attachments);
    }
	
}
