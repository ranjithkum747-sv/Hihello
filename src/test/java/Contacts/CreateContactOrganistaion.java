package Contacts;

import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import genericlibraries.ExcelUtils;
import genericlibraries.FileUtils;
import genericlibraries.JavaUtils;
import genericlibraries.WebDriverUtils;

public class CreateContactOrganistaion {

	public static void main(String[] args) throws InterruptedException, IOException {
//		 Random ran = new Random();
//		 int random = ran.nextInt(500);
		     JavaUtils jlib = new JavaUtils();
		     
		      
			 WebDriverUtils wlib = new WebDriverUtils();
		     
		 String expOrg= "ExOrg" + jlib.getRandomNo();
		 String expCon= "lasname"+ jlib.getRandomNo() ;
		 
		 WebDriver driver = new ChromeDriver();
//		 driver.manage().window().maximize();
		 wlib.maximizeWindow(driver);
		 FileUtils flib = new FileUtils();
	   		
   		 ExcelUtils elib = new   ExcelUtils();
            
		 
		 String BROWSER=flib.readDataFromPropretyFile("browser");
 		   String URL =  flib.readDataFromPropretyFile("url") ;
 		   String USERNAME = flib.readDataFromPropretyFile("username");
 		   String PASSWORD = flib.readDataFromPropretyFile("password");
		   //wait for page load
//		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		 wlib.waitForPageload(driver, 15);
		   //stept:login to  application
		   driver.findElement(By.name("user_name")).sendKeys("admin");
		   driver.findElement(By.name("user_password")).sendKeys("admin");
		   driver.findElement(By.id("submitButton")).click();
		   
		   //registor organisation
		   
		   driver.findElement(By.linkText("Organizations")).click();
		   driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		   driver.findElement(By.name("accountname")).sendKeys(expOrg);
		//   Thread.sleep(3000);
		   driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		   
		   driver.navigate().refresh();
           driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		   
		   //click on create contact lookup imp
		   driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		   
		   driver.findElement(By.name("lastname")).sendKeys(expCon);
		   
		
		   
		   driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		   //get parent window id
		   Thread.sleep(8000);
//		   wlib.switchToWindow(driver, "Accounts&action");
		   String parent = driver.getWindowHandle();
		   //handle child window popup
		   Set<String> windows= driver.getWindowHandles();
		   
		   Iterator<String> it = windows.iterator();
		   
		   while(it.hasNext())
		   {
			   
			   String wid =it.next();
			   
			   String currentTitle = driver.switchTo().window(wid).getTitle();
			   
			   if(currentTitle.contains("Accounts&action"))
			   {
				   break;
			   }
		   }
		   
			   //search existing Org
		   // Thread.sleep(3000);
			   wlib.waitUtilEleToBevisible(driver, 20,driver.findElement(By.id("search_txt")));
			   driver.findElement(By.id("search_txt")).sendKeys(expOrg);
			   //search the organisation name
			   driver.findElement(By.name("search")).click();
			   //select the organisation
			   driver.findElement(By.xpath("//a[text()='"+expOrg+"']")).click();
			   
			   //click the save button
//			   wlib.waitUtilEleToBevisible(driver, 20,driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")) );
			   driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			   
//			   wlib.switchToWindow(driver, "Contacts&action");
			   //validate the contact name
		
			   String actual = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			   
			   if(actual.contains(expCon))
			   {
				   System.out.println("contacted created");
			   }
			   else
			   {
				   System.out.println("contacted not created")  ;
			   }
		   
			   driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")).click();
				  
//				  Actions act = new Actions(driver);
//		         act.moveToElement(driver.findElement(By.xpath("//a[text()='Sign Out']"))).click().perform();
		         
			   wlib.mouseHoverAndClickOnEle(driver, driver.findElement(By.xpath("//a[text()='Sign Out']")));
//		         driver.quit();
	}

}
