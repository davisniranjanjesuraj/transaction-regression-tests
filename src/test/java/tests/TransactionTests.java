package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.TransactionPage;

public class TransactionTests {

    private WebDriver driver;
    private LoginPage loginPage;
    private TransactionPage transactionPage;

    @BeforeClass
    public void setup() {
        // Initialize ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open local login page
        driver.get("file:///C:/Github%20Project/transaction-regression-tests/app/login.html");

        // Initialize page objects
        loginPage = new LoginPage(driver);
        transactionPage = new TransactionPage(driver);

        // Wait for login fields and login
        loginPage.waitForVisibility(By.id("username"), 5);
        loginPage.waitForVisibility(By.id("password"), 5);
        loginPage.waitForVisibility(By.id("login"), 5);

        loginPage.login("admin", "admin123");
        driver.get("file:///C:/Github%20Project/transaction-regression-tests/app/transaction.html");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testPostTransactionSuccess() {
        transactionPage.waitForVisibility(By.id("account"), 5);
        transactionPage.postTransaction("12345", "500");
        String status = transactionPage.getStatus();
        Assert.assertEquals(status, "Success");
    }

    @Test
    public void testReverseTransactionSuccess() {
        transactionPage.waitForVisibility(By.id("account"), 5);
        transactionPage.reverseTransaction("12345", "200");
        String status = transactionPage.getStatus();
        Assert.assertEquals(status, "Success");
    }

    @Test
    public void testInsufficientFunds() {
        transactionPage.waitForVisibility(By.id("account"), 5);
        transactionPage.postTransaction("67890", "1000");
        String status = transactionPage.getStatus();
        Assert.assertEquals(status, "Insufficient Funds");
    }
}
