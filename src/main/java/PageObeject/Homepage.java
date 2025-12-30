package PageObeject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericlibraries.WebDriverUtils;

public class Homepage extends WebDriverUtils {
	//decalrazation
	@FindBy(linkText = "Calendar")
	private WebElement calenderlink;
	
	@FindBy(linkText = "Organizations")
	private WebElement oraganization;
	
	@FindBy(linkText = "Contacts")
	private WebElement contact;
	
	@FindBy(linkText = "Opportunities")
	private WebElement opportunity;
	
	@FindBy(linkText = "Products")
	private WebElement product;
	
	@FindBy(linkText = "Documents")
	private WebElement document;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	
	private WebElement adminstraiton;
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement signout;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/Home.PNG']")
	private WebElement homeicon;
	
	//intilization
	
    public Homepage(WebDriver driver) {
   	 
   	 PageFactory.initElements(driver, this);
    }
    
    //utilization

	public WebElement getCalenderlink() {
		return calenderlink;
	}

	public WebElement getOraganization() {
		return oraganization;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getOpportunity() {
		return opportunity;
	}

	public WebElement getProduct() {
		return product;
	}

	public WebElement getDocument() {
		return document;
	}

	public WebElement getAdminstraiton() {
		return adminstraiton;
	}
	
	public WebElement getHomeicon() {
		return homeicon;
	}


	public WebElement getSignout() {
		return signout;
	}
    
    //business logic 
	
	public void calenderOnlink() {
		calenderlink.click();
	}
	public void organisation() {
		oraganization.click();
	}
	
	public void contactpagelink(){
		contact.click();
		
	}
	
	public void opportunitylink() {
		opportunity.click();
	}
	
	public void productlink() {
		product.click();
	}
	public void documentlink() {
		document.click();
	}
	 
	public void admintaration(WebDriver driver)
	{
		mouseHover(driver, adminstraiton);
		//adminstraiton.click();
		waituntilelementToBeClickable(driver, 20, signout);
		mouseHoverAndClickOnEle(driver, signout);
	
	}
	
	public void homeiconclick() {
		homeicon.click();
	}

	public void  signout() {
		signout.click();
	}
}
