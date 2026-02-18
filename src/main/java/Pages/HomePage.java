package Pages;

import base.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    private AppiumDriver driver;

    public HomePage(AppiumDriver driver) {
        this.driver = driver;                      // ✅ use passed driver
        PageFactory.initElements(driver, this);    // ✅ initialize elements
    }

    @FindBy(xpath = "//android.view.ViewGroup[@content-desc='open menu']")
    private WebElement accessibility;

    @FindBy(xpath = "//android.widget.TextView[@text='Log In']")
    private WebElement login;

    @FindBy(xpath = "//android.widget.EditText[@content-desc='Username input field']")
    private WebElement usernamevalue;

    @FindBy(xpath = "//android.widget.EditText[@content-desc='Password input field']")
    private WebElement pwdValue;

    @FindBy(xpath = "//android.view.ViewGroup[@content-desc='Login button']")
    private WebElement loginclick;

    @FindBy(xpath = "//android.widget.TextView[@content-desc='store item text' and @text='Sauce Labs Backpack']")
    private WebElement clickOnTheProduct;

    @FindBy(xpath = "//android.widget.TextView[@text='Add To Cart']")
    private WebElement addToCart;

    @FindBy(xpath = "(//android.widget.TextView[@text='1'])[1]")
    private WebElement verifyCart;

    // ---------- ACTION METHODS ------------

    public void tapAccessibility() {
        accessibility.click();
    }

    public void clickOnLogin() {
        login.click();
    }

    public void enterUsername(String username) {
        usernamevalue.sendKeys(username);
    }

    public void enterPassword(String password) {
        pwdValue.sendKeys(password);
    }

    public void clickLogin() {
        loginclick.click();
    }

    public void clickProduct() {
        clickOnTheProduct.click();
    }

    public void addTheProduct() {
        addToCart.click();
    }

    public boolean verifyTheCart() {
        return verifyCart.isDisplayed();
    }
}
