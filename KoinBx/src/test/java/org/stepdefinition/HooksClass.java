package org.stepdefinition;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.utilities.ReusableClass;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;

public class HooksClass extends ReusableClass {

	@Before
	public void preCondition() {

		
		browserConfiguration();
		maxWindow();

	}
	
	

	@After(order = 10)
	public void report(Scenario s) {

		 TakesScreenshot ts = (TakesScreenshot)driver;
		 byte[] screenshotAs = ts.getScreenshotAs(OutputType.BYTES);
		
		 if(s.isFailed()) {
			 s.embed(screenshotAs, "koinBx.png");
		 }

	}
	
	@After(order = 5)
	public void postCondition() {

		 //CloseBrowser();

	}

}
