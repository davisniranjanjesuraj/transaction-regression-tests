package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransactionPage extends BasePage {

    private By accountField = By.id("account");
    private By amountField = By.id("amount");
    private By postButton = By.id("post");
    private By reverseButton = By.id("reverse");
    private By statusMessage = By.id("status");

    public TransactionPage(WebDriver driver) {
        super(driver);
    }

    // Post a transaction
    public void postTransaction(String account, String amount) {
        type(accountField, account);
        type(amountField, amount);
        click(postButton);
    }

    // Reverse a transaction
    public void reverseTransaction(String account, String amount) {
        type(accountField, account);
        type(amountField, amount);
        click(reverseButton);
    }

    // Get transaction status message
    public String getStatus() {
        return getText(statusMessage);
    }
}
