package PageObeject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Organizatiopage {
  //declaration
	@FindBy(xpath ="//img[@title='Create Organization...']" )
	
	private WebElement addbtnn;
	
	@FindBy(name = "accountname")
	private WebElement organisationname;
	
	@FindBy(xpath = "//input[@class='crmbutton small save']")
	
	private WebElement savebn;
	
	//initialization
	public Organizatiopage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	//utilization
	public WebElement getAddbtnn() {
		return addbtnn;
	}

	public WebElement getOrganisationname() {
		return organisationname;
	}

	public WebElement getSavebn() {
		return savebn;
	}


	//business logic
	  
	public void  addiminclick() {
		addbtnn.click();
	}
	
	public void  organisationnameclick(String Text) {
		organisationname.sendKeys(Text);;
	}
	
	public void saveclick(){
		
		savebn.click();
	}
	
}
