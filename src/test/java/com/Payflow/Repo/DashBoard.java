package com.Payflow.Repo;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
public class DashBoard {
	public DashBoard(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
@FindBy(css = "button[class=\"secondary\"]") WebElement addMoney;
@FindBy(xpath = "//*[@class=\"checkout-brand\"]/div/div/h2") WebElement payflowCheckoutText;
@FindBy(css = "button[class=\"primary\"]") WebElement openMarketButton;
@FindBy(xpath = "//*[@class=\"page-title\"]/div/h1") WebElement marketPageHeading;
@FindBy(xpath = "//div[@class=\"amount-box\"]/label/input") WebElement addToAmount;
@FindBy(xpath = "//div[@class=\"pay-form\"]/label/input") WebElement UPIid;
@FindBy(xpath = "//div[@class=\"pay-form\"]/label[1]/input") WebElement cardNumber;
@FindBy(xpath = "//div[@class=\"pay-form\"]/label[2]/input") WebElement nameOnCard;
@FindBy(xpath = "//div[@class=\"split\"]/label[1]/input") WebElement month;
@FindBy(xpath = "//div[@class=\"split\"]/label[2]/input") WebElement cvv;
@FindBy(xpath = "//div[@class=\"pay-form\"]/label[1]/select") WebElement selectBank;
@FindBy(xpath = "//div[@class=\"pay-form\"]/label[2]/input") WebElement customerID;
@FindBy(xpath = "//div[@class=\"pay-form\"]/label[2]/input") WebElement mobileNumber;
@FindBy(css = "input[placeholder=\"Add wallet, e.g. PhonePe\"]") WebElement addWallet;
@FindBy(xpath = "//*[@class=\"method-row\"]/button") WebElement saveBtn;
@FindBy(css = "button[class=\"pay-now\"]") WebElement pay;
@FindBy(xpath = "//aside[@class=\"method-panel\"]/button") List<WebElement> paymethods;
@FindBy(css = "div[class=\"toast-card\"]") WebElement walletMessage;


public void addMoney() {
	addMoney.click();
}

public String payflowCheckout() {
	return payflowCheckoutText.getText();
}

public void openMarketButton() {
	openMarketButton.click();
}
public String marketPageHeading() {
	return marketPageHeading.getText();
}

public void addToAmount() {
	addToAmount.sendKeys("2000");
}

public void upiID() {
	UPIid.sendKeys("gautammandal@upi");
}
public void cardNumber() {
	cardNumber.sendKeys("9876765445677890");
}
public void nameOnCard() {
	nameOnCard.sendKeys("gautam mandal");
}
public void expiry() {
	month.sendKeys("11/32");
}
public void cvv() {
	cvv.sendKeys("123");
}
public void selectBank() {
	Select s = new Select(selectBank);
	s.selectByVisibleText("HDFC Bank");
}
public void customerOrUserID() {
	customerID.sendKeys("#1234456");
}
public void linkMobileNumber() {
	mobileNumber.sendKeys("9876543210");
}
public void addWallet() {
	addWallet.sendKeys("phone pe");
}
public void savebutton() {
	saveBtn.click();
}
public void pay() {
	pay.click();
}

public void paymentMethod(String paymentMethod) {
	for(WebElement paymethod:paymethods) {
		if (paymethod.getText().contains(paymentMethod)) {
			paymethod.click();
		}
	}
}

	public String walletMessage() {
		return walletMessage.getText();
	}
	
	
	
	
	

}
