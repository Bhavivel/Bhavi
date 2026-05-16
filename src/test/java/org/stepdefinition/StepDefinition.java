package org.stepdefinition;

import java.time.Duration;

import org.baseclass.BaseClass;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pojo.ForgotPojo;
import org.pojo.LoginPojo;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClass {

	public LoginPojo l;
	public ForgotPojo f;

	@Given("user enter omr application")
	public void user_enter_omr_application() {

		browserLaunch();
		urlLanch("https://www.omrbranch.com/");
		maximizeUrl();

	}

// Login Methods
	@When("user enter invalid username and invalid password")
	public void user_enter_invalid_username_and_invalid_password() {
		l= new LoginPojo();
		valuePass(l.getTxtEmail(),"Bhavi123@gmail.com");
		valuePass(l.getTxtPass(), "Bhavi123");
		
	}
	
	@When("user enter valid username and invalid password")
	public void user_enter_valid_username_and_invalid_password() {
		l= new LoginPojo();
		valuePass(l.getTxtEmail(),"Shiva123@gmail.com");
		valuePass(l.getTxtPass(),"Shiva123");
	}
	
	
	@And("user click the login button")
	public void user_click_the_login_button() {
		
	}
	
	@Then("user should be in a invalid credential page")
	public void user_should_be_in_a_invalid_credential_page() {
	}	
	
	
	//Forgot Button
		
	@Given("user click login button")
	public void user_click_login_button() {
		f = new ForgotPojo();
		toClick(f.getForgotBtn());

	}

	@When("user enter email address")
	public void user_enter_email_address() {
		
		f= new ForgotPojo();
		
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        
        WebElement emailField = wait.until(ExpectedConditions.elementToBeClickable(f.getEmaillogin()));
        
        
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", emailField);
        
        
        emailField.clear();
        emailField.sendKeys("Cucumber123@gmail.com");

}

	@Then("user click submit button")
	public void user_click_submit_button() {
		f = new ForgotPojo();
		toClick(f.getSubmitBtn());

	}
	
	@When ("user enter {string} and {string}")
	public void user_enter_and(String user, String pass) {
		l=new LoginPojo();
		
		valuePass(l.getTxtEmail(),user);
		valuePass(l.getTxtPass(),pass);
	}

}