package ru.netology;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.*;

public class NegativeTestsForNameTextbox {

    private WebDriver driver;

    @BeforeAll
    public static void setupAll() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--headless");
        driver = new ChromeDriver(options);
        driver.get("http://localhost:9999");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
        driver = null;
    }


    @Test
    void shouldNotSubmitRequestTestWithoutName() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+79574562231");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid[data-test-id='name']"));
        assertTrue(result.isDisplayed());
        WebElement error = driver.findElement(By.cssSelector("[data-test-id='name'] .input__sub"));
        assertEquals("Поле обязательно для заполнения", error.getText().trim());
    }

    @Test
    void shouldNotSubmitRequestTestWithEnglishLettersInName() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Alex Stone");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+79574562231");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid[data-test-id='name']"));
        assertTrue(result.isDisplayed());
        WebElement error = driver.findElement(By.cssSelector("[data-test-id='name'] .input__sub"));
        assertEquals("Имя и Фамилия указаные неверно. Допустимы только русские буквы, пробелы и дефисы.", error.getText().trim());

    }

    @Test
    void shouldNotSubmitRequestTestWithInvalidSymbolsInName() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("@Max");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+79574562231");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid[data-test-id='name']"));
        assertTrue(result.isDisplayed());
        WebElement error = driver.findElement(By.cssSelector("[data-test-id='name'] .input__sub"));
        assertEquals("Имя и Фамилия указаные неверно. Допустимы только русские буквы, пробелы и дефисы.", error.getText().trim());
    }

    @Test
    void shouldNotSubmitRequestTestWithNumbersInName() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Anna1999");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+79574562231");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid[data-test-id='name']"));
        assertTrue(result.isDisplayed());
        WebElement error = driver.findElement(By.cssSelector("[data-test-id='name'] .input__sub"));
        assertEquals("Имя и Фамилия указаные неверно. Допустимы только русские буквы, пробелы и дефисы.", error.getText().trim());
    }
}
