package practisedatadriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericlibraries.ExcelUtils;
import genericlibraries.FileUtils;
import genericlibraries.JavaUtils;
import genericlibraries.WebDriverUtils;

public class Readdata {

	public static void main(String[] args) throws IOException  {
		 WebDriver driver =null;
//		//step 1: create object for physical   representation 
//		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\commondata");
//		
//		//step 2: object for properties
//		
//		Properties pojec = new Properties();
//		
//		//step1  load the keys 
//		pojec.load(fis);
		
		//create Random number
		
		// Create obje foe utility classes
		           FileUtils flib = new FileUtils();
		           ExcelUtils elib = new   ExcelUtils();
		           JavaUtils jlib = new JavaUtils();
		           WebDriverUtils wLib = new WebDriverUtils();
		// fetach the value using get propertiy method
		
//		String BROWSER = pojec.getProperty("browser");
//		String URL     = pojec.getProperty("url");
//		String USERNAME = pojec.getProperty("username");
//		String PASSWORD = pojec.getProperty("password");
		        		   
		        		   
	  String BROWSER=flib.readDataFromPropretyFile("browser");
	   String URL =  flib.readDataFromPropretyFile("url") ;
	   String USERNAME = flib.readDataFromPropretyFile("username");
	   String PASSWORD = flib.readDataFromPropretyFile("password");
	   
		
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		
		//Read data from Excel file 
		
		String OrgName = elib.readDataFromExcel("Sheet1", 0, 1)+jlib.getRandomNo();
		String indDB= elib.readDataFromExcel("Sheet1", 1, 1);
		
		//launch the browser 
//		 WebDriver driver = null;
		if(BROWSER.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(BROWSER.equalsIgnoreCase("firefox"))
	 
		{
			driver = new FirefoxDriver();
		}
		else if(BROWSER.equalsIgnoreCase("edge"))
			 
		{
		       driver = new EdgeDriver();
		}
		// maximize the window
//		driver.manage().window().maximize();
		wLib.maximizeWindow(driver);
    //enter url
			
			driver.get(URL);
//			/driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			
			wLib.waitForPageload(driver, 15);
			
			// enter valid username and password and click
			driver.findElement(By.name("user_name")).sendKeys(USERNAME);
			driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
			driver.findElement(By.id("submitButton")).click();
	}

}
