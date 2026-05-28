package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CompletePage extends BasePage {

    // איתור אלמנט כותרת התודה באמצעות ה-data-test שלו באתר
    @FindBy(xpath = "//h2[@data-test='complete-header']")
    private WebElement thankYouHeader;

    // בנאי שמקבל את הדרייבר ומעביר אותו לקלאס האב BasePage
    public CompletePage(WebDriver driver) {
        super(driver);
    }

    /**
     * פונקציה שמודדת האם כיתוב התודה מופיע בצורה תקינה על המסך.
     * מחזירה true אם הטקסט זהה ל-"Thank you for your order!", ואחרת מחזירה false.
     */
    public boolean isThankYouMessageDisplayed() {
        // שליפת הטקסט שמופיע פיזית בתוך האלמנט באתר
        String actualText = thankYouHeader.getText();

        // בדיקה האם הטקסט שעל המסך שווה בדיוק לכיתוב הצפוי
        if (actualText.equals("Thank you for your order!")) {
            return true;
        }
        return false;
    }
}