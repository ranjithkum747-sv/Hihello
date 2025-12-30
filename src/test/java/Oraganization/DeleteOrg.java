package Oraganization;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericlibraries.ExcelUtils;
import genericlibraries.FileUtils;
import genericlibraries.JavaUtils;
import genericlibraries.WebDriverUtils;

public class DeleteOrg {
	
	public static void main(String[] args) throws IOException {
		
	
	WebDriver driver = new ChromeDriver();
	
	FileUtils flib = new FileUtils();
	  WebDriverUtils wlib = new WebDriverUtils();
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

	// Go to Organizations
	driver.findElement(By.linkText("Organizations")).click();

	// The value you want to delete
	String targetOrg = "ACC4";

	// XPath to find row checkbox using Organization No
	String checkboxXpath = "//a[text()='" + targetOrg + "']/../preceding-sibling::td/input[@type='checkbox']";

	// Click checkbox
	WebElement checkbox = driver.findElement(By.id("7"));
	checkbox.click();

	// Click Delete button
	driver.findElement(By.xpath("//input[@value='Delete']")).click();

	// Handle popup alert
	driver.switchTo().alert().accept();

	System.out.println(targetOrg + " deleted successfully!");
	}
}
