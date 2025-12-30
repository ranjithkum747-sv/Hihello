package task1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void m1() {
		
		String exp="vtiger CRM 5 - Commercial Open Source CRM";
		
		WebDriver driver  = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("http://localhost:8888");
		
		String title = driver.getTitle();
		
//		System.out.println(title);
		
		Assert.assertEquals(title, exp);
	}
	
	@Test
	public void testName() throws Exception {
		
	}
	public void m2() {
		
		int a= 10;
		System.out.println("----step1-----");
		System.out.println("----step2-----");
		Assert.assertNotNull(a);
		System.out.println("----step3-----");
		System.out.println("----step4-----");
	}

}
