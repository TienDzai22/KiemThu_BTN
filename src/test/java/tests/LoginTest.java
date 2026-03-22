package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginSuccess() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "Admin123");

        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isLoggedIn());
    }

    @Test
    public void testLogout() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "Admin123");

        HomePage home = new HomePage(driver);
        home.logout();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }
}