package PageObeject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OpportunitiesPage {

	//declaration
	@FindBy(xpath = "//img[@title='Create Opportunity...']")
	
	private WebElement addingimg;
	
	
	@FindBy(name = "potentialname")
	private WebElement oragatext;
	
	@FindBy(xpath = "//select[@id='related_to_type']")
	
	private WebElement  orgime;
	
	@FindBy(xpath = "(//img[@alt='Select'])[1]")
	private WebElement addingimg1;
	
	@FindBy(name = "search_text")
	private WebElement serch;
	
	@FindBy(name="search")
	private WebElement serch1;
	
	@FindBy(xpath = "//input[@class='crmbutton small save']")
	private WebElement save;
	
	//initialization
	
	public void OpportunitiesPage (WebDriver driver) {
		
		PageFactory.initElements(driver,this);
	}
	//utilization
	public WebElement getAddingimg() {
		return addingimg;
	}

	public WebElement getOragatext() {
		return oragatext;
	}

	public WebElement getOrgime() {
		return orgime;
	}

	public WebElement getAddingimg1() {
		return addingimg1;
	}

	public WebElement getSerch() {
		return serch;
	}

	public WebElement getSerch1() {
		return serch1;
	}

	public WebElement getSave() {
		return save;
	}
	
	
	
	
	
	
}
