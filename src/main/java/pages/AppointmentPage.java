package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AppointmentPage {

    WebDriver driver;

    public AppointmentPage(WebDriver driver) {
        this.driver = driver;
    }

    By appointmentBtn = By.id("appointmentschedulingui-homeAppLink-appointmentschedulingui-homeAppLink-extension");

    public void openAppointment() {
        driver.findElement(appointmentBtn).click();
    }
}