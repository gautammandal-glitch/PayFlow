package com.Payflow.TestCases;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;

import com.Payflow.Base.DriversAndRepos;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class WishList {
	
	@When("the user clicks on the Watchlist icon for the first displayed company")
	public void the_user_clicks_on_the_watchlist_icon_for_the_first_displayed_company() {
	    DriversAndRepos.m.wishlistIcon();
	}
	@Then("the message Added to Watchlist should be displayed")
	public void the_message_added_to_watchlist_should_be_displayed() {
	    Assert.assertEquals(DriversAndRepos.m.message(), "Added to Watchlist"); 
	}

}
