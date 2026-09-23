package com.Payflow.TestCases;

import org.testng.Assert;

import com.Payflow.Base.DriversAndRepos;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ConfirmBuy {

	@When("the user clicks on Confirm Buy button in the order completion popup")
	public void the_user_clicks_on_confirm_buy_button_in_the_order_completion_popup() {
	    DriversAndRepos.m.confirmBuy();
	}
	@Then("the message stock purchased should be displayed")
	public void the_message_stock_purchase_should_be_displayed() {
       Assert.assertEquals(DriversAndRepos.m.message(), "Stock Purchased");
	}

}
