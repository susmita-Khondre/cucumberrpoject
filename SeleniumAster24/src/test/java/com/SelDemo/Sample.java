package com.SelDemo;
//
//import java.awt.image.BufferedImage;
//import java.io.File;
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//
//import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

public class Sample {
//	public static void S1() throws IOException, InterruptedException {
//
//		RemoteWebDriver driver = new ChromeDriver();
//		driver.get("https://www.makemytrip.com/");
//		Thread.sleep(4000);
//		driver.findElement(By.xpath("//span[@data-cy=\"closeModal\"]")).click();
//		AShot ashot = new AShot();
//		Screenshot sc = ashot.shootingStrategy(ShootingStrategies.viewportPasting(400)).takeScreenshot(driver);
//
//		String Date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMMyy"));
//		String Time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));
//		File folder = new File(Date);
//		folder.mkdir();
//
//		BufferedImage image = sc.getImage();
//		ImageIO.write(image, "png", new File(Date + "/Screenshot" + Time + ".png"));
//	}

	
	
public static void login() throws InterruptedException {
	 RemoteWebDriver driver=new ChromeDriver();
	 
	 driver.get("https://www.makemytrip.com/hotels/hotel-listing/?_uCurrency=INR&checkin=06232025&checkout=06242025&city=CTGOI&country=IN&locusId=CTGOI&locusType=city&regionNearByExp=3&roomStayQualifier=2e0e&rsc=1e2e0e&searchText=Goa");
	// Thread.sleep(6000);
	// driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
	 
	 

}
		
 public static void main(String[] args) throws InterruptedException {
	 login();
}   
 

//	public static void main(String[] args) throws IOException, InterruptedException {
//		S1();
//	}
}
