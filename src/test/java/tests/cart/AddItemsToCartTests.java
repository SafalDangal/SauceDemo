package tests.cart;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

public class AddItemsToCartTests extends BaseClass {

    @Test
    public void addItemsToCartTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        String item1 = "Sauce Labs Backpack";
        String item2 = "Sauce Labs Bike Light";

        inventoryPage.addItemToCartByName(item1);
        inventoryPage.addItemToCartByName(item2);

        Assert.assertEquals(inventoryPage.getCartItemCount(), 2);

        inventoryPage.openCart();
        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(cartPage.isItemPresentInCart(item1));
        Assert.assertTrue(cartPage.isItemPresentInCart(item2));
    }
}
