package com.ecommerce.pageobjects;



import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

public class Loginpage {
	
           private WebDriver driver;
           
    final private By sigpbtn = By.xpath("//a[@title='Log in to your customer account']");
	final private By emaitf = By.id("email");
	final private By pastf = By.id("passwd");
	final private By signbtn = By.id("SubmitLogin");


	
	public  Loginpage(WebDriver driver) {
		this.driver = driver;
	}

	 
	public void dologin(String emailvalue, String passwordvalue ) {
		driver.findElement(sigpbtn).click();
		driver.findElement(emaitf).sendKeys(emailvalue);
		driver.findElement(pastf).sendKeys(passwordvalue);
		driver.findElement(signbtn).click();
	}
}

	

