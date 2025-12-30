package Oraganization;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import genericlibraries.ExcelUtils;
import genericlibraries.FileUtils;
import genericlibraries.JavaUtils;
import genericlibraries.WebDriverUtils;

public class Readdataexcel {

	public static void main(String[] args) throws IOException {

		WebDriver driver= null;

		Random ran = new Random();
		int random= ran.nextInt(500);



//		//step 1: create object for physical   representation 
//		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\commondata");
//
//		//step 2: object for properties
//
//		Properties pojec = new Properties();
//
//		//step1  load the keys  
		
		
		
//		pojec.load(fis);
		FileUtils flib = new FileUtils();
		  WebDriverUtils wlib = new WebDriverUtils();
		 ExcelUtils elib = new   ExcelUtils();
          JavaUtils jlib = new JavaUtils();
		// fetach the value using get propertiy method

		  String BROWSER=flib.readDataFromPropretyFile("browser");
		   String URL =  flib.readDataFromPropretyFile("url") ;
		   String USERNAME = flib.readDataFromPropretyFile("username");
		   String PASSWORD = flib.readDataFromPropretyFile("password");

//		FileInputStream fi = new FileInputStream("./src/test/resources/Untitled spreadsheet.xlsx");
//
//		Workbook wb = WorkbookFactory.create(fi);
//
//		Sheet sh = wb.getSheet("Organisations");
//
//		String Orgname = sh.getRow(0).getCell(1).getStringCellValue()+random;
//		String inddo = sh.getRow(1).getCell(1).getStringCellValue();
		  
		   String Orgname= elib.readDataFromExcel("Organisations", 0, 1)+jlib.getRandomNo();
		   String  inddo=   elib.readDataFromExcel("Organisations", 1, 1);

		//launch the browser 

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
		wlib.maximizeWindow(driver);
		//enter url

		driver.get(URL);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		// enter valid username and password and click
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		 // step2 : click on organizations link
		   driver.findElement(By.linkText("Organizations")).click(); 
		   
		   // create organition lookin image
		   driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		 //step4 enter mandatory fields with valid data
		   driver.findElement(By.name("accountname")).sendKeys(Orgname);

		   // select industry BEFORE saving
		   WebElement industry = driver.findElement(By.name("industry"));
//		   Select sel = new Select(industry);
//		   sel.selectByVisibleText(inddo);
		   wlib.dropdownusingVisibleText(industry, "Healthcare");

		   // now click save button
		   driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	    
		   String actual = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();

		   
	 //validate exp reult
		   
		   if(actual.contains(Orgname))
		   {
			   System.out.println("organization created with successfully");
		   }
		   else {
			   System.out.println("organization not created");
		   }
	}

}
