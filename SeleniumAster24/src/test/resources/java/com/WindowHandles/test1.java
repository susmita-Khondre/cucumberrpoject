package com.WindowHandles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;

public class test1 {


public static void OneWayFlightSerch() throws InterruptedException {

	WebDriver driver = new ChromeDriver();

	driver.get("https://www.makemytrip.com/");

	driver.manage().window().maximize();



	WebDriver wait = new WebDriver(driver, Duration.ofSeconds(5),Duration.ofMillis(500));

	wait.until(ExpectedCondition.elementToBeClickable(By.xpath("//span[@class='commonModal__close']")));



	driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();



	wait.until(ExpectedCondition.elementToBeClickable(By.xpath("//div[@class=\"flt_fsw_inputBox searchCity inactiveWidget \"]")));

	driver.findElement(By.xpath("//div[@class=\"flt_fsw_inputBox searchCity inactiveWidget \"]")).click();

	

	wait.until(ExpectedCondition.elementToBeClickable(By.xpath("//input[@placeholder='From']")));

	driver.findElement(By.xpath("//*[@aria-autocomplete=\"list\"]")).sendKeys("Pune");

	

	wait.until(ExpectedCondition.elementToBeClickable(By.xpath("//div[@class=\"makeFlex appendTop12  forHideundefined\"]")));

	driver.findElement(By.xpath("//div[@class=\"makeFlex appendTop12  forHideundefined\"]")).click();



	wait.until(ExpectedCondition.elementToBeClickable(By.xpath("//div[@class=\"flt_fsw_inputBox searchToCity inactiveWidget \"]")));

	driver.findElement(By.xpath("//div[@class=\"flt_fsw_inputBox searchToCity inactiveWidget \"]")).click();

	

	driver.findElement(By.xpath("//input[@placeholder=\"To\"]")).sendKeys("Goa");

	

	Thread.sleep(2000);

		

	driver.findElement(By.xpath("//P[text()='Goa - Dabolim Airport, India']")).click();

			

	

	//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label=\"Sun Jun 15 2025\"]")));

	//driver.findElement(By.xpath("//div[@aria-label='Sun Jun 15 2025']"));

	wait.until(ExpectedCondition.elementToBeClickable(By.xpath("//div[@aria-label=\"Sun May 18 2025\"]")));

	driver.findElement(By.xpath("//div[@aria-label=\"Sun May 18 2025\"]")).click();

	

	driver.findElement(By.xpath("//div[@data-cy=\"flightTraveller\"]")).click();

	

	wait.until(ExpectedCondition.elementToBeClickable(By.xpath("//li[@data-cy='adults-3']")));

	JavascriptExecutor js=(JavascriptExecutor)driver;

	js.executeScript("window.scrollBy(0,700)");

	driver.findElement(By.xpath("//li[@data-cy='adults-3']")).click();
	
	
	
	
	
	
}
public static void main(String[] args) {
	OneWayFlightSerch();
}

	driver.findElement(By.xpath("//li[@data-cy=\"children-2\"]")).click();

	driver.findElement(By.xpath("//li[@data-cy=\"infants-1\"]")).click();

	driver.findElement(By.xpath("//li[@data-cy=\"travelClass-0\"]")).click();

	

	driver.findElement(By.xpath("//button[text()='APPLY']")).click();

	//driver.findElement(By.xpath("//div[text()='Armed Forces']")).click();//how to remove text 

	//js.executeScript("window.scrollBy(0,500)");

	driver.findElement(By.xpath("//div[text()='Doctor and Nurses']")).click();

	

   

    // driver.get("https://www.makemytrip.com/flight/search?itinerary=DEL-BLR-17/05/2025&tripType=O&paxType=A-1_C-0_I-0&intl=false&cabinClass=E&lang=eng")

     String parentWindow=driver.getWindowHandle();

     driver.findElement(By.xpath("//a[text()='Search']")).click();

   

     Set<String> Allwindow=driver.getWindowHandles();

     Allwindow.remove(parentWindow);

     Iterator<String> itr=Allwindow.iterator();

     while (itr.hasNext()) {

		String  handle = itr.next();

		driver.switchTo().window(handle);

		

	}

}
--