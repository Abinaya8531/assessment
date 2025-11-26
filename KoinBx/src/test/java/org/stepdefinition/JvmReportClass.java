package org.stepdefinition;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import cucumber.api.cli.Main;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class JvmReportClass {
	
	
	
	
	public static void createJvmReport(String jsonFile) {
		
		
	File f = new File("C:\\Users\\Syed Irfan\\eclipse-workspace\\KoinBx\\JVMReport");
		
		Configuration c = new Configuration(f, "Facebook");
		
		c.addClassifications("Windows version", "windows 10");
		c.addClassifications("program language", "Java");
		c.addClassifications("Testing tool", "Java Selenium");
		
		List<String> l = new ArrayList<>();
		l.add(jsonFile);
		
		
		ReportBuilder r = new ReportBuilder(l, c);
		r.generateReports();
	}
	
	

}
