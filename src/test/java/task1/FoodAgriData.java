package task1;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;

public class FoodAgriData
{

	public static void main(String[] args)
	{

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		// 1. Open URL
		driver.get("https://www.worldometers.info/geography/countries-of-the-world/");

		// 2. Click "More" dropdown (Dynamic XPath)
		WebElement moreDropdown = driver.findElement(By.xpath("//button[@id='menu-button-5']"));
		moreDropdown.click();

		driver.findElement(By.xpath("(//a[text()=' Food & Agriculture '])[1]")).click();

		//                    Actions act = new Actions(driver) 
		//                    		
		//                    	act.scro

		driver.findElement(By.xpath("//a[text()='India']")).click();

  
		//     
		  Actions act = new Actions(driver) ;
		act.scrollByAmount(0, 600).perform();

		List<WebElement> tooltiptext = driver.findElements(By.xpath("(//*[local-name()='g' and contains(@class,'highcharts-markers highcharts-series-0 highcharts-spline-serie')])[1]//*"));

		for(WebElement text :tooltiptext)
		{
			System.out.println(text.getText());
		}
	


	}
}


