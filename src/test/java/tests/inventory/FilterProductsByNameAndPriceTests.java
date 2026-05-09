package tests.inventory;

import base.BaseClass;
import java.util.List;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class FilterProductsByNameAndPriceTests extends BaseClass {
    @Test
    public void filterProductsByNameDescendingAndPriceLowToHigh() {
        Reporter.log("Step 1: Login as a valid user and navigate to inventory page.", true);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(inventoryPage.isOnInventoryPage(), "User should be on inventory page after login.");

        Reporter.log("Step 2: Apply Name (Z to A) filter using center-click dropdown interaction.", true);
        List<String> namesBeforeSort = inventoryPage.getProductNames();
        inventoryPage.sortByNameDescending();
        List<String> namesAfterNameSort = inventoryPage.getProductNames();

        Reporter.log("Step 3: Verify product names are updated and sorted in descending order.", true);
        Assert.assertTrue(isNameDescending(namesAfterNameSort),
                "Names are not sorted Z to A. Actual order: " + namesAfterNameSort);
        Assert.assertNotEquals(namesAfterNameSort, namesBeforeSort,
                "Product list order should update after applying Name (Z to A).");

        Reporter.log("Step 4: Apply Price (Low to High) filter using center-click dropdown interaction.", true);
        List<Double> pricesBeforeSort = inventoryPage.getProductPrices();
        inventoryPage.sortByPriceLowToHigh();
        List<Double> pricesAfterPriceSort = inventoryPage.getProductPrices();

        Reporter.log("Step 5: Verify product prices are updated and sorted in ascending order.", true);
        Assert.assertTrue(isPriceAscending(pricesAfterPriceSort),
                "Prices are not sorted low to high. Actual order: " + pricesAfterPriceSort);
        Assert.assertNotEquals(pricesAfterPriceSort, pricesBeforeSort,
                "Product list order should update after applying Price (Low to High).");
    }

    private boolean isNameDescending(List<String> names) {
        for (int i = 0; i < names.size() - 1; i++) {
            if (names.get(i).compareTo(names.get(i + 1)) < 0) {
                return false;
            }
        }
        return true;
    }

    private boolean isPriceAscending(List<Double> prices) {
        for (int i = 0; i < prices.size() - 1; i++) {
            if (prices.get(i) > prices.get(i + 1)) {
                return false;
            }
        }
        return true;
    }
}
