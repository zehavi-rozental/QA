package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class YourCartPage extends BasePage {

    // איתור כל האלמנטים של המוצרים בעגלה באמצעות ה-className המשותף שלהם
    @FindBy(className = "cart_item")
    private List<WebElement> cartList;

    // איתור כפתור ה-Checkout כדי שנוכל ללחוץ עליו בהמשך
    @FindBy(xpath = "//button[@data-test='checkout']")
    private WebElement checkoutButton;

    public YourCartPage(WebDriver driver) {
        super(driver); // מפעיל את ה-driver ואת ה-PageFactory
    }

    // הפונקציה שמחזירה את מספר המוצרים האמיתי שיש ברשימה של העגלה
    public int list() {
        return cartList.size(); // מחזיר את כמות האיברים ברשימה (גודל הרשימה)
    }

    // פונקציה שלוחצת על כפתור ה-Checkout כדי להתקדם לדף הבא
    public void ChectOutClick() {
        checkoutButton.click();
    }

    public boolean isProductInCart(String productName) {
        // לולאה שעוברת על כל מוצר ומוצר שקיים כרגע בתוך העגלה באתר
        for (WebElement item : cartList) {
            // שליפת הטקסט של שם המוצר מתוך האלמנט הנוכחי בלולאה
            String currentName = item.findElement(By.className("inventory_item_name")).getText();

            // השוואה: האם השם שעל המסך שווה לשם שאנחנו מחפשים?
            if (currentName.equals(productName)) {
                return true; // אם כן, המוצר נמצא והשם זהה!
            }
        }
        return false; // אם הלולאה סיימה ולא מצאה את השם, המוצר לא קיים
    }
}