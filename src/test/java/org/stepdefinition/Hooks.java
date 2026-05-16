package org.stepdefinition;

import org.baseclass.BaseClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.core.api.Scenario;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseClass {

	@Before(order = 1)
	public void bef1() {
		System.out.println("bef1");
	}

	@Before(order = 2)
	public void bef2() {
		System.out.println("bef2");
	}

	@Before

	public void bef() {
		browserLaunch();
		maximizeUrl();

	}

	@After(order = 1)
	public void aft2() {
		System.out.println("aft2");
	}

	@After(order = 2)
	public void aft1() {
		System.out.println("aft1");
	}

	@After
	public void aft(Scenario s) {

		if (s.isFailed()) {

			TakesScreenshot tk = (TakesScreenshot) driver;
			byte[] sc = tk.getScreenshotAs(OutputType.BYTES);
			s.embed(sc, "omr.png");
		}

		toQuite();
	}

}
