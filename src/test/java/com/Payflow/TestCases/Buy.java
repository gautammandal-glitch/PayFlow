package com.Payflow.TestCases;

import org.testng.Assert;

import com.Payflow.Base.DriversAndRepos;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Buy {

	@When("the user clicks on Buy for the first displayed company")
	public void the_user_clicks_on_buy_for_the_first_displayed_company() {
	   DriversAndRepos.m.firstBuy();
	}
	@Then("the order Confirmation popup should be displayed with the button {string} in it")
	public void the_order_confirmation_popup_should_be_displayed_with_the_button_in_it(String string) {
	    Assert.assertEquals(DriversAndRepos.m.confirmBuyText(), string);
	}
	
}
