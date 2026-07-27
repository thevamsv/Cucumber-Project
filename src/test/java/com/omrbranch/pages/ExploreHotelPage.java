package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.omrbranch.utility.BaseClass;

public class ExploreHotelPage extends BaseClass {
	
	@FindBy(xpath = "//a[contains(text(),'Vandhiya Thevan')]")
	private WebElement txtLoginSuccessMessage;
	
	public String txtLoginSuccessMessage() {
		String textElement = getTextElement(txtLoginSuccessMessage);
		return textElement;

	}

}
