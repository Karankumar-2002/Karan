package com.ecommerce.testcase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.basetest.basetest;
import com.ecommerce.pageobjects.Loginpage;

public class signuppage extends basetest{
	//WebDriver driver;
	// Loginpage lp ;
	
	
	@Test
	public void emptyfield() {
	//	Loginpage lp = new Loginpage(driver);
		lp.dologin(" ", " ");
	}
	
		@Test
		public void register() {
			//   Loginpage  lp = new Loginpage(driver);
			   lp.dologin("suman@gmail.com", "suman@2002");
		}
		
	}

