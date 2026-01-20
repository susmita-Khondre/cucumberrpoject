package com.MakeMyTrip;

import java.awt.AWTException;
import java.awt.Robot;
import java.time.Duration;

import java.util.Iterator;

import java.util.Set;

import org.openqa.selenium.By;

import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.remote.RemoteWebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.FluentWait;

import org.openqa.selenium.support.ui.WebDriverWait;

public class OneWayTripSerach {

	public static void OneWayFlightSerch() throws InterruptedException, AWTException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.makemytrip.com/");

		driver.manage().window().maximize();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5), Duration.ofMillis(500));

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='commonModal__close']")));

		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();

		wait.until(ExpectedConditions

				.elementToBeClickable(By.xpath("//div[@class=\"flt_fsw_inputBox searchCity inactiveWidget \"]")));

		driver.findElement(By.xpath("//div[@class=\"flt_fsw_inputBox searchCity inactiveWidget \"]")).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='From']")));

		driver.findElement(By.xpath("//*[@aria-autocomplete=\"list\"]")).sendKeys("Pune");

		wait.until(ExpectedConditions

				.elementToBeClickable(By.xpath("//div[@class=\"makeFlex appendTop12  forHideundefined\"]")));

		driver.findElement(By.xpath("//div[@class=\"makeFlex appendTop12  forHideundefined\"]")).click();

		wait.until(ExpectedConditions

				.elementToBeClickable(By.xpath("//div[@class=\"flt_fsw_inputBox searchToCity inactiveWidget \"]")));

		driver.findElement(By.xpath("//div[@class=\"flt_fsw_inputBox searchToCity inactiveWidget \"]")).click();

		driver.findElement(By.xpath("//input[@placeholder=\"To\"]")).sendKeys("Goa");

		Thread.sleep(2000);

		driver.findElement(By.xpath("//P[text()='Goa - Dabolim Airport, India']")).click();

		// wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label=\"Sun

		// Jun 15 2025\"]")));

		// driver.findElement(By.xpath("//div[@aria-label='Sun Jun 15 2025']"));

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label=\"Sun May 18 2025\"]")));

		driver.findElement(By.xpath("//div[@aria-label=\"Sun May 18 2025\"]")).click();

		driver.findElement(By.xpath("//div[@data-cy=\"flightTraveller\"]")).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@data-cy='adults-3']")));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,700)");

		driver.findElement(By.xpath("//li[@data-cy='adults-3']")).click();

		driver.findElement(By.xpath("//li[@data-cy=\"children-0\"]")).click();

		driver.findElement(By.xpath("//li[@data-cy=\"infants-0\"]")).click();

		driver.findElement(By.xpath("//li[@data-cy=\"travelClass-0\"]")).click();

		driver.findElement(By.xpath("//button[text()='APPLY']")).click();

		// driver.findElement(By.xpath("//div[text()='Armed Forces']")).click();//how to

		// remove text

		// js.executeScript("window.scrollBy(0,500)");

		driver.findElement(By.xpath("//div[text()='Senior Citizen']")).click();
		Robot Robo=new Robot();
		Robo.mouseMove(700, 719);
       //wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class=\"makeFlex gap8 hrtlCenter  \"]//div[3]//span[@class=\"tooltip\"]")));
	

		driver.findElement(By.xpath("//a[@class=\"primaryBtn font24 latoBold widgetSearchBtn \"]")).click();
		/*String parentWindow = driver.getWindowHandle();
		Set<String> Allwindow = driver.getWindowHandles();

		Allwindow.remove(parentWindow);

		Iterator<String> itr = Allwindow.iterator();

		while (itr.hasNext()) {

			String handle = itr.next();

			driver.switchTo().window(handle);

		}

	*/}

	public static void main(String[] args) throws InterruptedException, AWTException {

		OneWayFlightSerch();

	}

}
