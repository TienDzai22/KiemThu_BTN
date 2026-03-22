package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.VitalsPage;

public class VitalsTest extends BaseTest {

    @Test
    public void testVitals() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "Admin123");

        VitalsPage vitals = new VitalsPage(driver);
        vitals.captureVitals();
    }
}