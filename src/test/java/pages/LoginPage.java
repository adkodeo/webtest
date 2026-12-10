package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By usernameField =
            By.id("username-field");

    private By passwordField =
            By.id("password-field");

    private By loginButton =
            By.id("login-form-submit");

    public LoginPage(
            WebDriver driver,
            WebDriverWait wait
    ) {
        this.driver = driver;
        this.wait = wait;
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField)
                .sendKeys(username);
    }

    public void login(
            String username,
            String password
    ) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField)
                .sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton)
                .click();
    }

    public Alert waitForAlert() {
        return wait.until(
                ExpectedConditions.alertIsPresent()
        );
    }

    public boolean isLoginButtonDisplayed() {
        return driver.findElement(loginButton).isDisplayed();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }

    public boolean isPasswordMasked() {
        String type = driver.findElement(passwordField)
                .getDomAttribute("type");

        return "password".equals(type);
    }
}