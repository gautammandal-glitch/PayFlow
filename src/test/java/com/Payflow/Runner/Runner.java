package com.Payflow.Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		features = "Features",
		glue = {"com.Payflow.TestCases","com.Payflow.Base"},
//		dryRun = true,
		plugin = {"pretty", "html:target/cucumber-reports.html"}
		)

public class Runner extends AbstractTestNGCucumberTests {

}
