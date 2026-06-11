import Page.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

public class ProductTest extends BaseTest {

    @Test
    public void checkNumberOnCart() {
        // ==========================================
        // שלב 1: התחברות לאתר (דף ה-Login)
        // ==========================================
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // ==========================================
        // שלב 2: בחירת מוצרים (דף ה-Products)
        // ==========================================
        ProductPage productPage = new ProductPage(driver);

        // הוספת שלושה מוצרים ספציפיים לעגלת הקניות
        productPage.selectProduct("Test.allTheThings() T-Shirt (Red)");
        productPage.selectProduct("Sauce Labs Bike Light");
        productPage.selectProduct("Sauce Labs Bolt T-Shirt");

        // בדיקה שהמספר שמופיע על האייקון של העגלה למעלה שווה ל-3
        int countProdect = productPage.NumberOnCard();
        Assertions.assertEquals(3, countProdect);

        // לחיצה על אייקון העגלה כדי לעבור לדף העגלה
        productPage.cartclick();

        // ==========================================
        // שלב 3: בדיקות בתוך העגלה (דף YourCartPage)
        // ==========================================
        // 1. יצירת מופע של דף העגלה והעברת הדרייבר אליו
        YourCartPage listCard = new YourCartPage(driver);

        // 2. בדיקה שכמות המוצרים שקיימים פיזית ברשימת העגלה היא 3
        int numberOfList = listCard.list();
        Assertions.assertEquals(3, numberOfList);

        // 3. בדיקה באמצעות Assert ששמות שלושת המוצרים ששלחת אכן קיימים פיזית בתוך העגלה
        Assertions.assertTrue(listCard.isProductInCart("Test.allTheThings() T-Shirt (Red)"));
        Assertions.assertTrue(listCard.isProductInCart("Sauce Labs Bike Light"));
        Assertions.assertTrue(listCard.isProductInCart("Sauce Labs Bolt T-Shirt"));

        // 4. לחיצה על כפתור ה-Checkout כדי לעבור לדף הזנת הפרטים
        listCard.ChectOutClick();

        // ==========================================
        // שלב 4: הזנת פרטי משתמש (דף YouInformaitionPage)
        // ==========================================
        // 1. יצירת מופע של דף הזנת הפרטים והעברת הדרייבר אליו
        YouInformaitionPage yourInformation = new YouInformaitionPage(driver);

        // 2. הפעלת הפונקציה שמזינה את הערכים: שם פרטי, שם משפחה ומיקוד (3 ספרות)
        yourInformation.informaition("chani", "mesh", "123");

        // 3. לחיצה על כפתור ה-Continue כדי לעבור לדף סיכום הרכישה
        yourInformation.clickContinue();

        // ==========================================
        // שלב 5: סיכום ואישור סופי (דף FinishPage)
        // ==========================================
        // 1. יצירת מופע של דף סיכום הרכישה והעברת הדרייבר אליו
        FinishPage finishPage = new FinishPage(driver);

        // 2. לחיצה פיזית על כפתור ה-Finish באתר כדי לבצע את הרכישה
        finishPage.clickFinish();

        // ==========================================
        // שלב 6: דף סיום והצלחה (דף CompletePage)
        // ==========================================
        // 1. יצירת מופע של דף סיום ההזמנה והעברת הדרייבר אליו
        CompletePage completePage = new CompletePage(driver);

        // 2. בדיקה סופית באמצעות Assert שכיתוב התודה המדויק מופיע על המסך
        Assertions.assertTrue(completePage.isThankYouMessageDisplayed());
    }
    @Test
    public void checkProductSortingByPrice() {
        // 1. התחברות לאתר עם משתמש סטנדרטי
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // 2. יצירת מופע של דף המוצרים ובחירה באופציית המיון מהמחיר הנמוך לגבוה
        ProductPage productPage = new ProductPage(driver);
        productPage.selectSortOption("Price (low to high)");

        // 3. איסוף רשימת המחירים האמיתיים מהאתר לאחר שהתבצע המיון
        java.util.List<Double> pricesFromSite = productPage.getAllPrices();

        // 4. לולאה שרצה על כל המחירים ובודקת שהסדר אכן עולה
        for (int i = 0; i < pricesFromSite.size() - 1; i++) {
            double currentPrice = pricesFromSite.get(i);   // המחיר הנוכחי
            double nextPrice = pricesFromSite.get(i + 1);  // המחיר הבא בתור

            // ה-Assert מוודא שהמחיר הנוכחי קטן או שווה למחיר שאחריו
            Assertions.assertTrue(currentPrice <= nextPrice,
                    "המיון נכשל! המחיר " + currentPrice + " מופיע לפני המחיר " + nextPrice);
        }

        // הדפסה ליומן הריצה כדי שתוכלי לראות שהכל עבר בהצלחה
        System.out.println("טסט המיון עבר בהצלחה! המחירים מסודרים בסדר עולה: " + pricesFromSite);
    }
}