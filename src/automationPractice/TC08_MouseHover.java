package automationPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC08_MouseHover {

    WebDriver driver;

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Launching Chrome browser...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    @Test
    public void mouseHover() {
        
        Actions actions = new Actions(driver);

       
        WebElement menuOption = driver.findElement(By.xpath("//*[@id='HTML3']/div[1]/div/button"));

        
        actions.moveToElement(menuOption).perform();
        System.out.println("Done Mouse hover on 'Point Me' button");

        WebElement selectMenuOption = driver.findElement(By.xpath("//*[@id='HTML3']/div[1]/div/div/a[1]"));
        System.out.println("Menu option is: " + selectMenuOption.getText());

        selectMenuOption.click();
        System.out.println("Selected 'Mobiles' from menu successfully");
    }

    @AfterMethod
    public void afterMethod() {
        driver.quit();
        System.out.println("Browser closed successfully");
    }
}