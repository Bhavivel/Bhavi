package org.pojo;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TextBoxPojo extends BaseClass{

	public TextBoxPojo() {
		PageFactory.initElements(driver,this);
	}
	
	//signup here
	@FindBy(xpath="//a[@data-target='#opensignup']")
	private WebElement signupHere;
	
	//First name field
	@FindBy(xpath="//input[@placeholder=\"First Name*\"]")
	private WebElement txtFirstName;
	
	//Last name
	@FindBy(xpath="//input[@placeholder=\"Last Name*\"]")
	private WebElement txtLastName;
	
	//Email field
	@FindBy(xpath="(//input[@placeholder=\"Email Address*\"])[2]")
	private WebElement txtEmail;
	
	//contact number
	@FindBy(xpath="//input[@name=\"mobile_number\"]")
	private WebElement txtNumber;
	
	//Password
	@FindBy(xpath = "(//input[@type=\"password\"])[3]")
	private WebElement passWord;
	
	//Submit button
	@FindBy(xpath = "(//button[@type=\"submit\"])[3]")
	private WebElement btnSubmit;
	
	//Getters

	public WebElement getSignupHere() {
		return signupHere;
	}

	public WebElement getTxtFirstName() {
		return txtFirstName;
	}

	public WebElement getTxtLastName() {
		return txtLastName;
	}

	public WebElement getTxtEmail() {
		return txtEmail;
	}

	public WebElement getTxtNumber() {
		return txtNumber;
	}

	public WebElement getPassWord() {
		return passWord;
	}

	public WebElement getBtnSubmit() {
		return btnSubmit;
	}
	
}
