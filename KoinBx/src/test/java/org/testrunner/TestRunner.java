package org.testrunner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.stepdefinition.JvmReportClass;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;


@RunWith(Cucumber.class)
@CucumberOptions(features ="C:\\Users\\Syed Irfan\\eclipse-workspace\\KoinBx\\src\\test\\resources\\Login.feature",
				glue = "org.stepdefinition",
				monochrome = true,
				plugin = {"html:HTML Report","json:JsonReport\\jsonReport.json"}
				)

public class TestRunner {

	@AfterClass
	public static void report() {
		
		 String jsonPath = System.getProperty("user.dir") + "/JsonReport/jsonReport.json";
		
		JvmReportClass.createJvmReport(jsonPath);

	}
}
