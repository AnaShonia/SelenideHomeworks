package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class DynamicControlsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        // ChromeDriver-ს ავტომატურად დაყენება
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 10 წამიანი explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testDynamicControls() {
        // 1️⃣ URL-ზე წასვლა
        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        // 2️⃣ Enable ღილაკზე დაჭერა
        WebElement enableBtn = driver.findElement(By.xpath("//button[text()='Enable']"));
        enableBtn.click();

        // 3️⃣ Input field-ის ელემენტის ჩაკაკუნება / enabled-მოწმობა
        WebElement inputField = driver.findElement(By.xpath("//input[@type='text']"));
        wait.until(ExpectedConditions.elementToBeClickable(inputField));
        Assert.assertTrue(inputField.isEnabled(), "Input field არ გახდა enabled!");

        // 4️⃣ ტექსტის "It's enabled!" შემოწმება
        WebElement message = driver.findElement(By.id("message"));
        wait.until(ExpectedConditions.visibilityOf(message));
        Assert.assertEquals(message.getText(), "It's enabled!", "ტექსტი არ ემთხვევა!");

        // 5️⃣ ღილაკის ტექსტის შემოწმება (Disable)
        WebElement toggleBtn = driver.findElement(By.xpath("//button[@onclick='swapInput()']"));
        Assert.assertEquals(toggleBtn.getText(), "Disable", "ღილაკის ტექსტი არ არის Disable");

        // 6️⃣ ტექსტის ჩაწერა და გაწმენდა
        inputField.sendKeys("SkillWill");
        inputField.clear();
    }

    @AfterClass
    public void tearDown() {
        // ბრაუზერის დახურვა
        if (driver != null) {
            driver.quit();
        }
    }
}