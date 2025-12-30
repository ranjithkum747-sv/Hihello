package document;


import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericlibraries.ExcelUtils;
import genericlibraries.FileUtils;
import genericlibraries.JavaUtils;
import genericlibraries.WebDriverUtils;

public class AddFolderInDocumentTest {
    public static void main(String[] args) throws InterruptedException, IOException {

    	
    	  WebDriverUtils wlib = new WebDriverUtils();
        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
             wlib.maximizeWindow(driver);
        // Login page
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

        // Click Documents Tab
        driver.findElement(By.linkText("Documents")).click();

        // Click Add Folder icon
        driver.findElement(By.name("add")).click();

        // Enter Folder Name
        driver.findElement(By.name("folderName")).sendKeys("MyNewFolder");

        // Enter Description
        driver.findElement(By.name("folderDesc")).sendKeys("This is my automation folder");

        // Click Save
        driver.findElement(By.name("save")).click();
        
        driver.switchTo().alert().dismiss();

        System.out.println("Folder Added Successfully");

//        driver.quit();
    }
}