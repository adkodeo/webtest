package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FirstWebTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.get(
                    "https://www.selenium.dev/selenium/web/web-form.html"
            );

            WebElement textBox =
                    driver.findElement(By.name("my-text"));

            WebElement submitButton =
                    driver.findElement(By.cssSelector("button[type='submit']"));

            textBox.sendKeys("QA Practice 1");

            String enteredValue = textBox.getAttribute("value");

            if (enteredValue.equals("QA Practice 1")) {
                System.out.println("INPUT CHECK PASS");
            } else {
                System.out.println("INPUT CHECK FAIL");
            }

            submitButton.click();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(5));

            WebElement message = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("message")
                    )
            );

            String actualResult = message.getText();
            String expectedResult = "Received!";

            if (actualResult.equals(expectedResult)) {

                System.out.println("TEST PASS");

            } else {

                System.out.println("TEST FAIL");
                System.out.println(
                        "Expected: " + expectedResult
                );
                System.out.println(
                        "Actual: " + actualResult
                );
            }

        } finally {

            driver.quit();

        }
    }
}