package com.ecommerce.browserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Browsermanager {

	 private WebDriver driver;
	
	public WebDriver browserinit (String browserName){
		             browserName  =  browserName.toLowerCase();
		             switch (browserName) {
					case "chrome":
                    driver = new ChromeDriver();						
						break;
					case "edge":
	                    driver = new EdgeDriver();						
							break;
					case "firefox":
	                    driver = new FirefoxDriver();						
							break;
					default:
					System.out.println("===INVALID BROWSER ");
					}
		             return driver;
		
	}
}
