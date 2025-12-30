package document;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import genericlibraries.ExcelUtils;
import genericlibraries.FileUtils;
import genericlibraries.JavaUtils;
import genericlibraries.WebDriverUtils;

public class UploadDocumentTest {
	public static void main(String[] args) throws IOException {
		
	  WebDriverUtils wlib = new WebDriverUtils();
	WebDriver driver = new ChromeDriver();
//	driver.manage().window().maximize();
wlib.maximizeWindow(driver);
FileUtils flib = new FileUtils();

ExcelUtils elib = new   ExcelUtils();
JavaUtils jlib = new JavaUtils();
// fetach the value using get propertiy method

String BROWSER=flib.readDataFromPropretyFile("browser");
 String URL =  flib.readDataFromPropretyFile("url") ;
 String USERNAME = flib.readDataFromPropretyFile("username");
 String PASSWORD = flib.readDataFromPropretyFile("password");

	// Login
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("admin");
	driver.findElement(By.id("submitButton")).click();

	// Open Documents
	driver.findElement(By.linkText("Documents")).click();

	// Click + Create Document
	driver.findElement(By.xpath("//img[@title='Create Document...']")).click();

	// Title
	driver.findElement(By.name("notes_title")).sendKeys("MyDoc");
	
//	Actions act = new Actions(driver);
//	
//	act.scrollByAmount(0, 400);
	
	wlib.scrollWebpage( driver, 0,400 );

	// File Upload
	driver.findElement(By.name("filename"))
	      .sendKeys("C:\\Users\\Anbuit002\\eclipse-workspace\\Basic_selenium\\src\\test\\java\\practisedatadriven\\Writethexceldata.java");

	// Save
	driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

	// Verification
	String text = driver.findElement(By.className("dvHeaderText")).getText();

	if (text.contains("MyDoc"))
	    System.out.println("Document Created Successfully!");
	else
	    System.out.println("Document Not Created!");
}
}
