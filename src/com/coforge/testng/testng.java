package com.coforge.testng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class testng {
	@Test
	public void  ChromeTest() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize(); //to maximize the browser 
		driver.quit();
		
	}
	@Test
	public void FireFoxTest() {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize(); //to maximize the browser 
		driver.quit();
	}
	@Test
	public void EdgeTest() {
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize(); //to maximize the browser 
		driver.quit();
	}
	

} 
