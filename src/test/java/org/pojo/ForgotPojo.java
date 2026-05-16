package org.pojo;

import org.baseclass.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ForgotPojo extends BaseClass {

	public ForgotPojo() {

		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="(//a[@type='text'])[1]")
	private WebElement forgotBtn;

	@FindBy(xpath = ("//input[@id=\"forgot_email\"]"))
	private WebElement txtEmail;

	@FindBy(xpath = "(//button[@type='submit'])[2]")
	private WebElement SubmitBtn;

	public WebElement getForgotBtn() {
		return forgotBtn;
	}

	public WebElement getEmaillogin() {
		return txtEmail;
	}

	public WebElement getSubmitBtn() {
		return SubmitBtn;
	}

		
}
