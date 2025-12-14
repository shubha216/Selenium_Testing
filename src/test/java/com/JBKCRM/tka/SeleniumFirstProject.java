package com.JBKCRM.tka;

import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumFirstProject {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();

//		String actualURL = driver.getCurrentUrl();
//		if (actualURL.contains("official.selenium")) {
//			System.out.println("Test Case Pass!!!!");
//		} else {
//			System.out.println("Test Case Failed!!!!");
//		}
//		String actualPageTitle = driver.getTitle();
//		String expectedPageTitle = "Welcome to selenium";
//		if(actualPageTitle.equals(expectedPageTitle)) 
//		{
//			System.out.println("Test Case Pass!!!");
//		} else {
//			System.out.println("Test Case Failed!!!!");
//		}
		
         
	}
}
