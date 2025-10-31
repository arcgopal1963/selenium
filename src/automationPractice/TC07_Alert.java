package automationPractice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC07_Alert {

    WebDriver driver;

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Launching Chrome browser...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    @Test(priority = 1)
    public void handleSimpleAlert() {
        // Click on Simple Alert
        driver.findElement(By.xpath("//*[@id='alertBtn']")).click();

        Alert simpleAlert = driver.switchTo().alert();
        String alertText = simpleAlert.getText();
        System.out.println("Simple Alert Text: " + alertText);
        simpleAlert.accept();
    }

    @Test(priority = 2)
    public void handleConfirmationAlert_OK() {
        // Click on Confirmation Alert (OK)
        driver.findElement(By.xpath("//*[@id='confirmBtn']")).click();

        Alert confAlert = driver.switchTo().alert();
        String confText = confAlert.getText();
        System.out.println("Confirmation Alert Text (OK): " + confText);
        confAlert.accept();
    }

    @Test(priority = 3)
    public void handleConfirmationAlert_Cancel() {
        // Click on Confirmation Alert (Cancel)
        driver.findElement(By.xpath("//*[@id='confirmBtn']")).click();

        Alert confCancAlert = driver.switchTo().alert();
        String confText = confCancAlert.getText();
        System.out.println("Confirmation Alert Text (Cancel): " + confText);
        confCancAlert.dismiss();
    }

    @Test(priority = 4)
    public void handlePromptAlert() {
        // Click on Prompt Alert
        driver.findElement(By.xpath("//*[@id='promptBtn']")).click();

        Alert promptAlert = driver.switchTo().alert();
        String promptText = promptAlert.getText();
        System.out.println("Prompt Alert Text: " + promptText);

        promptAlert.sendKeys("Selenium");
        promptAlert.accept();
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("Closing browser...");
        driver.quit();
    }
}