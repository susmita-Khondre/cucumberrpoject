package webtable;

import java.util.List;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class dynamicTable3 {
	
	//header=//table[@id="countries"]//tbody//tr[1]//td
	//country=//table[@id="countries"]//tbody//tr/td[2]/strong
	
	public static void main(String[] args) {
		RemoteWebDriver driver=new ChromeDriver();
		
		driver.get("https://cosmocode.io/automation-practice-webtable/");
		
		List<WebElement> country= driver.findElements(By.xpath("//table[@id=\"countries\"]//tbody//tr/td[2]/strong"));
		List<WebElement> header=driver.findElements(By.xpath("//table[@id=\"countries\"]//tbody//tr[1]//td"));
	
		
		for (int i = 0; i < country.size(); i++) {
			if(country.get(i).getText().equalsIgnoreCase("Algeria")) {
				
		for (int j = 0; j < header.size(); j++) {
			if(header.get(j).getText().equalsIgnoreCase("Currency")) {
				
					System.out.println("i:"+i);	
					System.out.println("j:"+j);
					
				//String temp=driver.findElement(By.xpath("//table[@id=\"countries\"]//tbody//tr["+(i+1)+"]/td["+(j+1)+"]")).getText();
				  String temp=driver.findElement(By.xpath("//table[@id=\"countries\"]//tbody//tr["+(i+2)+"]/td["+(j+1)+"]")).getText();
				System.out.println(temp);
				//driver.close();
					System.out.println(country.get(i).getText()+"Currency is"+ temp);
					}
					
				}
			}
			
		}
	}

}

