package Oraganization;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageObeject.Homepage;
import PageObeject.Loginpage;
import PageObeject.Organizatiopage;
import genericlibraries.BaseClass;
import genericlibraries.ExcelUtils;
import genericlibraries.FileUtils;
import genericlibraries.JavaUtils;
import genericlibraries.WebDriverUtils;

@Listeners(genericlibraries.ListnerImplementingClass.class)


public class CreateOrganizationmandoryfiled extends BaseClass{

	@Test
	
	public void CreateOrganizationmandoryfiled() throws IOException {
	
//	public static void main(String[] args) throws IOException {
		
		
		// create random number
//		           Random ran = new Random();
//		           
//		           int random = ran.nextInt(500);
               //launch browser
//		
//		   ChromeDriver driver = new ChromeDriver();
//		   
//		   WebDriverUtils wLib = new WebDriverUtils();
		   //maxizie the window
//		   driver.manage().window().maximize();
		   
//		   wLib.maximizeWindow(driver);
		   //enter the url
		   
	
//		   
//		   FileUtils flib = new FileUtils();
//			  WebDriverUtils wlib = new WebDriverUtils();
//			 ExcelUtils elib = new   ExcelUtils();
//	          JavaUtils jlib = new JavaUtils();
//			// fetach the value using get propertiy method

//			  String BROWSER=flib.readDataFromPropretyFile("browser");
//			   String URL =  flib.readDataFromPropretyFile("url") ;
//			   String USERNAME = flib.readDataFromPropretyFile("username");
//			   String PASSWORD = flib.readDataFromPropretyFile("password");
		   //wait for page load
//		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
//		    driver.get(URL);
//		   wLib.waitForPageload(driver, 5);
//		   Loginpage li = new Loginpage(driver);
//	       li.login(USERNAME , PASSWORD);
		   //stept:login to  application
//		   driver.findElement(By.name("user_name")).sendKeys("admin");
//		   driver.findElement(By.name("user_password")).sendKeys("admin");
//		   driver.findElement(By.id("submitButton")).click();
//		   
		String ind = "banking1"+jlib.getRandomNo();
	       Homepage ho = new Homepage(driver);
	       ho.organisation();
		   // step2 : click on organizations link
//		   driver.findElement(By.linkText("Organizations")).click();
	             Organizatiopage org = new  Organizatiopage(driver);
	             org.addiminclick() ;
	             
	             org.organisationnameclick(ind);
	             org.saveclick();
		   
//		   // create organition lookin image
//		   driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
//		   //step4 enter mandatory fields with valid data
//		   driver.findElement(By.name("accountname")).sendKeys("tekpyramid"+jlib.getRandomNo());
//		   
//		   // step5 click on save button
//		   
//		   driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
//		   
	}
}
