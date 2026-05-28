package Page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    // זיהוי האלמנטים באמצעות PageFactory
    @FindBy(id = "user-name")
    private WebElement userField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    // קריאה לבנאי של מחלקת הבסיס
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // פונקציית הלוגין
    public void login(String username, String password) {
        userField.sendKeys(username);
        passwordField.sendKeys(password);
        loginButton.click();
    }
}