package PageObeject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	//declarazation
	@FindBy(xpath = "//img[@title='Create Product...']")
	private WebElement addingimg;
	
	@FindBy(name = "productname")
	private WebElement productnam;
	
	@FindBy(xpath = "//input[@class='crmbutton small save']")
	private WebElement save;
	
	//initialization
	
	public ProductPage(WebDriver driver) {
		
		PageFactory.initElements( driver ,this);
		
	}
	//utilization
	public WebElement getAddingimg() {
		return addingimg;
	}

	public WebElement getProductnam() {
		return productnam;
	}

	public WebElement getSave() {
		return save;
	}
	
	//business logic 
	
	public void addingimg() {
		addingimg.click();
	}
	
	public void productname() {
		productnam.click();
	}
	
	public void savebtn() {
		save.click();
	}
	
}
