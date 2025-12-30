package Oraganization;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import PageObeject.Homepage;
import PageObeject.Loginpage;
import genericlibraries.ExcelUtils;
import genericlibraries.FileUtils;
import genericlibraries.JavaUtils;
import genericlibraries.WebDriverUtils;

public class Createinduestryoption {

	
	@Test
	public void Createinduestryoption() throws IOException {
//	public static void main(String[] args) throws InterruptedException, IOException {
		
		String exp ="py";
		Random ran = new Random();
	    int random = ran.nextInt(500);
        //launch browser
	
	   ChromeDriver driver = new ChromeDriver();
	   //maxizie the window
	  // driver.manage().window().maximize();
	  
	   WebDriverUtils wLib = new WebDriverUtils();
	   
	   wLib.maximizeWindow(driver);
	   
	   //enter the url
	   FileUtils flib = new FileUtils();
		  WebDriverUtils wlib = new WebDriverUtils();
		 ExcelUtils elib = new   ExcelUtils();
       JavaUtils jlib = new JavaUtils();
		// fetach the value using get propertiy method

		  String BROWSER=flib.readDataFromPropretyFile("browser");
		   String URL =  flib.readDataFromPropretyFile("url") ;
		   String USERNAME = flib.readDataFromPropretyFile("username");
		   String PASSWORD = flib.readDataFromPropretyFile("password");
		   
		 
	   //wait for page load
//	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
	   
	   wLib.waitForPageload(driver, 15);
	   driver.get(URL);
	   //stept:login to  application
//	   driver.findElement(By.name("user_name")).sendKeys("admin");
//	   driver.findElement(By.name("user_password")).sendKeys("admin");
//	   driver.findElement(By.id("submitButton")).click();
	   Loginpage li = new Loginpage(driver);
       li.login(USERNAME , PASSWORD);
	   // step2 : click on organizations link
//	   driver.findElement(By.linkText("Organizations")).click(); 
       
//       Homepage ho = new Homepage(driver);
//       ho.organisation();
	   
	   // create organition lookin image
	   driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
	 //step4 enter mandatory fields with valid data
	   driver.findElement(By.name("accountname")).sendKeys("tekpyramid" + random);

	   // select industry BEFORE saving
	   WebElement industry = driver.findElement(By.name("industry"));
//	   Select sel = new Select(industry);
//	   sel.selectByVisibleText("Healthcare");
	   
	   wLib.dropdownusingVisibleText(industry, "Healthcare");
        
	   // now click save button
	   driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
    
	   String actual = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();

	   
 //validate exp reult
	   
	   if(actual.contains(exp))
	   {
		   System.out.println("organization created with successfully");
	   }
	   else {
		   System.out.println("organization not created");
	   }
	   driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")).click();
		  
		wLib.mouseHoverAndClickOnEle(driver, driver.findElement(By.xpath("//a[text()='Sign Out']")));
//      act.moveToElement(driver.findElement(By.xpath("//a[text()='Sign Out']"))).click().perform();
      
      driver.quit();
	}

}
