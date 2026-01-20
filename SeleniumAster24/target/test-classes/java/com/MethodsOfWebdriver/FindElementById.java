package com.MethodsOfWebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementById {

	public void m1(){
	ChromeDriver driver =new ChromeDriver();
	driver.get("https://www.selenium.dev/");
WebElement e= driver.findElement(By.className("d-1 fw-bold"));
	String s=e.getText();
	System.out.println(s);
	}
	public static void main(String[] args) {
		new FindElementById().m1();
}
}
