package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class VitalsPage {

    WebDriver driver;

    public VitalsPage(WebDriver driver) {
        this.driver = driver;
    }

    By vitalsBtn = By.id("referenceapplication-vitals-referenceapplication-vitals-extension");

    public void captureVitals() {
        driver.findElement(vitalsBtn).click();
    }
}