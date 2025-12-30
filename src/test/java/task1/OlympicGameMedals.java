package task1;

import java.sql.Driver;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class OlympicGameMedals {

	public static void main(String[] args) {
		

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.bbc.com/sport/olympics/paris-2024/BK3MTEAM3/results");
        
           String discription ="Archery";
           String name = "Men's Individual";
        
           WebElement drop = driver.findElement(By.xpath("//select[@id='discipline-selector']"));
             Select s2 = new Select(drop);
              
//           List<WebElement> option = s2.getOptions();
//           
//           for(int i =0; i<option.size(); i++) {
//        	    String value = option.get(i).getText();
//        	    
//        	    System.out.println(value);
//           }
            		 
       
       
             Select s = new Select(driver.findElement(By.id("discipline-selector")));
             s.selectByVisibleText(discription);
             
             Select s1 = new Select(driver.findElement(By.id("event-selector")));
             s1.selectByVisibleText(name);
             
      List <WebElement> even = driver.findElements(By.xpath("//table/tbody//div[@class='ssrcss-ljn8wi-PrimaryName e1dg50ic1']|//table/tbody//div[@class='ssrcss-1n8wi18-SecondaryName e1dg50ic0']"));
      
      for(WebElement san :even) {
    	  
    	  System.out.println(san.getText());
      }

	}

}
