package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void loginAs(String userName, String password) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(userName);
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public boolean isErrorMessageDisplayed() {
        return !driver.findElements(errorMessage).isEmpty();
    }

    public String getErrorMessage() {
        if (driver.findElements(errorMessage).isEmpty()) {
            return "";
        }
        return driver.findElement(errorMessage).getText().trim();
    }
}
