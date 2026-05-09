package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {
    private static final long FILTER_TRANSITION_DELAY_MS =
            Long.parseLong(System.getProperty("filterDelayMs", "700"));
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By productSortDropdown = By.className("product_sort_container");
    private final By productNames = By.className("inventory_item_name");
    private final By productPrices = By.className("inventory_item_price");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By inventoryItemCards = By.className("inventory_item");
    private final By inventoryItemName = By.className("inventory_item_name");
    private final By inventoryItemButton = By.tagName("button");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isOnInventoryPage() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    public void sortByNameDescending() {
        applySortByValue("za");
    }

    public void sortByPriceLowToHigh() {
        applySortByValue("lohi");
    }

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        List<WebElement> elements = driver.findElements(productNames);
        for (WebElement element : elements) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement element : driver.findElements(productPrices)) {
            prices.add(Double.parseDouble(element.getText().replace("$", "").trim()));
        }
        return prices;
    }

    public void addItemToCartByName(String itemName) {
        for (WebElement card : driver.findElements(inventoryItemCards)) {
            String currentName = card.findElement(inventoryItemName).getText().trim();
            if (currentName.equals(itemName)) {
                card.findElement(inventoryItemButton).click();
                return;
            }
        }
        throw new NoSuchElementException("Item not found: " + itemName);
    }

    public int getCartItemCount() {
        if (driver.findElements(cartBadge).isEmpty()) {
            return 0;
        }
        return Integer.parseInt(driver.findElement(cartBadge).getText().trim());
    }

    public void openCart() {
        driver.findElement(cartLink).click();
        try {
            wait.until(ExpectedConditions.urlContains("cart.html"));
        } catch (TimeoutException e) {
            driver.get("https://www.saucedemo.com/cart.html");
            wait.until(ExpectedConditions.urlContains("cart.html"));
        }
    }

    private void applySortByValue(String value) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(productSortDropdown));
        // Use center-click interaction on the dropdown before selecting an option.
        new Actions(driver).moveToElement(dropdown, 0, 0).click().perform();
        new Select(dropdown).selectByValue(value);
        delayForFilterTransition();
    }

    private void delayForFilterTransition() {
        try {
            Thread.sleep(FILTER_TRANSITION_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for filter transition.", e);
        }
    }
}
