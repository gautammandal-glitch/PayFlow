package com.Payflow.Repo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Market {
	public Market(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//*[@class=\"sidebar\"]/nav/button[2]") WebElement marketLink;
	@FindBy(css = "input[placeholder=\"Search stocks\"]") WebElement searchStock;
	@FindBy(xpath = "//*[@class=\"table-wrap\"]/table/tbody/tr/td/b") WebElement firstCompany;
	@FindBy(css = "button[class=\"buy\"]") WebElement firstBuy;
	@FindBy(css = "button[class=\"primary wide\"]") WebElement confirmBuy;
	@FindBy(css = "div[class=\"toast-card\"]") WebElement message;
	@FindBy(css = "button[class=\"watch\"]") WebElement wishlistIcon;
	
	
	
	public void marketLink() {
		marketLink.click();
	}
	public void searchStock(String search) {
		searchStock.sendKeys(search);
	}
	public String searchFirstCompanyResult() {
		return firstCompany.getText();
	}
	public void firstBuy() {
		firstBuy.click();
	}
	public String confirmBuyText() {
		return confirmBuy.getText();
	}
	public void confirmBuy() {
		confirmBuy.click();
	}
	public String message() {
		return message.getText();
	}
	public void wishlistIcon() {
		wishlistIcon.click();
	}
	
	
	

}
