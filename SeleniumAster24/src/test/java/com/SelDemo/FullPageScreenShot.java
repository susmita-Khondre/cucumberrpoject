package com.SelDemo;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;
import ru.yandex.qatools.ashot.shooting.ShootingStrategy;

public class FullPageScreenShot

//************* Way 1 Using Robot Class*************************8

	public static void ScreenshotCaptureUsingRobot() throws AWTException, IOException {
		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		Robot robot = new Robot();

		Rectangle rect = new Rectangle();
		rect.height = 1080;
		rect.width = 1920;

		BufferedImage image = robot.createScreenCapture(rect);

		ImageIO.write(image, "png", new File("screenshot.png"));
		 
		
		 

	}

	public static void ScreenshotUsingSelenium() throws IOException {// drawback-this can be used for Firfox browser
																		// only
		// ChromeDriver driver=new ChromeDriver(); 
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://helloskillio.com/");

		driver.manage().window().maximize();
		File src = driver.getFullPageScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("ScreenshotUsingSel.png"));

	}

	public static void ScreenShotUsingAshot() throws IOException, InterruptedException {// drawback=screenshot file get
																						// overide.Mutiple images get
																						// saved in same file only to
																						// overcome this we have to use
																						// date and time stamp along
																						// with each file
		RemoteWebDriver driver = new ChromeDriver();

		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
		AShot ashot = new AShot();
		Screenshot sc = ashot.shootingStrategy(ShootingStrategies.viewportPasting(500)).takeScreenshot(driver);
	
		Thread.sleep(4000);
		BufferedImage image = sc.getImage();
		ImageIO.write(image, "png", new File("ScreenShotUsingAshot.png"));

		
	}

	public static void ScreenShotUsingAshotWithTimestamp() throws IOException, InterruptedException {
		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
		AShot ashot = new AShot();
		//Screenshot sc = ashot.takeScreenshot(driver);
		
		
		Screenshot sc = ashot.shootingStrategy(ShootingStrategies.viewportPasting(500)).takeScreenshot(driver);
		String Date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMMyy"));
		String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));
		
		File folder=new File(Date);
		folder.mkdir();
		BufferedImage image = sc.getImage();
		ImageIO.write(image, "png", new File(Date+"/ScreenShotUsingAshot" +time+".png"));
 
	}

	public static void main(String[] args) throws AWTException, IOException, InterruptedException {
		// ScreenShotUsingAshot();
		ScreenShotUsingAshotWithTimestamp();
	}
	

	
	
	

	}

