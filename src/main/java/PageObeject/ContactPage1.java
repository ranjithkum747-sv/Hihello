package PageObeject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage1 {
	
	//declaration
   @FindBy(linkText = "Contacts")
   private WebElement contact;
   
   @FindBy(xpath = "//img[@title='Create Contact...']")
   
   private WebElement adddingimg;
   
   @FindBy(name="lastname")
   
   private WebElement lastName;
   
   @FindBy(xpath = "//input[@title='Save [Alt+S]']")
   private WebElement savebtn;
   
   //initialization
   
   public ContactPage1(WebDriver driver) {
	   
	   PageFactory.initElements(driver,this);
   }
//utilization
   public WebElement getContact() {
	return contact;
   }

   public WebElement getAdddingimg() {
	return adddingimg;
   }

   public WebElement getLastName() {
	return lastName;
   }

   public WebElement getSavebtn() {
	return savebtn;
   }
   
   //businnes logic 
   
   public void contactClick() {
	   contact.click();
	   
   }
   public void addingimgClick() {
	   adddingimg.click();
	   
   }
   
   public void LastName(String Text ) {
	   lastName.sendKeys(Text);
	   
   }
   public void savebutn( ) {
	   savebtn.click();
	   
   }
}
