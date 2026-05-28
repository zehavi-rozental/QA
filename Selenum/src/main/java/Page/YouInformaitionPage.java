package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class YouInformaitionPage extends BasePage {

    // איתור שדה טקסט לשם פרטי
    @FindBy(xpath = "//input[@data-test='firstName']")
    private WebElement firstNameInput;

    // איתור שדה טקסט לשם משפחה
    @FindBy(xpath = "//input[@data-test='lastName']")
    private WebElement lastNameInput;

    // איתור שדה טקסט למיקוד / 3 ספרות (Postal Code)
    @FindBy(xpath = "//input[@data-test='postalCode']")
    private WebElement postalCodeInput;

    // איתור כפתור ה-Continue למעבר לדף הבא
    @FindBy(xpath = "//input[@data-test='continue']")
    private WebElement continueButton;

    // בנאי של המחלקה שמקבל את הדרייבר ומעביר אותו לאבא (BasePage)
    public YouInformaitionPage(WebDriver driver) {
        super(driver);
    }

    /**
     * פונקציה שמקבלת שם פרטי, שם משפחה ומיקוד, ומכניסה את הערכים לשדות באתר
     */
    public void informaition(String firstName, String lastName, String postalCode) {
        firstNameInput.sendKeys(firstName); // הזנת שם פרטי
        lastNameInput.sendKeys(lastName);   // הזנת שם משפחה
        postalCodeInput.sendKeys(postalCode); // הזנת המיקוד / 3 ספרות
    }

    /**
     * פונקציה שלוחצת על כפתור ה-Continue כדי להתקדם לדף סיכום ההזמנה
     */
    public void clickContinue() {
        continueButton.click();
    }
}