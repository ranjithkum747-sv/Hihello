package genericlibraries;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtils {

	/**
	 *  This method  is used maximise window
	 *  @author Ranjith
	 * @param driver
	 */
	public void maximizeWindow(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	/**
	 * this method is  wait for page 
       @author Ranjith
	 * @param driver
	 * @param seconds
	 */

	public  void waitForPageload(WebDriver driver , int seconds)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));

	}
	/**
	 * This method is  waitutilselement to be visible
       @author Ranjith
	 * @param driver
	 * @param seconds
	 */
		public void waitUtilEleToBevisible (WebDriver driver , int seconds ,WebElement element)
		{

			WebDriverWait wait = new 	WebDriverWait(driver,Duration.ofSeconds(seconds));
			wait.until(ExpectedConditions.visibilityOf(element));

		}
		/**
		 * this method is  waituntil element to for
	       @author Ranjith
		 * @param driver
		 * @param seconds
		 */

		public  void waituntilelementToBeClickable(WebDriver driver, int sec, WebElement elenment)
		{
              WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(sec));
              wait.until(ExpectedConditions.elementToBeClickable(elenment));
		}

		public Select dropdown(WebElement element)
		{

			Select sel = new  Select(element);
			return sel;


		}
		/**
		 * This method is used to dropdown using value
		 * @param element
		 * @param value
		 */
		public void dropdownUsingValue(WebElement element , String  value)

		{
          dropdown(element).selectByValue(value);
		}
		/**
		 * This method is using dropdownusing visible Text
		 * @param element
		 * @param text
		 */
		public void dropdownusingVisibleText(WebElement element,String text)
		{
			dropdown(element).selectByVisibleText(text);
		}
        public void dropdownUsingIndex(WebElement element, int index)
        {
        	dropdown(element).selectByIndex(index);
        }
		public Actions actions(WebDriver driver)
		{
			Actions act = new Actions(driver);


			return act;


		}

		public void mouseHover(WebDriver driver, WebElement element)
		{

			actions(driver).moveToElement(element).perform();
		}
		

		public void mouseHoverAndClickOnEle(WebDriver driver,WebElement element )
		{
			actions(driver).moveToElement(element).click(element).perform();
		}

		public void dragAndDrop(WebDriver driver, WebElement src, WebElement dst)
		{
			actions(driver).dragAndDrop(src, dst).perform();
		}

		public void doubleClick(WebDriver driver ,WebElement element) {

			actions(driver).doubleClick(element).perform();
		}
		public void scrollWebpage(WebDriver  driver, int x, int y)
		{
			actions(driver).scrollByAmount(x, y).perform();
		}
		public void moveToElement(WebDriver driver,WebElement element)
		{
			actions(driver).moveToElement(element).perform();
		}
		
		public void scrollToWebelement(WebDriver driver, WebElement element )
		{
			actions(driver).scrollToElement(element).perform();
		}
		
		
		public void switchToChildWindow(WebDriver driver, String expTitle)
		{
			String parent = driver.getWindowHandle();
			Set<String> windows = driver.getWindowHandles();

			Iterator<String> it = windows.iterator();
			while(it.hasNext())
			{
				String currentWin = it.next();
				String actualTitle = driver.switchTo().window(currentWin).getTitle();
				if(actualTitle.contains(expTitle));

				break;
			}
		}
		
		public void switchtowindowbyid(WebDriver driver) {
			
			 String parentID = driver.getWindowHandle();
             
             Set<String> windows= driver.getWindowHandles(); 
             
             for(String win : windows)
             {
            	 driver.switchTo().window(win);
            	 
            	 if(!(win.equals(parentID))) {
            		 
            		 break;
            	 }
             }
		}

		public void switchToParentWindow (WebDriver driver,String ParentID)
		{
			driver.switchTo().window(ParentID);
		}
		
		public void switchToWindow(WebDriver driver,String expTitle)
		{
//			String parentID= driver.getWindowHandle();
			
			Set<String> windows = driver.getWindowHandles();
			Iterator<String> it = windows.iterator();
			while(it.hasNext())
			{
				String current = it.next();
				
				String actTitle =  driver.switchTo().window(current).getTitle();
				
				if(actTitle.contains(expTitle));
				{
					break;
				}
				
			}
		}

		//frames
		public void switchToChildFrame(WebDriver driver, int index)
		{
			driver.switchTo().frame(index);
		}

		public void switchToChildFrame(WebDriver driver, String name)

		{
			driver.switchTo().frame(name);
		}
		public void switchToChildFrame(WebDriver driver, WebElement element)

		{
			driver.switchTo().frame(element);
		}

		public void switchToParentFrame(WebDriver driver)
		{
			driver.switchTo().parentFrame();
		}
		public void switchToManiFrame(WebDriver driver)
		{
			driver.switchTo().defaultContent();
		}

        












		//alert popup

		public void acceptAlertPopup(WebDriver driver)
		{
			driver.switchTo().alert().accept();
		}

		public void cancelAlertPopup(WebDriver driver)
		{
			driver.switchTo().alert().dismiss();
		}

		public void getTextFromAlertPopup(WebDriver driver)
		{
			driver.switchTo().alert().getText();

		}

		public void enterValueIntoAlertTextField(WebDriver driver, String value)
		{
			driver.switchTo().alert().sendKeys(value);
		}
		//javaexecuter  methods
	}
