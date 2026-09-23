package com.Payflow.TestCases;
import org.testng.Assert;

import com.Payflow.Base.DriversAndRepos;
import com.Payflow.Base.Hooks;
import com.Payflow.Repo.DashBoard;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class AddMoney {
	
	@Given("the user is redirected to the {string} page")
	public void the_user_is_redirected_to_the_page(String string) {
	     DriversAndRepos.r = new DashBoard(DriversAndRepos.w);
	     DriversAndRepos.w.get(string);
	}
	@When("the user clicks on the Add Money button")
	public void the_user_clicks_on_the_add_money_button() {
		DriversAndRepos.r.addMoney();
	}
	@Then("Pay Flow Checkout should be displayed")
	public void should_be_displayed() {
	    Assert.assertEquals(DriversAndRepos.r.payflowCheckout(), "Pay Flow Checkout");
	}
}