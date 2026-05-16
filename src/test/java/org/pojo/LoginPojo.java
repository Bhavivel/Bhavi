package org.pojo;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class LoginPojo extends BaseClass {

	// 1.Non-para constructor

	public LoginPojo() {
		PageFactory.initElements(driver, this);

	}

	// 2.WebElements as private23

	// user

	@FindBy(id = "email")
	private WebElement TxtEmail;

	// password
	@FindBy(id = "pass")
	private WebElement TxtPass;

	// login

	@FindBy(xpath = "//button[@value='login']")
	private WebElement BtnLogin;

	// 3.Getters to access those webelements outside of the class

	public WebElement getTxtEmail() {
		return TxtEmail;
	}

	public WebElement getTxtPass() {
		return TxtPass;
	}

	public WebElement getBtnLogin() {
		return BtnLogin;
	}

}
