package PageObeject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DocumentPage {
	//declarazation
	@FindBy(xpath = "Create Document...")
	private WebElement addingl;
	
	
	@FindBy(name = "notes_title")
	private WebElement title;
	
	@FindBy(name="filename")
	private WebElement file;
	
	@FindBy(xpath = "//input[@class='crmbutton small cancel']")
	private WebElement save;
	
	//initiazation
	
	
	
	
	//utilization
	
	public WebElement getAddingl() {
		return addingl;
	}

	public WebElement getTitle() {
		return title;
	}

	public WebElement getFile() {
		return file;
	}

	public WebElement getSave() {
		return save;
	}

	public DocumentPage (WebDriver driver) {
		
		PageFactory.initElements( driver,this );
	}
	
	
	
	

}
