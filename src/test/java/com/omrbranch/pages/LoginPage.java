package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.omrbranch.utility.BaseClass;

public class LoginPage extends BaseClass {
	
	@FindBy(id = "email")
	private WebElement txtEmailId;
	
	@FindBy(id = "pass")
	private WebElement txtPassword;
	
	@FindBy(xpath = "//button[text()='Login']")
	private WebElement btnLogin;
	
	@FindBy(id = "errorMessage")
	private WebElement txtLoginErrorMessage;
	
	public void Login(String email, String pass) {
		sendKeysElement(txtEmailId, email);
		sendKeysElement(txtPassword, pass);
		clickElement(btnLogin);
	
		
		

	}
	

}
