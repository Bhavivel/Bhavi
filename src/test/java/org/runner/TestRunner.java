package org.runner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.stepdefinition.Reporting;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features= "src/test/resources/Feature Files",glue ="org.stepdefinition",dryRun = false, 
monochrome = false, plugin = {"html:C:\\Users\\HP\\eclipse-workspace\\Cucumber1\\Reports\\htmlreport",
"json:C:\\Users\\HP\\eclipse-workspace\\Cucumber1\\Reports\\jsonreport\\fb.json",
"junit:C:\\Users\\HP\\eclipse-workspace\\Cucumber1\\Reports\\junitreport\\face.xml"})

public class TestRunner {
	
	@AfterClass
	
	public static void aftClass() {
		
		Reporting.generateJVMReport("C:\\Users\\HP\\eclipse-workspace\\Cucumber1\\Reports\\jsonreport\\fb.json");
	}
	
	} 
