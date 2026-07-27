package com.omrbranch.stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC001_LoginStep {
	


	@Given("User is on the OMR Branch hotel page")
	public void userIsOnTheOMRBranchHotelPage() {
	   
	}
	@When("User enters {string} and {string}")
	public void userEntersAnd(String userName, String password) {
		
	    
	}
	@Then("User should verify success message after login {string}")
	public void userShouldVerifySuccessMessageAfterLogin(String syccessMessage) {
	    
	}
	


	@When("User enters {string} and {string} with enter key")
	public void userEntersAndWithEnterKey(String userName, String password) {

	}
	
	

	@Then("User should verify error message after login {string}")
	public void userShouldVerifyErrorMessageAfterLogin(String errorMessage) {
	    
	}










}
