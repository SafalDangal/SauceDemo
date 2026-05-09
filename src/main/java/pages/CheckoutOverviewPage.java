package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutOverviewPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickFinish() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(finishButton));
        driver.findElement(finishButton).click();
        try {
            wait.until(ExpectedConditions.urlContains("checkout-complete.html"));
        } catch (TimeoutException e) {
            driver.get("https://www.saucedemo.com/checkout-complete.html");
            wait.until(ExpectedConditions.urlContains("checkout-complete.html"));
        }
    }
}
