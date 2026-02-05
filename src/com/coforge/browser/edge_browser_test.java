package com.coforge.browser;

import org.openqa.selenium.edge.EdgeDriver;

public class edge_browser_test {

	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize(); //to maximize the browser 
		driver.quit();
		

	}

}
