package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PIMPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // 🔹 Locators
    private By pimSidebar = By.xpath("//span[text()='PIM']");   // Sidebar PIM
    private By addEmployeeLink = By.xpath("//a[text()='Add Employee']");
    private By employeeListLink = By.xpath("//a[text()='Employee List']");
    private By firstNameField = By.name("firstName");
    private By lastNameField = By.name("lastName");
    private By saveButton = By.xpath("//button[@type='submit']");
    private By searchNameField = By.xpath("//input[@placeholder='Type for hints...']");
    private By searchButton = By.xpath("//button[@type='submit']");
    private String employeeResultXpath = "//div[@role='table']//div[text()='%s %s']";

    // 🔹 Constructor
    public PIMPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // 🔹 Navigate to PIM sidebar first
    private void openPIM() {
        WebElement pimMenu = wait.until(ExpectedConditions.elementToBeClickable(pimSidebar));
        pimMenu.click();
    }

    // 🔹 Navigate to Add Employee Page
    public void goToAddEmployee() {
        openPIM(); // ensure sidebar PIM is clicked
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeLink)).click();
    }

    // 🔹 Navigate to Employee List
    public void goToEmployeeList() {
        openPIM(); // ensure sidebar PIM is clicked
        wait.until(ExpectedConditions.elementToBeClickable(employeeListLink)).click();
    }

    // 🔹 Enter employee details
    public void enterEmployeeDetails(String firstName, String lastName) {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    // 🔹 Save Employee
    public void saveEmployee() {
        driver.findElement(saveButton).click();
    }
 // 🔹 Search Employee
    public void searchEmployee(String firstName, String lastName) {
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(searchNameField));
        nameField.clear();
        nameField.sendKeys(firstName + " " + lastName);
        driver.findElement(searchButton).click();
    }


    // 🔹 Check if employee already exists
    public boolean isEmployeePresent(String firstName, String lastName) {
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(searchNameField));
        nameField.clear();
        nameField.sendKeys(firstName + " " + lastName);

        driver.findElement(searchButton).click();

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(String.format(employeeResultXpath, firstName, lastName))
            ));
            return true; // Found
        } catch (Exception e) {
            return false; // Not found
        }
    }
}
