import Page.LoginPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class LoginTest extends BaseTest {

    // ---------------------------------------------------------------------------
    // דרך 1: שימוש ב-ValueSource - העברת ערך בודד (רק שם המשתמש משתנה)
    // ---------------------------------------------------------------------------
    @ParameterizedTest(name = "בדיקת לוגין דרך ערך בודד - משתמש: {0}")
    @ValueSource(strings = {"standard_user", "locked_out_user", "error_user"})
    public void loginWithValueSource(String username) {
        LoginPage loginPage = new LoginPage(driver);

        // התחברות עם שם המשתמש המשתנה והסיסמה הקבועה
        loginPage.login(username, "secret_sauce");

        // הדפסה לצורך מעקב במערכת
        System.out.println("טסט עם ValueSource מריץ כעת את המשתמש: " + username);
    }

    // ---------------------------------------------------------------------------
    // דרך 2: שימוש ב-CsvSource - העברת מספר פרמטרים (שם משתמש וסיסמה מתוך הקוד)
    // ---------------------------------------------------------------------------
    @ParameterizedTest(name = "בדיקת לוגין דרך קוד CSV - אינדקס: {index}")
    @CsvSource({
            "standard_user, secret_sauce",
            "standard_user, wrong_password",
            "locked_out_user, secret_sauce"
    })
    public void loginWithCsvSource(String username, String password) {
        LoginPage loginPage = new LoginPage(driver);

        // ניסיון התחברות עם צמדי הערכים שהגדרנו למעלה
        loginPage.login(username, password);

        System.out.println("טסט עם CsvSource מריץ: " + username + " | " + password);
    }

    // ---------------------------------------------------------------------------
    // דרך 3: שימוש ב-CsvFileSource - קריאת נתונים מתוך קובץ האקסל/CSV החיצוני
    // ---------------------------------------------------------------------------
    @ParameterizedTest(name = "בדיקת לוגין מקובץ חיצוני - ריצה מספר: {index}")
    // נתיב יחסי לקובץ שנמצא בתוך תיקיית resources, ודילוג על שורת הכותרת הראשונה
    @CsvFileSource(resources = "/testData.csv", numLinesToSkip = 1)
    public void loginWithCsvFile(String username, String password, String expectedUrl) {
        LoginPage loginPage = new LoginPage(driver);

        // ביצוע הלוגין עם הנתונים שנשלפו מהשורה הנוכחית בקובץ
        loginPage.login(username, password);

        // בדיקת ה-Assert המבוקשת: האם הגענו ל-URL הנכון בהתאם לסט הנתונים?
        String actualUrl = driver.getCurrentUrl();
        Assertions.assertEquals(expectedUrl, actualUrl, "הלוגין נכשל עבור המשתמש: " + username);

        System.out.println("טסט מקובץ CSV עבר בהצלחה עבור: " + username);
    }
}