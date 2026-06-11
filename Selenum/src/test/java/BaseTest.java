import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions; // ייבוא חובה כדי שג'אווה תכיר את האופציות

public class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    public void start() {
        // הכנת הדרייבר של כרום לעבודה
        WebDriverManager.chromedriver().setup();

        // 1. הגדרת האופציות של הדפדפן
        ChromeOptions options = new ChromeOptions();

        // 2. פתיחת הדפדפן במצב אנונימי (גלישה בסתר) לפי חומר הלימוד
        options.addArguments("-incognito");

        // 3. חסימת הודעת הסיסמאות המציקה שקפצה לנו בריצות הקודמות
        options.addArguments("--disable-features=PasswordLeakDetection");

        // 4. יצירת הדפדפן והזרקת ה-options לתוכו
        driver = new ChromeDriver(options);

        // הגדלת המסך וכניסה לאתר
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }
}