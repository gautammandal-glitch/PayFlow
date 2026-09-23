package com.Payflow.Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.Payflow.Repo.DashBoard;
import com.Payflow.Repo.Market;
import com.Payflow.Repo.Wishlist;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	

	    @Before
	    public void launchBrowser() {
	        DriversAndRepos.w = new ChromeDriver();
	        DriversAndRepos.w.manage().window().maximize();
	        DriversAndRepos.w.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        DriversAndRepos.r = new DashBoard(DriversAndRepos.w);
	        DriversAndRepos.m = new Market(DriversAndRepos.w);
	        DriversAndRepos.wh = new Wishlist(DriversAndRepos.w);
	    }

	    @After
	    public void tearBrowser() {
	        if (DriversAndRepos.w != null) {
	            DriversAndRepos.w.quit();
	        }

	       
	    }
	
	
	

}
