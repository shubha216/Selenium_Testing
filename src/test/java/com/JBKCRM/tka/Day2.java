package com.JBKCRM.tka;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day2 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
//		WebElement txtsearch = driver.findElement(By.className("Pke_EE"));
//		txtsearch.sendKeys("Laptop");

//		WebElement LinkMyMitra = driver.findElement(By.linkText("Myntra"));
//		LinkMyMitra.click();
//		
//		WebElement LinkMyMitra = driver.findElement(By.partialLinkText("Mynt"));
//		LinkMyMitra.click();

//		WebElement linklogin = driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div[2]/div[3]/div/div/div/a"));
//		linklogin.click();

		WebElement login = driver.findElement(By.linkText("Login"));
		login.click();
//		WebElement linklogin = driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div[1]/div[2]/div[3]/div/div/div/a"));
//		linklogin.click();
//		WebElement txtEmail = driver.findElement(By.className("yXUQVt"));
//		txtEmail.sendKeys("shubhamjadhav925280@gmail.com");
//		WebElement btnRequest = driver.findElement(By.cssSelector("#container > div > div.StwjOv > div > div.SXcjUN.col.col-3-5 > div > form > div.q2U9_I > button"));
//		btnRequest.click();
		WebElement loginlink = driver.findElement(By.partialLinkText("New to Flipkart"));
		loginlink.click();

		
		


	}

}
