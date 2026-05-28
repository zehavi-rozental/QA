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





}
