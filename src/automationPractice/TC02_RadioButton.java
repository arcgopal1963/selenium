package automationPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC02_RadioButton {

    WebDriver driver;

    @BeforeMethod
    public void beforeMethod() {
    	System.out.println("Open chrome");
        
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
    }
    @Test
    public void verifyRadioButtons() throws InterruptedException {  
        WebElement radioButtonMale = driver.findElement(By.xpath("//*[@id='male']"));
        boolean isSelected = radioButtonMale.isSelected();
        System.out.println("Male RadioButton Initially Selected: " + isSelected);
        if (!isSelected) {
            radioButtonMale.click();
            Thread.sleep(500);
            System.out.println("Male RadioButton After Click: " + radioButtonMale.isSelected());
        }
        WebElement radioButtonFemale = driver.findElement(By.xpath("//*[@id='female']"));
        boolean isDisplayed = radioButtonFemale.isDisplayed();
        System.out.println("Female RadioButton Displayed: " + isDisplayed);

        if (isDisplayed) {
            radioButtonFemale.click();
            Thread.sleep(500);
            System.out.println("Female RadioButton After Click (Displayed): " + radioButtonFemale.isDisplayed());
        }
        boolean isEnabled = radioButtonMale.isEnabled();
        System.out.println("Male RadioButton Enabled: " + isEnabled);

        if (isEnabled) {
            radioButtonMale.click();
            Thread.sleep(500);
            System.out.println("Male RadioButton After Click (Enabled): " + radioButtonMale.isEnabled());
        }
    }

    @AfterMethod
    public void afterMethod() {
    	System.out.println("Close browser");
        driver.quit();
    }
}