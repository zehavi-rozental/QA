package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage extends BasePage {

    public ProductPage(WebDriver driver) {
        super(driver);

    }
    @FindBy(xpath = "//span[@data-test='shopping-cart-badge']")
    private WebElement countnumber;
   @FindBy(xpath = "//a[@data-test='shopping-cart-link']")
    private WebElement cartLink;



    public void selectProduct(String ProductName){
        String ProdectForId=ProductName.toLowerCase().replaceAll(" ","-");
        String ProdectId="add-to-cart-"+ProdectForId;
        driver.findElement(By.id(ProdectId)).click();
    }

    public int NumberOnCard(){
        return Integer.parseInt(countnumber.getText());
    }
    public void cartclick(){
       cartLink.click();
   }
    // 1. איתור תיבת המיון (Dropdown) בדף המוצרים באמצעות ה-class שלהם באתר
    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    // 2. איתור כל אלמנטי המחירים של המוצרים שמופיעים כרגע על המסך
    @FindBy(className = "inventory_item_price")
    private java.util.List<WebElement> productPrices;

    /**
     * פונקציה שמבצעת מיון של המוצרים לפי האפשרות שנבחרה בתיבה
     * @param optionText - הטקסט המדויק של האופציה (למשל: "Price (low to high)")
     */
    public void selectSortOption(String optionText) {
        // שימוש במחלקה המובנית של סלניום (Select) כדי ללחוץ על האופציה לפי הטקסט שלה
        org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(sortDropdown);
        select.selectByVisibleText(optionText);
    }

    /**
     * פונקציה שמביאה את כל המחירים שמופיעים כרגע באתר כרשימה של מספרים (Double)
     */
    public java.util.List<Double> getAllPrices() {
        java.util.List<Double> prices = new java.util.ArrayList<>();

        // לולאה שעוברת על כל אלמנט מחיר שמצאנו באתר
        for (WebElement priceElement : productPrices) {
            // לוקחים את הטקסט (למשל "$7.99"), מורידים את סימן הדולר $ וממירים אותו למספר עשרוני
            String priceText = priceElement.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }




}
