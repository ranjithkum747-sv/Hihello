package PageObeject;

import org.apache.poi.poifs.property.Parent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericlibraries.WebDriverUtils;

public class CalenderPage extends WebDriverUtils{
	//declarazation 
	@FindBy( linkText =  "Day")
	private WebElement daybtmn;

	@FindBy(xpath = "//td[@class='calAddButton']")
	private WebElement addbtm;

	@FindBy(linkText = "Meeting")
	private WebElement Meetingbtn;

	@FindBy(name = "subject")

	private WebElement subj;

	@FindBy(name = "starthr")
	private WebElement hour;

	@FindBy(name = "startmin")
	private WebElement min;

	@FindBy(name = "startfmt")
	private WebElement ampo;

	@FindBy(name ="eventsave")
	private WebElement eventsaves;

	@FindBy(xpath = "//a[@href='index.php?module=Home&action=index']")
	private WebElement homepage;


	//initialization
	public CalenderPage(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}

	//utilization

	public WebElement getDaybtmn() {
		return daybtmn;
	}


	public WebElement getAddbtm() {
		return addbtm;
	}


	public WebElement getMeetingbtn() {
		return Meetingbtn;
	}

	public WebElement getSubj() {

		return subj;
	}


	public WebElement getHour() {
		return hour;
	}



	public WebElement getMin() {
		return min;
	}


	public WebElement getAmpo() {
		return ampo;
	}


	public WebElement getEventsaves() {
		return eventsaves;
	}


	public WebElement getHomepage() {
		return homepage;
	}


	//businees logic 

	public void  addingeven(WebDriver driver , String hr,String mins , String day, String event) {

		daybtmn.click();


		moveToElement(driver, addbtm);
		Meetingbtn.click();

         String parentID = driver.getWindowHandle();
		switchtowindowbyid(driver);

		subj.sendKeys(event);

		dropdownusingVisibleText(hour, hr);

		dropdownusingVisibleText(min, mins);

		dropdownusingVisibleText(ampo, day);

		scrollToWebelement(driver, eventsaves);
		eventsaves.click();

		switchToParentWindow(driver, parentID);

	




	}




}
