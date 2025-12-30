package calender;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import PageObeject.CalenderPage;
import PageObeject.Homepage;
import PageObeject.Loginpage;
import genericlibraries.FileUtils;
import genericlibraries.WebDriverUtils;

public class CalenderAddingdata {

	public static void main(String[] args) throws IOException {
	        String exp ="sprint planning Meeting";
		WebDriver driver = new ChromeDriver();
		
		     WebDriverUtils wlib = new WebDriverUtils();
		     FileUtils flib = new FileUtils();
//		       driver.manage().window().maximize();
		      wlib.maximizeWindow(driver);
		       
		       
		 
		 driver.get("http://localhost:8888");
		   //wait for page load
//		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		 
		 wlib.waitForPageload(driver, 10);
		   //stept:login to  application
//		   driver.findElement(By.name("user_name")).sendKeys("admin");
//		   driver.findElement(By.name("user_password")).sendKeys("admin");
//		   driver.findElement(By.id("submitButton")).click();
//		    String BROWSER=flib.readDataFromPropretyFile("browser");
		   String BROWSER=flib.readDataFromPropretyFile("browser");
		   String URL =  flib.readDataFromPropretyFile("url") ;
		   String USERNAME = flib.readDataFromPropretyFile("username");
		   String PASSWORD = flib.readDataFromPropretyFile("password");
		   
		   driver.get(URL);
		   
		   
		   
		 
		       Loginpage li = new Loginpage(driver);
		       li.login(USERNAME , PASSWORD);
		       
		             Homepage ho = new Homepage(driver);
		             ho.calenderOnlink();
		             
		                  CalenderPage ca = new CalenderPage(driver);
		                  
		                  ca.addingeven(driver, "06", "10", "PM", exp);
		             
//		   driver.findElement(By.linkText("Calendar")).click();
//		    driver.findElement(By.linkText("Day")).click();
//		    
//		    driver.findElement(By.xpath("//td[@class='calAddButton']")).click();
//		    
//		    Actions act = new Actions(driver);
//	         act.moveToElement(driver.findElement(By.xpath("//a[text()='Meeting']"))).click().perform();
//		    
//		    wlib.mouseHoverAndClickOnEle(driver, driver.findElement(By.xpath("//a[text()='Meeting']")));
//	         
//	                 String parentID = driver.getWindowHandle();
//	                 
//	                 Set<String> windows= driver.getWindowHandles(); 
//	                 
//	                 for(String win : windows)
//	                 {
//	                	 driver.switchTo().window(win);
//	                	 
//	                	 if(!(win.equals(parentID))) {
//	                		 
//	                		 break;
//	                	 }
//	                 }
//	                 
//	                 driver.findElement(By.name("subject")).sendKeys("sprint planning Meeting");
//	                 
//	                 Select sc = new Select(driver.findElement(By.id("starthr")));
//	                 sc.selectByValue("08");
//	                 
//	                 wlib.dropdownusingVisibleText(driver.findElement(By.id("starthr")), "09");
//	                 Select sc1 = new Select(driver.findElement(By.id("startmin")));
//	                 sc1.selectByValue("00");
//	                 wlib.dropdownusingVisibleText(driver.findElement(By.id("startmin")), "00");
//	                 Select sc2 = new Select(driver.findElement(By.id("startfmt")));
//	                 sc2.selectByValue("pm");
//	                 
//	                 wlib.dropdownusingVisibleText(driver.findElement(By.id("startfmt")), "Pm");
// 	                 act.scrollByAmount(0, 400).perform();
//	                 wlib.scrollWebpage(driver, 0, 400);
//	                 driver.findElement(By.name("eventsave")).click();
//	                 
	               ho.homeiconclick();
//	                 driver.switchTo().window(parentID);
//	                 
//	                 driver.findElement(By.xpath("//img[@src='themes/softed/images/Home.PNG']")).click();
		             
		            ho.admintaration(driver);
	                 
		            driver.quit();
	}

}
