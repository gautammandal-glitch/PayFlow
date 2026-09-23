package com.Payflow.TestCases;

import org.testng.Assert;

import com.Payflow.Base.DriversAndRepos;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MarketCategories {
	
	@Given("the user clicks on Market Categories")
	public void the_user_clicks_on_market_categories() {
	   DriversAndRepos.m.marketLink();
	}
	@When("the user searches for {string} in the search module")
	public void the_user_searches_for_in_the_search_module(String string) {
	    DriversAndRepos.m.searchStock(string);
	}
	@Then("ONGC should be displayed in the search results")
	public void ongc_should_be_displayed_in_the_search_results() {
	    Assert.assertEquals(DriversAndRepos.m.searchFirstCompanyResult(), "ONGC");
	}

}
