package product1;

import static org.testng.Assert.assertTrue;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import genericlibraries.ExcelUtils;
import genericlibraries.FileUtils;
import genericlibraries.WebDriverUtils;

public class ProductnameTest {
	
	

//	public static voe
	
	@Test
	public void ProductnameTest() throws IOException {
		WebDriver driver= null;
//		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\commondata");

		//step 2: object for properties

		Properties pojec = new Properties();
//
//		//step1  load the keys 
//		pojec.load(fis);
		
		FileUtils flib = new FileUtils();
		
		flib.readDataFromPropretyFile("browser");

		// fetach the value using get propertiy method

		String BROWSER = pojec.getProperty("browser");
		String URL     = pojec.getProperty("url");
		String USERNAME = pojec.getProperty("username");
		String PASSWORD = pojec.getProperty("password");
		
		ExcelUtils elib = new ExcelUtils();
		elib.readDataFromExcel("product1", 0, 1);
		
		

		FileInputStream fi = new FileInputStream("src/test/resources/Productsheet.xlsx");

		Workbook wb = WorkbookFactory.create(fi);

		Sheet sh = wb.getSheet("product1");

	String Orgname = sh.getRow(0).getCell(1).getStringCellValue();
//	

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
		driver.manage().window().maximize();
		//enter url

		driver.get(URL);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		// enter valid username and password and click
		  FileUtils flib1 = new FileUtils();
		  WebDriverUtils wlib = new WebDriverUtils();
//		       ProductnameTest pod = new ProductnameTest();
//		       
//		       pod. productnameTest(Orgname);
//		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
//		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
//		driver.findElement(By.id("submitButton")).click();
		 // step2 : click on organizations link
		   driver.findElement(By.linkText("Products")).click(); 
		   // create organition lookin image
		   driver.findElement(By.xpath("//img[@title='Create Product...']")).click();
		 //step4 enter mandatory fields with valid data
		   driver.findElement(By.name("productname")).sendKeys(Orgname);
		   driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		    WebElement act = driver.findElement(By.xpath("//span[@class='lvtHeaderText']"));
		  String actual = act.getText();
		  wlib .waitUtilEleToBevisible(driver, 10, act);
		  assertTrue(actual.contains(Orgname));
		  System.out.println("product created with successfully");
			 //validate exp reult
				   
//				   if(actual.contains(Orgname))
//				   {
//					   System.out.println("product created with successfully");
//				   }
//				   else {
//					   System.out.println("product not created");
//				   }

	}

}
