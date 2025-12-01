package com.healthcare.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration.Dynamic;


public class AppIntializer extends AbstractAnnotationConfigDispatcherServletInitializer{

	static {
	    System.out.println("===== AppIntializer Loaded =====");
	}
	
	@Override
	protected Class<?>[] getRootConfigClasses() {
		// TODO Auto-generated method stub
		return new Class[] {HibernateConfig.class,EmailConfig.class};
	}

	@Override
	protected Class<?>[] getServletConfigClasses() {
		// TODO Auto-generated method stub
		return new Class[] {WebMvcConfig.class};
	}

	@Override
	protected String[] getServletMappings() {
		// TODO Auto-generated method stub
		return new String[] {"/"};
	}
	
	@Override
	protected void customizeRegistration(Dynamic registration) {
	    String tempDir=System.getProperty("java.io.tmpdir");
		MultipartConfigElement multipartConfig =
	        new MultipartConfigElement(tempDir, 5242880, 20971520, 0);
	    registration.setMultipartConfig(multipartConfig);
	}

}
