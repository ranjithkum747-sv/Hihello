package PageObeject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericlibraries.WebDriverUtils;

public class OraganisationPage1 extends WebDriverUtils {
	//declaration
	@FindBy(xpath = "//img[@title='Create Organization...']")
	
	private WebElement  addingbtn;
	
	@FindBy(name = "accountname")
	private WebElement accname;
	
	@FindBy(name ="industry")
	private   WebElement industryname;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement savebtn;
	
	
	
	
//initialization
	
	public OraganisationPage1(WebDriver driver)
	
	{
		PageFactory.initElements( driver ,this);
	}


//utiliazation

	public WebElement getAddingbtn() {
		return addingbtn;
	}




	public WebElement getAccname() {
		return accname;
	}




	public WebElement getIndustryname() {
		return industryname;
	}




	public WebElement getSavebtn() {
		return savebtn;
	}
	

	//business logic 
	
		public void createNeworgnaisation(String Text){
			addingbtn.click();
			accname.sendKeys(Text);
			
		}
		
		public void createNeworgnaisations(String Text) {
			dropdownusingVisibleText(industryname,Text );
			
			savebtn.click();
			
		}
	
	
	
	

}
