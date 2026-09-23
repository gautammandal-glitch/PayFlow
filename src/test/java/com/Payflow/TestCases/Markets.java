package com.Payflow.TestCases;

import org.testng.Assert;

import com.Payflow.Base.DriversAndRepos;
import com.Payflow.Repo.DashBoard;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Markets {

	@When("the user clicks on the Open Market button")
	public void the_user_clicks_on_the_open_market_button() {
		DriversAndRepos.r.openMarketButton();
	}
	@Then("the Market page should be displayed")
	public void the_page_should_be_displayed() {
		Assert.assertEquals(DriversAndRepos.r.marketPageHeading(), "Market");
	}
	
}
