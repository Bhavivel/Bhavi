package org.stepdefinition;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Reporting {
	
	public static void generateJVMReport(String jsonpath) {
		
		//Location
		File f = new File ("C:\\Users\\HP\\eclipse-workspace\\Cucumber1\\Reports\\jvmreport");
		
		//Configuration Class
		Configuration c = new Configuration(f, "OMR Application");
		
		c.addClassifications("jdk", "17.1");
		c.addClassifications("Cucumber", "4.8.0");
		
		//List
		List<String> li = new ArrayList<String>();
		
		li.add(jsonpath);
		
		//ReportBuilder
		
		ReportBuilder r = new ReportBuilder(li, c);
		
		r.generateReports();
		
		
	}

}
