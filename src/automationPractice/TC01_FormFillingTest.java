package automationPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;

public class TC01_FormFillingTest {

    WebDriver driver;

    @BeforeMethod
    public void beforeMethod() {
    	System.out.println("Open chrome");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    @Test
    public void fillForm() throws InterruptedException {
        
        driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Archana");

       
        driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("1234567890");

        
        driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("123, ABC, Chennai");
        
        
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("arcgopal1963@gmail.com");

        Thread.sleep(5000); 
    }

    @AfterMethod
    public void afterMethod() {
    	System.out.println("Close browser");
        driver.quit();  
    }
}