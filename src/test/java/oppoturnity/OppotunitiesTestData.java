package oppoturnity;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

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
import genericlibraries.WebDriverUtils;

public class OppotunitiesTestData {


	public static void main(String[] args) throws IOException {
		WebDriver driver= null;
		FileUtils flib = new FileUtils();
		 ExcelUtils elib = new   ExcelUtils();
		  WebDriverUtils wlib = new WebDriverUtils();
//		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\commondata");
//
//		//step 2: object for properties
//
//		Properties pojec = new Properties();
//
//		//step1  load the keys 
//		pojec.load(fis);

		// fetach the value using get propertiy method

//		String BROWSER = pojec.getProperty("browser");
//		String URL     = pojec.getProperty("url");
//		String USERNAME = pojec.getProperty("username");
//		String PASSWORD = pojec.getProperty("password");  
		   String BROWSER = flib.readDataFromPropretyFile("browser");
		   String URL =  flib.readDataFromPropretyFile("url") ;
		   String USERNAME = flib.readDataFromPropretyFile("username");
		   String PASSWORD = flib.readDataFromPropretyFile("password");
		
		

//		FileInputStream fi = new FileInputStream("./src/test/resources/Opportunities1.xlsx");
//
//		Workbook wb = WorkbookFactory.create(fi);
//
//		Sheet sh = wb.getSheet("Don");
//
//		String Orgname = sh.getRow(0).getCell(1).getStringCellValue();
//		String Exp = sh.getRow(1).getCell(1).getStringCellValue();
       
		   String Orgname = elib.readDataFromExcel("Don", 0, 1);
		   String Exp =   elib.readDataFromExcel("Don", 1, 1);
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
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		wlib.waitForPageload(driver, 15);
		// enter valid username and password and click
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		// step2 : click on organizations link
		driver.findElement(By.linkText("Opportunities")).click(); 
		driver.findElement(By.xpath("//img[@title='Create Opportunity...']")).click();
		driver.findElement(By.name("potentialname")).sendKeys(Orgname);
//		Select  sc = new Select(driver.findElement(By.id("related_to_type")));
//		sc.selectByVisibleText("Organizations");
         wlib.dropdownusingVisibleText(driver.findElement(By.id("related_to_type")), "Organizations");
         
		driver.findElement(By.xpath("(//img[@title='Select'])[1]")).click();
		
		
//		String parentID = driver.getWindowHandle();
//
//		Set<String> windows= driver.getWindowHandles(); 
//
//		for(String win : windows)
//		{
//			driver.switchTo().window(win);
//
//			if(!(win.equals(parentID))) {
//
//				break;
//			}
//		}
		
		wlib.switchToWindow(driver, "Accounts&action");
            // search
		driver.findElement(By.name("search_text")).sendKeys(Exp);

		driver.findElement(By.name("search")).click();


		driver.findElement(By.xpath("//a[text()='"+Exp+"']")).click();
		
//		driver.switchTo().window(parentID);
		wlib.switchToWindow(driver, "Potentials&action");
		
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		
		String actual = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();


		//validate exp reult

		if(actual.contains(Orgname))
		{
			System.out.println("Opportunities created with successfully");
		}
		else {
			System.out.println(" Opportunities not created");
		}

	}

}
