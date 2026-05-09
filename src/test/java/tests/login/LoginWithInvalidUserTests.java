package tests.login;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginWithInvalidUserTests extends BaseClass {

    @Test
    public void lockedUserLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }
}
