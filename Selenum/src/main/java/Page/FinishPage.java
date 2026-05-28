package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FinishPage extends BasePage {

    // איתור כפתור ה-Finish באמצעות ה-data-test שלו
    @FindBy(xpath = "//button[@data-test='finish']")
    private WebElement finishButton;

    // בנאי שמקבל את הדרייבר ומעביר אותו לקלאס האב BasePage
    public FinishPage(WebDriver driver) {
        super(driver);
    }

    /**
     * פונקציה שלוחצת על כפתור ה-Finish כדי לסיים את הרכישה באתר
     */
    public void clickFinish() {
        finishButton.click();
    }
}