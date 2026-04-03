import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DynamicControlsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeAll
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testEnableInputField() {

        System.out.println("TEST STARTED");

        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        By buttonLocator = By.xpath("//form[@id='input-example']//button");
        By inputLocator = By.xpath("//input[@type='text']");
        By messageLocator = By.id("message");

        driver.findElement(buttonLocator).click();

        wait.until(ExpectedConditions.textToBe(messageLocator, "It's enabled!"));

        WebElement inputField = driver.findElement(inputLocator);
        WebElement button = driver.findElement(buttonLocator);

        inputField.sendKeys("SkillWill");


        Assertions.assertTrue(inputField.isEnabled(), "Input field უნდა იყოს enabled");
        Assertions.assertEquals("It's enabled!", driver.findElement(messageLocator).getText());
        Assertions.assertEquals("Disable", button.getText());
        //Thread.sleep(4000);
    }

    @AfterAll
    public void teardown(){
        if (driver != null) {
            driver.quit();
        }
    }
}