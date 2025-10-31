package automationPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC04_CountrySelect {

    WebDriver driver;

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Launching Chrome browser...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    @Test
    public void selectCountryFromDropdown() throws InterruptedException {
        // Locate the country dropdown using XPath
        WebElement countryDropdown = driver.findElement(By.xpath("//select[@id='country']"));

        // Create Select object to interact with dropdown
        Select select = new Select(countryDropdown);

        // Select by Visible Text
        select.selectByVisibleText("India");
        System.out.println("Selected country: India");


        select.selectByIndex(3);

        Thread.sleep(2000);

        // Select by Value (optional example)
        select.selectByValue("canada");

        System.out.println("Country dropdown test completed!");
    }

    @AfterMethod
    public void afterMethod() {
        
        System.out.println("Browser closed.");
    }
}