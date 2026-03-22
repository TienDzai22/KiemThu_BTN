package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.AppointmentPage;
import pages.LoginPage;

public class AppointmentTest extends BaseTest {

    @Test
    public void testAppointment() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "Admin123");

        AppointmentPage appt = new AppointmentPage(driver);
        appt.openAppointment();
    }
}