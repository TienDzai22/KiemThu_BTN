package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By logoutBtn = By.linkText("Logout");

    public void logout() {
        driver.findElement(logoutBtn).click();
    }

    public boolean isLoggedIn() {
        return driver.getCurrentUrl().contains("home");
    }
}