package task;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Shadowfie {
	
	 public static void main(String[] args) {
		
	
	
	 WebDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://testautomationpractice.blogspot.com/");

     Actions act = new Actions(driver);
     
     act.scrollByAmount(0, 700).perform();
     
     SearchContext  emailhost  = driver.findElement(By.id("shadow_host")).getShadowRoot();
     
     emailhost. findElement(By.cssSelector("input[type='text']")).sendKeys("hi");
     emailhost.findElement(By.cssSelector("input[type='file']")).sendKeys("C:\\Users\\Anbuit002\\eclipse-workspace\\Basic_selenium\\src\\test\\java\\practiceWebDriver\\shadowautomation.java");


}

}