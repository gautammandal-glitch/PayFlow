package com.Payflow.TestCases;

import org.testng.Assert;

import com.Payflow.Base.DriversAndRepos;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PayflowCheckout {

    @When("the user selects the {string} payment method")
    public void the_user_selects_the_payment_method(String paymentMethod) {
        DriversAndRepos.r.paymentMethod(paymentMethod);
    }

    @When("the user enters all the required details for {string}")
    public void the_user_enters_all_the_required_details_for(String paymentMethod) {

        if (paymentMethod.equalsIgnoreCase("UPI")) {

            DriversAndRepos.r.upiID();

        } else if (paymentMethod.equalsIgnoreCase("Card")) {

            DriversAndRepos.r.cardNumber();
            DriversAndRepos.r.expiry();
            DriversAndRepos.r.cvv();
            DriversAndRepos.r.nameOnCard();

        } else if (paymentMethod.equalsIgnoreCase("Net Banking")) {

            DriversAndRepos.r.selectBank();
            DriversAndRepos.r.customerOrUserID();

        } else if (paymentMethod.equalsIgnoreCase("Wallet")) {

            DriversAndRepos.r.linkMobileNumber();
            DriversAndRepos.r.addWallet();
        }
    }

    @When("the user clicks on the Pay button in the Pay Flow Checkout")
    public void the_user_clicks_on_the_button_in_the_pay_flow_checkout() {
        DriversAndRepos.r.pay();
    }

    @Then("Added amount to wallet should be displayed")
    public void added_amount_to_wallet_should_be_displayed() {

        String message = DriversAndRepos.r.walletMessage();

        Assert.assertTrue(
            message.contains("Added") || message.contains("wallet"),
            "Expected wallet confirmation message, but got: " + message
        );
    }
}
