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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NegativeTestsForPhoneTextbox {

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
    void shouldNotSubmitRequestTestWithoutPhone() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Даванкова Кристина");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid[data-test-id='phone']"));
        assertTrue(result.isDisplayed());
        WebElement error = driver.findElement(By.cssSelector("[data-test-id='phone'] .input__sub"));
        assertEquals("Поле обязательно для заполнения", error.getText().trim());
    }

    @Test
    void shouldNotSubmitRequestTestWithoutPlusInPhone() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Даванкова Кристина");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("79813648263");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid[data-test-id='phone']"));
        assertTrue(result.isDisplayed());
        WebElement error = driver.findElement(By.cssSelector("[data-test-id='phone'] .input__sub"));
        assertEquals("Телефон указан неверно. Должно быть 11 цифр, например, +79012345678.", error.getText().trim());
    }

    @Test
    void shouldNotSubmitRequestTestWith10NumbersInPhone() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Даванкова Кристина");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+7981364826");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid[data-test-id='phone']"));
        assertTrue(result.isDisplayed());
        WebElement error = driver.findElement(By.cssSelector("[data-test-id='phone'] .input__sub"));
        assertEquals("Телефон указан неверно. Должно быть 11 цифр, например, +79012345678.", error.getText().trim());
    }

    @Test
    void shouldNotSubmitRequestTestWith12NumbersInPhone() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Даванкова Кристина");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+798136482639");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid[data-test-id='phone']"));
        assertTrue(result.isDisplayed());
        WebElement error = driver.findElement(By.cssSelector("[data-test-id='phone'] .input__sub"));
        assertEquals("Телефон указан неверно. Должно быть 11 цифр, например, +79012345678.", error.getText().trim());
    }

    @Test
    void shouldNotSubmitRequestTestWithInvalidSymbolsInPhone() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Даванкова Кристина");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+7(981)364-82-68");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid[data-test-id='phone']"));
        assertTrue(result.isDisplayed());
        WebElement error = driver.findElement(By.cssSelector("[data-test-id='phone'] .input__sub"));
        assertEquals("Телефон указан неверно. Должно быть 11 цифр, например, +79012345678.", error.getText().trim());
    }

    @Test
    void shouldNotSubmitRequestTestWithLettersInPhone() {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Даванкова Кристина");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+798136482hehe639");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid[data-test-id='phone']"));
        assertTrue(result.isDisplayed());
        WebElement error = driver.findElement(By.cssSelector("[data-test-id='phone'] .input__sub"));
        assertEquals("Телефон указан неверно. Должно быть 11 цифр, например, +79012345678.", error.getText().trim());
    }
}
