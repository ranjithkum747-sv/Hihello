package genericlibraries;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import PageObeject.Homepage;
import PageObeject.Loginpage;


public class BaseClass {




	public  FileUtils flib = new FileUtils();
	public WebDriverUtils wlib = new WebDriverUtils();
	public ExcelUtils elib = new   ExcelUtils();
	public JavaUtils jlib = new JavaUtils();

	public   Databaseutils  dlib  = new Databaseutils();
	public WebDriver driver;
	
	public static WebDriver sdriver;

	@BeforeSuite(alwaysRun = true)

	public void  connectToDB() {

		System.out.println("--connect to DB---");
	}

	@BeforeClass(alwaysRun=true)

	public void launchTheBrowser() throws IOException
	{

		String BROWSER = flib.readDataFromPropretyFile("browser");
		String  URL = flib.readDataFromPropretyFile("url");

		if(BROWSER.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else
			if(BROWSER.equalsIgnoreCase("firefox")) {
				driver=new FirefoxDriver();
			}
			else
				if(BROWSER.equalsIgnoreCase("edge")) {
					driver=new EdgeDriver();
				}
		sdriver=driver;

		wlib.maximizeWindow(driver);
		driver.get(URL);
		wlib.waitForPageload(driver, 15);
		System.out.println("browser launched");

	}

	@BeforeMethod(alwaysRun=true)
	public void loginToAppln() throws IOException {

		String  USERNAME = flib.readDataFromPropretyFile("username");
		String  PASSWORD = flib.readDataFromPropretyFile("password");
		Loginpage ip = new Loginpage(driver);
		ip.login(USERNAME, PASSWORD);
		System.out.println("Logged into apply");
	}

	@AfterMethod(alwaysRun=true)
	public void logOutFromAppln()
	{

		 Homepage hp = new Homepage(driver);
		hp.admintaration(driver);
		System.out.println("Logged Out From Apply");
	}

	@AfterClass(alwaysRun=true)
	public void closingBrowser()
	{
		driver.quit();
		System.out.println("Browser closed");
	}

	@AfterSuite(alwaysRun=true)

	public void  disConnectFromDB()
	{
		System.out.println("DisConnect from DB ");
	}
}





