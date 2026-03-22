package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PatientPage {

    WebDriver driver;

    public PatientPage(WebDriver driver) {
        this.driver = driver;
    }

    By registerBtn = By.id("referenceapplication-registrationapp-registerPatient-homepageLink-referenceapplication-registrationapp-registerPatient-homepageLink-extension");
    By givenName = By.name("givenName");
    By familyName = By.name("familyName");
    By nextBtn = By.id("next-button");
    By confirmBtn = By.id("submit");

    public void registerPatient(String first, String last) {
        driver.findElement(registerBtn).click();
        driver.findElement(givenName).sendKeys(first);
        driver.findElement(familyName).sendKeys(last);
        driver.findElement(nextBtn).click();
        driver.findElement(confirmBtn).click();
    }
}