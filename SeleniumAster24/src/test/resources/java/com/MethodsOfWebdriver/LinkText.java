package com.MethodsOfWebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkText {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.carwale.com");

	driver.findElement(By.xpath("//input[@suffixpositionclassname=\"o-T\"]")).sendKeys("SUV 700");
	
	
	
}
}
