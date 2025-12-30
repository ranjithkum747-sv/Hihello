package Contacts;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import PageObeject.ContactPage1;
import PageObeject.Homepage;
import PageObeject.Loginpage;
import genericlibraries.FileUtils;
import genericlibraries.JavaUtils;
import genericlibraries.WebDriverUtils;

public class CreateContactTest {

	public static void main(String[] args) throws IOException {
		 FileUtils flib = new FileUtils();
		  JavaUtils jlib = new JavaUtils();
//		 Random ran = new Random();
//		 int random = ran.nextInt(500);
		  
		  WebDriverUtils wlib = new WebDriverUtils();
		  
		 String exp= "ranjith" +jlib.getRandomNo();
				 
		   ChromeDriver driver = new ChromeDriver();
		   //maxizie the window
//		   driver.manage().window().maximize();
		   String BROWSER=flib.readDataFromPropretyFile("browser");
		   String URL =  flib.readDataFromPropretyFile("url") ;
		   String USERNAME = flib.readDataFromPropretyFile("username");
		   String PASSWORD = flib.readDataFromPropretyFile("password");
		   
		   wlib.maximizeWindow(driver);
		   driver.get(URL);
		   //enter the url
		   Loginpage li = new Loginpage(driver);
	       li.login(USERNAME , PASSWORD);
		   //wait for page load
//		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
		   
		   wlib.waitForPageload(driver, 10);
		   //stept:login to  application
//		   driver.findElement(By.name("user_name")).sendKeys("admin");
//		   driver.findElement(By.name("user_password")).sendKeys("admin");
//		   driver.findElement(By.id("submitButton")).click();
//		   
		   Homepage ho = new Homepage(driver);
	       ho.contactpagelink();
	       
		          ContactPage1 con = new ContactPage1(driver);
		          
		          con.addingimgClick();
		          
//		   driver.findElement(By.linkText("Contacts")).click();
		   
		   //click on create contact lookup imp
//		   driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
//		   
//		   driver.findElement(By.name("lastname")).sendKeys(exp);
		          
		          con.LastName(exp);
		          con.savebutn();
//		   driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		  String actual = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		  
		  if(actual.contains(exp)) {
			  
			  System.out.println("contact is created");
		  }
		  else {
			  System.out.println("contact is not created");
		  }
		    
		  //signout
		  driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")).click();
		  
//		  Actions act = new Actions(driver);
//         act.moveToElement(driver.findElement(By.xpath("//a[text()='Sign Out']"))).click().perform();
		  wlib.mouseHoverAndClickOnEle(driver, driver.findElement(By.xpath("//a[text()='Sign Out']")));
		  
         
         driver.quit();
	}

}
