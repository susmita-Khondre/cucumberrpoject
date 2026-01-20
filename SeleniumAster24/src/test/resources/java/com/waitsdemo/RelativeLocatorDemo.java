package com.waitsdemo;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocatorDemo {

	
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver ();
		
		driver.get("https://www.lenskart.com/eyeglasses/collections/all-computer-glasses.html");
		By contactlenses=RelativeLocator.with(By.xpath("//a[@id=\"lrd11\"]")).toRightOf(By.xpath("//a[@id=\"lrd2\"]"));
		driver.findElement(contactlenses).click();
		
		
		
		
		
	}
}
