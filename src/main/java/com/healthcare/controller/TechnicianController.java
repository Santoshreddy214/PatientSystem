package com.healthcare.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.healthcare.entity.Report;
import com.healthcare.entity.Technician;
import com.healthcare.entity.TestRequest;
import com.healthcare.entity.User;
import com.healthcare.enums.Status;
import com.healthcare.service.ReportService;
import com.healthcare.service.TestRequestService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/technician")
public class TechnicianController {
	
	@Autowired private TestRequestService testRequestService;
    @Autowired private ReportService reportService;

    @GetMapping("/dashboard")
	public String dashboard(HttpSession session, Model model) {
        Technician technician = ((User) session.getAttribute("loggedUser")).getTechnician();
        List<TestRequest> requests = testRequestService.getRequestsByTechnician(technician);
        model.addAttribute("requests", requests);
        return "technician-dashboard";
    }

    @GetMapping("/upload/{id}")
    public String uploadForm(@PathVariable("id") int id, Model model) {
        model.addAttribute("testRequestId", id);
        model.addAttribute("report", new Report());
        return "technician-upload";
    }

    @PostMapping("/upload/save")
    public String uploadReport(@RequestParam("file") MultipartFile file,
                               @RequestParam("testRequestId") int testRequestId,HttpSession session) throws IOException {
       
	    	if(!file.isEmpty()) {
	    		String rootPath=System.getProperty("user.dir");
	        
	    		Path uploadPath=Paths.get(rootPath,"uploads","reports");
	    		
	    		if(!Files.exists(uploadPath)) {
	    			Files.createDirectories(uploadPath);
	    		}
	    		
	    		String originalName=file.getOriginalFilename();
	    		String fileName=System.currentTimeMillis()+"_"+originalName;
	    		
	    		Path fileLocation=uploadPath.resolve(fileName);
	    		
	    		Files.copy(file.getInputStream(), fileLocation);
	    		
	        
	        User user=(User) session.getAttribute("loggedUser");
	        
	        TestRequest tr = testRequestService.getbyTestRequestId(testRequestId);
	        
	        Report report = new Report();
	        report.setFilepath(fileName);
	        report.setUploadeddate(LocalDateTime.now());
	        report.setTechnician(user.getTechnician());
	        report.setTestRequest(tr);
	        
	        reportService.saveReport(report);
	
	        
	        tr.setStatus(Status.COMPLETED);
	        testRequestService.updateTestRequest(tr);
	    	}
        return "redirect:/technician/dashboard";
    }
    
    @GetMapping("/view-report")
    public ResponseEntity<Resource> viewReport(@RequestParam("filename") String filename) throws IOException {
        String rootPath = System.getProperty("user.dir");
        Path filePath = Paths.get(rootPath,"uploads","reports").resolve(filename);

        if (!Files.exists(filePath)) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new UrlResource(filePath.toUri());
        
        
        String ContentType=Files.probeContentType(filePath);
        
        
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                .header(HttpHeaders.CONTENT_TYPE,ContentType)
                .body(resource);
    }
}
