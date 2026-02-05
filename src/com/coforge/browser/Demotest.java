package com.coforge.browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demotest {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://saucelabs.com/");
		driver.manage().window().maximize(); //to maximize the browser 
		driver.quit();
		
		
	}

}
