import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.Duration;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DynamicControlsManualSkillWill {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeAll
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    @Test
    public void testEnableInputFieldManual() throws Exception {
        // გახსენი საიტი
        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        // Enable ღილაკზე დაჭერა
        WebElement enableButton = driver.findElement(By.xpath("//button[text()='Enable']"));
        enableButton.click();

        // დაელოდე input field იყოს enabled
        WebElement inputField = driver.findElement(By.xpath("//input[@type='text']"));
        wait.until(ExpectedConditions.elementToBeClickable(inputField));

        // შეამოწმე გამოჩენილი ტექსტი
        WebElement message = driver.findElement(By.id("message"));
        wait.until(ExpectedConditions.textToBePresentInElement(message, "It's enabled!"));

        System.out.println("Input field is enabled. Message: " + message.getText());
        System.out.println("Button text now: " + enableButton.getText());

        // Manual step: აკრიფე SkillWill input field-ში
        System.out.println("Now type 'SkillWill' manually in browser input field.");
        System.out.println("When done, press Enter in this terminal to close the browser...");

        // ელოდება Enter-ს ტერმინალში
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br.readLine(); // აქ კოდის ტერმინალი შეჩერებულია, ბრაუზერი ღიაა

    }

    @AfterAll
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}



//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.junit.jupiter.api.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.time.Duration;
//
//@TestInstance(TestInstance.Lifecycle.PER_CLASS)
//public class DynamicControlsTest {
//
//    WebDriver driver;
//    WebDriverWait wait;
//
//    @BeforeAll
//    public void setup() {
//        WebDriverManager.chromedriver().setup();
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
//    }
//    @Test
//    public void testEnableInputField() throws Exception {
//
//        driver.get("http://the-internet.herokuapp.com/dynamic_controls");
//
//        WebElement enableButton = driver.findElement(By.xpath("//button[text()='Enable']"));
//        enableButton.click();
//
//        WebElement inputField = driver.findElement(By.xpath("//input[@type='text']"));
//        wait.until(ExpectedConditions.elementToBeClickable(inputField));
//
//        Assertions.assertTrue(inputField.isEnabled(), "Input field უნდა იყოს enabled");
//
//        WebElement message = driver.findElement(By.id("message"));
//        wait.until(ExpectedConditions.textToBePresentInElement(message, "It's enabled!"));
//        Assertions.assertEquals("It's enabled!", message.getText());
//
//        Assertions.assertEquals("Disable", enableButton.getText());
//
//        inputField.sendKeys("SkillWill");
//        System.out.println("Typed text: SkillWill");
//    }
//
//    @AfterAll
//    public void teardown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
//}