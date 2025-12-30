package PageObeject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DocumentPage1 {
  //declarazation
	@FindBy(name = "add")
	private WebElement addfolder;
	
	@FindBy(name = "folderName")
	private WebElement firstname;
	
	@FindBy(name = "folderDesc")
	private WebElement discription;
	
	
	 //initiazation
	
	
	public DocumentPage1(WebDriver driver) {
		
		PageFactory.initElements( driver,this);
	}

	//utilization
	public WebElement getAddfolder() {
		return addfolder;
	}


	public WebElement getFirstname() {
		return firstname;
	}


	public WebElement getDiscription() {
		return discription;
	}
	
	
	
	
	
}
