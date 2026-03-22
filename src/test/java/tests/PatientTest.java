package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PatientPage;

public class PatientTest extends BaseTest {

    @Test
    public void testRegisterPatient() {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "Admin123");

        PatientPage patient = new PatientPage(driver);
        patient.registerPatient("Phan", "Hoang");
    }
}