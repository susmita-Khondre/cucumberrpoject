package com.MakeMyTrip;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class HotelBooking {
	
public static void login() throws InterruptedException {
	 RemoteWebDriver driver=new ChromeDriver();
	 
	 driver.get("https://www.makemytrip.com/hotels/hotel-listing/?_uCurrency=INR&checkin=06232025&checkout=06242025&city=CTGOI&country=IN&locusId=CTGOI&locusType=city&regionNearByExp=3&roomStayQualifier=2e0e&rsc=1e2e0e&searchText=Goa");
	// Thread.sleep(6000);
	// driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
	 
	 

}
		
 public static void main(String[] args) throws InterruptedException {
	 login();
}   
 
}
