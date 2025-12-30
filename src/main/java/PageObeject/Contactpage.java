package PageObeject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contactpage {
	//declaration 
	@FindBy(xpath = "//img[@title='Create Contact...']")
	private WebElement aaddimg;
	
	@FindBy(name="lastname")
	private WebElement lasbtn;
	
    @FindBy(name="account_name")
    private WebElement organiname;
    
    @FindBy(xpath = "(//img[@title='Select'])[1]")
    private WebElement addimga;
    
    @FindBy(name = "search_text")
    private WebElement search;
    
    @FindBy(name="search")
    private WebElement name1;
    
    @FindBy(xpath = "//input[@class='crmButton small save']")
    
    private WebElement save2;
    
    //initialization
    
    public Contactpage(WebDriver driver) {
    	
    	PageFactory.initElements(driver, this);
    }
  //utilization

	public WebElement getAaddimg() {
		return aaddimg;
	}

	public WebElement getLasbtn() {
		return lasbtn;
	}

	public WebElement getOrganiname() {
		return organiname;
	}

	public WebElement getAddimga() {
		return addimga;
	}

	public WebElement getSearch() {
		return search;
	}

	public WebElement getName1() {
		return name1;
	}
    
    //businees logic 
	
	public void addind(){
		aaddimg.click();
	}
    
    
}
