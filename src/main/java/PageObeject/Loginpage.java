package PageObeject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {

	
	//Declaration
	
	@FindBy(name ="user_name")
	 private WebElement usernameEtd;
	
	@FindBy(name ="user_password")
	 private WebElement passwordEtd;
	
	@FindBy(id ="submitButton")
	 private WebElement submitBtn;
	
	
	
	
	//initizaltion
     public Loginpage(WebDriver driver) {
    	 
    	 PageFactory.initElements(driver, this);
     }


   //utilization
	 public WebElement getUsernameEtd() {
		 return usernameEtd;
	 }



	 public WebElement getPasswordEtd() {
		 return passwordEtd;
	 }



	 public WebElement getSubmitBtn() {
		 return submitBtn;
	 }
     
 
     //business logic 
	 
	 public void login(String un , String pw) {
		 
		 usernameEtd.sendKeys(un);
		 passwordEtd.sendKeys(un);
		 submitBtn.click();
	 }
	
	
}
