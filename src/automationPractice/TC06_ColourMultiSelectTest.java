package automationPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.List;

public class TC06_ColourMultiSelectTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
    }

    @Test
    public void selectMultipleColors() throws InterruptedException {
        
        WebElement colorDropdown = driver.findElement(By.xpath("//select[@id='colors']"));
        
        
        Select select = new Select(colorDropdown);

       
        if (select.isMultiple()) {
            // Select multiple colors by visible text
            select.selectByVisibleText("Red");
            select.selectByVisibleText("Green");
            select.selectByVisibleText("Blue");

           

            
            List<WebElement> selectedOptions = select.getAllSelectedOptions();
            System.out.println("Selected Colors:");
            for (WebElement option : selectedOptions) {
                System.out.println(option.getText());
            }

           
            select.deselectByVisibleText("Green");
            Thread.sleep(2000);

           
            System.out.println("After deselecting Green:");
            for (WebElement option : select.getAllSelectedOptions()) {
                System.out.println(option.getText());
            }
        } else {
            System.out.println("Dropdown does not support multiple selections.");
        }
    }

    @AfterMethod
    public void afterMethod() {
        driver.quit();
    }
}