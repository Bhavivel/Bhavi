package org.runner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.stepdefinition.Reporting;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features= "src/test/resources/Feature Files",glue ="org.stepdefinition",dryRun = false, 
monochrome = false, 

plugin = {"rerun:C:\\Users\\HP\\eclipse-workspace\\Cucumber1\\Reports\\rerun\\omr.txt"})

public class TestReRunner {

	@AfterClass
	
	public static void aftClass() {
		
		Reporting.generateJVMReport("C:\\Users\\HP\\eclipse-workspace\\Cucumber1\\Reports\\jsonreport\\fb.json");
	}
	
}
