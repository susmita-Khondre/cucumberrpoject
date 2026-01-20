package com.WindowHandles1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandledemo {
public static void main(String[] args) {
	
	ChromeDriver driver =new ChromeDriver();
driver.get("https://www.makemytrip.com/");
driver.manage().window().maximize();
driver.findElement(By.xpath("//span[@data-cy=\"closeModal\"]")).click();

driver.findElement(By.xpath("//span[@data-cy=\"viewAllCta\"]")).click();

	
	
}
}
