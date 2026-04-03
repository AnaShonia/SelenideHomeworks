package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class WebElementsTest {

    WebDriver driver;

    @BeforeAll
    public static void setupAll() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void addRemoveElementsTest() {
        driver.get("http://the-internet.herokuapp.com/add_remove_elements/");


        for (int i = 0; i < 4; i++) {
            driver.findElement(By.xpath("//button[text()='Add Element']")).click();
        }


        List<WebElement> deleteButtons = driver.findElements(By.cssSelector("button.added-manually"));
        WebElement lastButton = deleteButtons.get(deleteButtons.size() - 1);

        System.out.println("ბოლო Delete ბტონი: " + lastButton.getText());
    }

    @Test
    public void challengingDomTest() {
        driver.get("http://the-internet.herokuapp.com/challenging_dom");


        WebElement targetRow = driver.findElement(
                By.xpath("//td[text()='Apeirian9']")
        );


        WebElement loremCell = targetRow.findElement(By.xpath("preceding-sibling::td[1]"));
        System.out.println("Lorem მნიშვნელობა: " + loremCell.getText());


        WebElement nextCell = targetRow.findElement(By.xpath("following-sibling::td[1]"));
        System.out.println("შემდეგი მნიშვნელობა: " + nextCell.getText());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}