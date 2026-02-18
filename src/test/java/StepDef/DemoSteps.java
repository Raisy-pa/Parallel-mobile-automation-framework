package StepDef;

import Pages.HomePage;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.*;
import utils.StepLogger;
import base.DriverManager;

public class DemoSteps {

    private AppiumDriver driver;
    private HomePage home;

    @Given("app is launched")
    public void app_launched() {

        driver = DriverManager.getDriver();   // ✅ driver ready now
        home = new HomePage(driver);           // ✅ create page now

        StepLogger.log("App is launched", driver);
    }

    @When("user taps Accessibility")
    public void tap_accessibility() {
        home.tapAccessibility();
        StepLogger.log("User taps Accessibility", driver);
    }

    @Then("Click on the Login")
    public void clickOnTheLogin() {
        home.clickOnLogin();
        StepLogger.log("Click on login", driver);
    }

    @Then("username and password as {string} and {int} and login")
    public void usernameAndPasswordAsAnd(String username, int password) {

        home.enterUsername(username);
        home.enterPassword(String.valueOf(password));
        StepLogger.log("Enter username and Password", driver);
        home.clickLogin();
    }

    @Then("Click on the product")
    public void clickOnTheProduct() {
        home.clickProduct();
        StepLogger.log("Click the product", driver);
    }

    @Then("Add the product into cart")
    public void addTheProductIntoCart() {
        home.addTheProduct();
        StepLogger.log("Add product in to the cart", driver);
    }

    @Then("Verify the added product")
    public void verifyTheAddedProduct() {
        home.verifyTheCart();
        StepLogger.log("Verify the added product", driver);
    }
}
