package Arr;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
public class Test1 {


	
		
		


//		//public static void main(String[] args) throws InterruptedException {
//			ChromeDriver driver = new ChromeDriver();
//			driver.get("https://www.goibibo.com/");
//			driver.findElement(By.xpath("//input[@name=\"phone\"]")).sendKeys("9356808601");
//			Thread.sleep(8000);
	//
//			driver.findElement(By.xpath("//input[@placeholder=\"Full Name\"]")).sendKeys("Susmita");
	//
//			driver.findElement(By.xpath("//input[@placeholder=\"Email ID\"]")).sendKeys("Susmita.Chougle@gmail.com");
//			driver.findElement(By.xpath("//div[@class=\"sc-hzhJZQ hfHcDu\"]")).click();
	//
//			driver.findElement(By.xpath("//input[@placeholder=\"Enter City name\"]")).sendKeys("Pune, Maharashtra, India");
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//span[text ()=\"Pune, Maharashtra, India\"]")).click();
//			Thread.sleep(2000);
	//
//			driver.findElement(By.xpath("//input[@value=\"MALE\"]")).click();
//			Thread.sleep(2000);
//			driver.findElement(By.xpath("//button[text()=\"Lets Go\"]")).click();
//			
//			
//			driver.findElement(By.xpath("//div[@class=\"sc-guJBdh pPZyD\"]")).click();
//			
	//
	//	
//		}
		
		public static void SerchHotels()
		{
			
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span.commonModal__close")));
			driver.findElement(By.cssSelector("span.commonModal__close")).click();
			wait.until(ExpectedConditions.elementToBeClickable(
					By.cssSelector("li[data-cy^=\"menu_Hotels\"]")));
			driver.findElement(By.cssSelector("li[data-cy^=\"menu_Hotels\"]")).click();
			wait.until(ExpectedConditions.elementToBeClickable(
					By.cssSelector("button#hsw_search_button")));
			
			driver.findElement(By.cssSelector("button#hsw_search_button")).click();
			
		}
		static RemoteWebDriver driver;
		static FluentWait<WebDriver> wait;

		public static void openBrowser() {
			driver = new ChromeDriver();
			driver.get("https://www.makemytrip.com/");
			driver.manage().window().maximize();
			wait = new FluentWait<WebDriver>(driver);
			wait.withTimeout(Duration.ofSeconds(30));
			wait.pollingEvery(Duration.ofMillis(250));

		}
		public static void main(String[] args) throws InterruptedException {

			openBrowser();
			SerchHotels();

		}
	}

}
