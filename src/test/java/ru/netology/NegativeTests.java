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

public class NegativeTests {

    private WebDriver driver;

    @BeforeAll
    public static void setupAll() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    void setUp () {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--headless");
        driver = new ChromeDriver(options);
        driver.get("http://localhost:9999");
    }
    @AfterEach
    public  void  tearDown() {
        driver.quit();
        driver = null;
    }



    @Test
    void shouldNotSubmitRequestTestWithoutName () {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+79574562231");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector("[data-test-id='name'] .input__sub"));
        assertTrue(result.isDisplayed());
        assertEquals("Поле обязательно для заполнения", result.getText().trim());
    }
    @Test
    void shouldNotSubmitRequestTestWithoutNumber () {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Даванкова Кристина");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("");
        driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector("[data-test-id='phone'] .input__sub"));
        assertTrue(result.isDisplayed());
        assertEquals("Поле обязательно для заполнения", result.getText().trim());
    }

    @Test
    void shouldNotSubmitRequestTestWithoutAcceptingAgreement () {
        driver.findElement(By.cssSelector("[data-test-id='name'] input")).sendKeys("Сидоров Николай");
        driver.findElement(By.cssSelector("[data-test-id='phone'] input")).sendKeys("+79574562231");
        driver.findElement(By.cssSelector("[data-test-id='agreement']"));
        driver.findElement(By.cssSelector("button[type='button']")).click();

        WebElement result = driver.findElement(By.cssSelector(".input_invalid"));
        assertTrue(result.isDisplayed());

    }




    }
