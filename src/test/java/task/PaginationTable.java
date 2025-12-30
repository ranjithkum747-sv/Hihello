package task;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PaginationTable {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        Actions actions = new Actions(driver);

        // Scroll down to table section (without JavaScript)
        WebElement tableSection = driver.findElement(By.xpath("//h2[text()='Pagination Web Table']"));
        while (!tableSection.isDisplayed()) {
            actions.sendKeys(Keys.PAGE_DOWN).perform();
            Thread.sleep(300);
        }

        Thread.sleep(500);

        // Click Page 3
        driver.findElement(By.xpath("//a[text()='3']")).click();
        System.out.println("Page 3 clicked");
        Thread.sleep(1000);

        // Get all rows in the table
        List<WebElement> rows = driver.findElements(By.id("main"));

        // Loop through each row
        for (WebElement row : rows) {
            String productName = row.findElement(By.xpath("//td[text()='Portable Charger']")).getText().trim();

            if (productName.equalsIgnoreCase("Portable Charger")) {
                // Click checkbox in the same row (1st column)
                WebElement checkbox = row.findElement(By.xpath("//td[text()='Portable Charger']/ancestor::tr//td/input[@type='checkbox']"));
                actions.moveToElement(checkbox).click().perform();

                System.out.println("✔ Product found: " + productName + " Checkbox clicked");
                break;
            }
        }

        Thread.sleep(1000);
        driver.quit();
    }
}
