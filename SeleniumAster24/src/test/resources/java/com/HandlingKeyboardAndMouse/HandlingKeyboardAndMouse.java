package com.HandlingKeyboardAndMouse;

import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class HandlingKeyboardAndMouse {
	public static void KeyBoardHandle() throws AWTException {
		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		driver.findElement(By.xpath("//a[@class=\"myntraweb-sprite desktop-logo sprites-headerLogo \"]")).click();
		Robot robot = new Robot();

		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);
		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);


	}

	public static void MouseHandle() throws AWTException, InterruptedException {
		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();

		Actions act = new Actions(driver);
	act.
		// robot.mousePress(MouseEvent.MOUSE_CLICKED);
		// robot.mouseRelease(MouseEvent.MOUSE_CLICKED);
	
       
        act.moveToElement((WebElement) By.xpath("//div[@class=\"desktop-navLink\"]//a[@href=\"/shop/men\"]"));
        act.perform();
 
		driver.findElement(By.xpath("//a[@href=\"/women-kurtas-kurtis-suits\"]")).click();

	}

	public static void ScreenshotCaptureUsingRobot() throws AWTException, IOException {
		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		Robot robot = new Robot();

		Rectangle rect = new Rectangle();
		rect.height = 1080;
		rect.width = 1920;

		BufferedImage image = robot.createScreenCapture(rect);
		// File outputfile=new File("/folder/output.png");
		ImageIO.write(image, "png", new File("screenshot.png"));

	}

	public static void actionClass() {
		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[@class=\"myntraweb-sprite desktop-logo sprites-headerLogo \"]")).click();
		Actions act = new Actions(driver);

		act.keyDown(Keys.TAB);
		act.keyUp(Keys.TAB);
		act.keyDown(Keys.TAB);
		act.keyUp(Keys.TAB);
		act.perform();
	}

	public static void main(String[] args) throws AWTException, InterruptedException, IOException {
		// KeyBoardHandle();
		MouseHandle();
		// ScreenshotCaptureUsingRobot();

	}

}