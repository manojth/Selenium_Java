package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ItemDetailsPage extends BasePage {

    @FindBy(className = "inventory_details_name")
    private WebElement itemName;

    @FindBy(className = "inventory_details_desc")
    private WebElement itemDescription;

    @FindBy(css = "[data-test='inventory-item-price']")
    private WebElement itemPrice;

    @FindBy(css = ".btn_inventory")
    private WebElement addRemoveButton;

    @FindBy(id = "back-to-products")
    private WebElement backToProductsButton;

    public ItemDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String getItemName() {
        return getText(itemName);
    }

    public String getItemPrice() {
        return getText(itemPrice);
    }

    public void clickAddRemoveButton() {
        click(addRemoveButton);
    }

    public void goBackToProducts() {
        click(backToProductsButton);
    }
}
