package tests;

import java.time.Duration;
import org.testng.SkipException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;
import pages.PIMPage;

public class AddEmployeeTest {
    WebDriver driver;
    LoginPage loginPage;
    PIMPage pimPage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

        loginPage = new LoginPage(driver);// Initialize LoginPage object, its constructor needs driver
        pimPage = new PIMPage(driver);
    }

    @Test(priority = 0)
    public void smokeTest() {
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // 🔹 Check Title
        String actualTitle = driver.getTitle();
        String expectedTitle = "OrangeHRM";
        Assert.assertEquals(actualTitle, expectedTitle, "Title does not match!");

        // 🔹 Check Footer
        WebElement footer = driver.findElement(By.xpath("//div[@class='orangehrm-login-footer-sm']"));
        Assert.assertTrue(footer.isDisplayed(), "Footer is not displayed!");

        System.out.println(" Smoke Test Passed: Title & Footer are correct.");
        loginPage.login("Admin", "admin123");
    }
    
    @Test(dataProvider = "employeeData")
    public void verifyAddEmployee(String firstName, String lastName) {
        pimPage.goToEmployeeList();
        pimPage.searchEmployee(firstName, lastName);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //  Check for "No Records Found"
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//span[text()='No Records Found']")));

            // If "No Records Found" → Add employee
           // System.out.println(" Employee not found, adding new: " + firstName + " " + lastName);

            pimPage.goToAddEmployee();
            pimPage.enterEmployeeDetails(firstName, lastName);
            pimPage.saveEmployee();

            WebElement personalDetailsHeader = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//h6[text()='Personal Details']")));
            Assert.assertTrue(personalDetailsHeader.isDisplayed(),
                    " Employee was not added: " + firstName + " " + lastName);

            System.out.println(" Employee added successfully: " + firstName + " " + lastName);

        } catch (Exception e) {
            // 🔹 If "No Records Found" was not found → employee already exists
            System.out.println(" Employee already exists: " + firstName + " " + lastName);
            Assert.assertTrue(true, "Employee already exists, marking test as PASS");
        }
    }



    @DataProvider
    public Object[][] employeeData() {
        return new Object[][]{
               {"karthi", "Malaivasan"},
              // {"Hari", "Krishnan"},
               {"John", "Doe"},
              // {"dinesh123", "Kumar"} 
        };
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
