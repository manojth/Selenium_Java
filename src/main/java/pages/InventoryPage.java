package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class InventoryPage extends BasePage {

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement addBackpackButton;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement hamburgerMenu;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "title")
    private WebElement pageTitle;

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public void addBackpackToCart() {
        jsClick(addBackpackButton);
        // Wait for the badge to show that the item was successfully added
        wait.until(ExpectedConditions.visibilityOf(cartBadge));
    }

    public void goToCart() {
        jsClick(cartIcon);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public String getCartCount() {
        return getText(cartBadge);
    }

    public void openMenu() {
        click(hamburgerMenu);
    }
}
