package com.anudip.org.day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class Test2 {

	public static void main(String[] args) {

		safaritest1();
	}

	private static void safaritest1() {

		SafariDriver driver = new SafariDriver();
		
		
		
		driver.get("https://www.google.com");
		
		driver.manage().window().maximize();
		
		WebElement searchBox = driver.findElement(By.name("q"));

		searchBox.sendKeys("Create Facbook Account");
		searchBox.submit();
		
		
	}

}
