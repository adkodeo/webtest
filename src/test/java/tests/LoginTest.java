package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.LoginPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;
    LoginPage loginPage;

    @BeforeEach
    void setUp() {

        driver = new ChromeDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(5)
        );

        driver.get(
                "https://www.selenium.dev/selenium/web/login.html"
        );

        loginPage = new LoginPage(
                driver,
                wait
        );
    }

    @Test
    void invalidLogin() {

        loginPage.login(
                "aseng",
                "yoga123"
        );

        Alert alert =
                loginPage.waitForAlert();

        assertEquals(
                "Please enter valid credentials",
                alert.getText()
        );

        alert.accept();
    }

    @Test
    void emptyCredentials() {

        loginPage.login("", "");

        Alert alert =
                loginPage.waitForAlert();

        assertEquals(
                "Please enter valid credentials",
                alert.getText()
        );

        alert.accept();
    }

    @Test
    void emptyPassword() {

        loginPage.login("aseng", "");

        Alert alert =
                loginPage.waitForAlert();

        assertEquals(
                "Please enter valid credentials",
                alert.getText()
        );

        alert.accept();
    }

    @Test
    void verifyLoginPageUI() {

        assertAll(
                "Login Page UI Verification",

                () -> assertTrue(
                        loginPage.isLoginButtonDisplayed(),
                        "Login button should be visible"
                ),

                () -> assertTrue(
                        loginPage.isLoginButtonEnabled(),
                        "Login button should be enabled"
                ),

                () -> assertTrue(
                        loginPage.isPasswordMasked(),
                        "Password should be masked by default"
                )
        );
    }

    @AfterEach
    void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}