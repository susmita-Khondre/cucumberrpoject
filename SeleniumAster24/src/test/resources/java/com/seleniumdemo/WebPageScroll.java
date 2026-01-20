package com.seleniumdemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebPageScroll {
	public static void close() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get("https://www.makemytrip.com/");

		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span[class='commonModal__close']")));
		//**************** Click/*********************//
		driver.executeScript("document.querySelector(\"span[class='commonModal__close']\").click()");
		Thread.sleep(3000);		//driver.executeScript("document.querySelector(\"label[for='fromCity']\").click()");
		driver.findElement(By.xpath("//span[contains(text(),'From')]")).click();
		
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("input[placeholder=\"From\"]")).sendKeys("Mumbai, India");
		
		//driver.executeScript("document.querySelector(\"input[placeholder='From']\").value=\"Mumbai\"");
		driver.findElement(By.xpath("//li/descendant::p[contains(text(),'Mumbai')]")).click();
	    //driver.findElement(By.xpath("//p[contains(text(),\"Mumbai, India\")]")).click();
	

		//driver.executeScript("window.scrollBy(0, 500)");
		
		
	}

	public static void main(String[] args) throws InterruptedException {
		close();
		
	}

}
