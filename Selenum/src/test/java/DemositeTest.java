import Page.LoginPage;
import org.junit.jupiter.api.Test;

public class DemositeTest extends BaseTest {

    @Test
    public void testFullWorkflow() {
        // יצירת מופע של דף הלוגין והעברת הדרייבר שנוצר ב-BaseTest
        LoginPage loginPage = new LoginPage(driver);

        // ביצוע הלוגין
        loginPage.login("standard_user", "secret_sauce");

        // כאן יבוא המשך הטסט (מעבר לדף המוצרים)
    }
}