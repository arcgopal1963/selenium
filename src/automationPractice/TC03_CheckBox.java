package automationPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC03_CheckBox {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        System.out.println("Launching Chrome browser...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    @Test
    public void verifyCheckboxes() throws InterruptedException {
        // ✅ Validate isSelected and click (Sunday)
        WebElement checkBoxSunday = driver.findElement(By.xpath("//*[@id='sunday']"));
        boolean isSelected = checkBoxSunday.isSelected();
        System.out.println("Sunday Checkbox Initially Selected: " + isSelected);

        if (!isSelected) {
            checkBoxSunday.click();
            Thread.sleep(500);
            System.out.println("Sunday Checkbox After Click: " + checkBoxSunday.isSelected());
        }

        // ✅ Validate isDisplayed and click (Monday)
        WebElement checkBoxMonday = driver.findElement(By.xpath("//*[@id='monday']"));
        boolean isDisplayed = checkBoxMonday.isDisplayed();
        System.out.println("Monday Checkbox Displayed: " + isDisplayed);

        if (isDisplayed) {
            checkBoxMonday.click();
            Thread.sleep(500);
            System.out.println("Monday Checkbox After Click (Displayed): " + checkBoxMonday.isDisplayed());
        }

        // ✅ Validate isEnabled and click (Tuesday)
        WebElement checkBoxTuesday = driver.findElement(By.xpath("//*[@id='tuesday']"));
        boolean isEnabled = checkBoxTuesday.isEnabled();
        System.out.println("Tuesday Checkbox Enabled: " + isEnabled);

        if (isEnabled) {
            checkBoxTuesday.click();
            Thread.sleep(500);
            System.out.println("Tuesday Checkbox After Click (Enabled): " + checkBoxTuesday.isEnabled());
        }
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("Closing browser...");
        driver.quit();
    }
}