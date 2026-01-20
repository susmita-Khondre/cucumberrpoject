package com.MethodsOfWebdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Method1_VoidGetStringUrl {
	public static void main(String []args) {
	ChromeDriver driver=new ChromeDriver();
	//get url
	driver.get("https://www.testingshastra.com/");
	
	//get title
	String Title= driver.getTitle();
	System.out.println(Title);
	
	//Get PageSource
	String PageSource=driver.getPageSource();
	
	System.out.println(PageSource);

// FindElement (By by)
	
	
}
}
