package webtable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class dynamicWeb2 {
public static void main(String[] args) {
	RemoteWebDriver driver=new ChromeDriver();
	
	driver.get("https://practice.expandtesting.com/dynamic-table");
	
	String value= driver.findElement(By.xpath("//div[@class=\"table-responsive\"]//table//tbody//td[contains(text(),'System')]/following-sibling::td[contains(text(),\"%\")]")).getText();
	
	
	System.out.println(value);
}
}
