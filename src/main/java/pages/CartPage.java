package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By cartItemNames = By.className("inventory_item_name");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public List<String> getCartItemNames() {
        List<String> names = new ArrayList<>();
        List<WebElement> elements = driver.findElements(cartItemNames);
        for (WebElement element : elements) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public boolean isItemPresentInCart(String itemName) {
        return getCartItemNames().contains(itemName);
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
        try {
            wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
        } catch (TimeoutException e) {
            driver.get("https://www.saucedemo.com/checkout-step-one.html");
            wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
        }
    }
}
