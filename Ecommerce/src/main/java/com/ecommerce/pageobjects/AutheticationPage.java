package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AutheticationPage {
     private   WebDriver driver;
     
 final private By sigpbtn = By.xpath("//a[@title='Log in to your customer account']");
	final private By emaitf = By.id("email");
	final private By pastf = By.id("passwd");
	final private By signbtn = By.id("SubmitLogin");

//Elements for verification 
	
	  final private  By cartbtn = By.xpath("//b[.='Cart']");
	   final private By womenelement = By.xpath("//a[@title='Women']");
	   final private  By tshirtselement = By.xpath("//a[@title='T-shirts']");
	   final private  By blogelement = By.xpath("//a[@title='Blog']");
	   final private By  drresselement = By.xpath("//a[@title='Dresses']");
	
	public  AutheticationPage(WebDriver driver) {
		this.driver = driver;
	}

	 
	public void dologin(String emailvalue, String passwordvalue ) {
		driver.findElement(sigpbtn).click();
		driver.findElement(emaitf).sendKeys(emailvalue);
		driver.findElement(pastf).sendKeys(passwordvalue);
		driver.findElement(signbtn).click();
	}
}

        

