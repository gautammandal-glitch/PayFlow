package com.Payflow.TestCases;

import org.testng.Assert;

import com.Payflow.Base.DriversAndRepos;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RemoveWishlist {
	
	@Given("the user clicks the Watchlist icon for the first company in the Market section")
	public void the_user_clicks_the_watchlist_icon_for_the_first_company_in_the_market_section() {
	    DriversAndRepos.m.wishlistIcon();
	}
	@Given("the user clicks on Watchlist Categories")
	public void the_user_clicks_on_watchlist_categories() {
	   DriversAndRepos.wh.watchlistLink();
	}
	@When("the user clicks the Watchlist icon to remove the stock from the Watchlist")
	public void the_user_clicks_the_watchlist_icon_to_remove_the_stock_from_the_watchlist() {
	    DriversAndRepos.m.wishlistIcon();
	}
	@Then("the {string} message should be displayed")
	public void the_message_should_be_displayed(String string) {
	   Assert.assertEquals(DriversAndRepos.m.message(), string);
	}

}
