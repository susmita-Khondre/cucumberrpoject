package com.SelDemo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTesting {
	RemoteWebDriver driver=null;
	@Parameters("Browser-Name")
	@BeforeMethod
	public void CrossBrowser(String browsername) {
if(browsername.equalsIgnoreCase("Chrome")) {
	driver=new ChromeDriver();
}else if(browsername.equalsIgnoreCase("FireFox")) {
	driver=new FirefoxDriver();
}else if(browsername.equalsIgnoreCase("Edge")) {
	driver=new EdgeDriver();
}
	}
	@Test
	public void getUrl() {
		driver.get("https://helloskillio.com/");
		   Actions actions = new Actions(driver);
		   actions.moveToElement(elementToHover().)
	}
	private WebElement elementToHover() {
		// TODO Auto-generated method stub
		return null;
	}
}
