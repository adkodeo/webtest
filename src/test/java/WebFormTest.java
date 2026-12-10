import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WebFormTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {

        driver = new ChromeDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(5)
        );

        driver.get(
                "https://www.selenium.dev/selenium/web/web-form.html"
        );
    }

    @Test
    void submitFormSuccessfully() {

        WebElement textBox =
                driver.findElement(By.name("my-text"));

        WebElement submitButton =
                driver.findElement(
                        By.cssSelector("button[type='submit']")
                );

        textBox.sendKeys("Automation Test 001");

        String actualInput =
                textBox.getAttribute("value");

        assertEquals(
                "Automation Test 001",
                actualInput
        );

        submitButton.click();

        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("message")
                )
        );

        assertEquals(
                "Received!",
                message.getText()
        );
    }

    @Test
    void verifyPageTitle() {

        String actualTitle = driver.getTitle();

        assertEquals(
                "Web form",
                actualTitle
        );
    }

    @Test
    void emptyTextInput(){
        WebElement textBox =
                driver.findElement(By.name("my-text"));


        WebElement submitButton =
                driver.findElement(
                        By.cssSelector("button[type='submit']")
                );

        assertEquals(
                "",
                textBox.getAttribute("value")
        );

        submitButton.click();

        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("message")
                )
        );

        assertEquals(
                "Received!",
                message.getText()
        );

    }

    @AfterEach
    void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
