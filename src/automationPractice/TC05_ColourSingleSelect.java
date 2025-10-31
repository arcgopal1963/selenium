package automationPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class TC05_ColourSingleSelect {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Launching Chrome browser...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        // Initialize explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void selectColorFromDropdown() {
        // Wait until the colour dropdown is visible (using XPath)
        WebElement colorDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='colors']"))
        );

        // Create Select object for single select dropdown
        Select select = new Select(colorDropdown);

        // Select by Visible Text
        select.selectByVisibleText("Red");
        System.out.println("Selected color by text: Red");

        // Wait until "Red" appears in the dropdown
        wait.until(ExpectedConditions.textToBePresentInElement(colorDropdown, "Red"));

        // Select by Index (example)
        select.selectByIndex(2);
        System.out.println("Selected color by index: 2");

        // Select by Value (example, value attribute in HTML)
        select.selectByValue("green");
        System.out.println(" Selected color by value: green");

        wait.until(ExpectedConditions.textToBePresentInElement(colorDropdown, "Green"));
        
        System.out.println("Colour dropdown selection test completed successfully!");
    }

    @AfterMethod
    public void afterMethod() {
         driver.quit();
        System.out.println("Browser closed.");
    }
}