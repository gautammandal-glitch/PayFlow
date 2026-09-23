package com.Payflow.Repo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Wishlist {
	
	public Wishlist(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//*[@class=\"sidebar\"]/nav/button[5]") WebElement watchlistLink;
	
	public void watchlistLink() {
		watchlistLink.click();
	}
	

}
