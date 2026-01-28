package com.ecommerce.basetest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;

import com.ecommerce.browserfactory.Browsermanager;
import com.ecommerce.pageobjects.Loginpage;
import com.ecommerce.testcase.signuppage;

public class basetest  {
	
	 private WebDriver  driver;
	protected  Loginpage lp;
	
	@BeforeTest
	public void precondition() {
		      Browsermanager manager = new Browsermanager();
		     driver =  manager.browserinit("chrome");
		     driver.manage().window().maximize();
		     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		     driver.manage().deleteAllCookies();
		     driver.get("http://www.automationpractice.pl/index.php");
		      lp = new Loginpage(driver);
		     
	}
	
	@AfterMethod
	public void postcondition() {
		driver.quit();
	}
	
	

}
