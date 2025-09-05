package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    // Locators
    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.xpath("//button[contains(@class,\"oxd-button\")]");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void setUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void setPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void login(String username, String password) {
        setUsername(username);
        setPassword(password);
        clickLogin();
    }
}


















//
//
//Why is this professional?
//
//✅ Encapsulation → Locators + actions are wrapped inside this class.
//
//✅ Reusability → Tests call login() directly, without repeating steps.
//
//✅ Maintainability → If login button changes, you update only here.
//
//✅ Readability → Tests look like English sentences.