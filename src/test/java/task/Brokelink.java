package task;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Brokelink {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Scroll down to make links visible
        Actions act = new Actions(driver);
        act.scrollByAmount(0, 400).perform();

        // Step 1: Get all links
        List<WebElement> links = driver.findElements(By.xpath("//a"));
        System.out.println("Total links: " + links.size());

        // Step 2: Check each link
        for (WebElement eachLink : links) {

            String urlLink = eachLink.getAttribute("href");
            String linkText = eachLink.getText().trim();

            if (urlLink == null || urlLink.isEmpty()) {
                continue; 
            }

            try {
                URL url = new URI(urlLink).toURL();
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setConnectTimeout(5000); 
                con.setRequestMethod("GET");
                con.connect();

                int statusCode = con.getResponseCode();

                // Print only broken links
                if (statusCode >= 400) {
                    System.out.println("Broken Link: " + linkText + "  " + urlLink + "  Status: " + statusCode);
                }

            } catch (Exception e) {
                System.out.println("Error checking link: " + linkText + "  " + urlLink);
            }
        }

        driver.quit();
    }
}
