package webtable;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamicwebtable {

	public static void main(String[] args) {

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dynamic-table");
		List<WebElement> Name = driver
				.findElements(By.xpath("//div[@class=\"table-responsive\"]//table//tbody//tr/td[1]"));
		List<WebElement> Headings = driver
				.findElements(By.xpath("//div[@class=\"table-responsive\"]//table//thead//tr//th"));

		for (int i = 0; i < Name.size(); i++) {
			if (Name.get(i).getText().equalsIgnoreCase("Internet Explorer")) {

				for (int j = 0; j < Headings.size(); j++) {
					if (Headings.get(j).getText().equalsIgnoreCase("Memory")) {

						String Memory = driver
								.findElement(By.xpath("//div[@class=\"table-responsive\"]//table//tbody//tr[" + (i + 1)
										+ "]//td[" + (j + 1) + "]"))
								.getText();
						System.out.println(Name.get(i).getText() + "CPU is" + Memory);
					}
				}
			}
		}
	}
}
