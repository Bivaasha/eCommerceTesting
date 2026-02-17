package stepdefinitions;

import config.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.EcommercePages;

import static utils.Constants.AUTOMATION_EXERCISE;

public class eCommerce {

    WebDriver driver= DriverFactory.getDriver();
    EcommercePages ecommercePages= new EcommercePages(driver);

    @Given("I am on the landing page")
    public void I_am_on_the_landing_page(){
        Assert.assertTrue(driver.getTitle().contains(AUTOMATION_EXERCISE));
    }
    @Then("User clicks on login button")
    public void user_clicks_on_login_button() {
        EcommercePages.clickLoginButton();


    }
    @Then("User enters email & password")
    public void user_enters_email_password() {
        EcommercePages.enterEmail("bivaruhy33@gmail.com");
        EcommercePages.enterPassword("1234");
    }
    @Then("User clicks login")
    public void user_clicks_login() {
        EcommercePages.clickLoginButtonInLoginPage();
    }
    @Then("User validates if login is successful")
    public void user_validates_if_login_is_successful() {
        Assert.assertTrue(EcommercePages.checkLoginSuccess());
    }
    @Then("User performs validation on the home page")
    public void user_performs_validation_on_the_home_page() {
        EcommercePages.automationTextValidation();

    }
    @When("User clicks on Products")
    public void user_clicks_on_products() {
        EcommercePages.clickProductsButton();
    }
    @Then("User performs the validation on product listing page")
    public void user_performs_the_validation_on_product_listing_page() {
        EcommercePages.performValidationOnProductListingPage();
    }
    @Then("User clicks on View Product")
    public void user_clicks_on_view_product() {
        EcommercePages.clickViewProductButton();
    }
    @Then("User performs validation on Product description page")
    public void user_performs_validation_on_product_description_page() {
        EcommercePages.performValidationOnPdp();
    }
    @Then("User clicks on add to cart")
    public void user_clicks_on_add_to_cart() {
        EcommercePages.addToCart();
    }
    //@Then("User validates the popup")
    //public void user_validates_the_popup() {
    //    EcommercePages.setPopUpValidation();
    //}
    //@When("User will clicks on view cart")
    //public void user_will_clicks_on_view_cart() {
    //    EcommercePages.popupViewCartButton();
    //}
    @Then("User performs validation on the cart page")
    public void user_performs_validation_on_the_cart_page() {
        EcommercePages.performValidationOnCart();
    }
    @When("User clicks on Proceed to checkout")
    public void user_clicks_on_proceed_to_checkout() {
        EcommercePages.clickProceedToCheckout();
    }
    @Then("User performs validation on checkout page")
    public void user_performs_validation_on_checkout_page() {
        EcommercePages.validatesCheckoutPage();
    }
    @When("User clicks on Place Order")
    public void user_clicks_on_place_order() {
        EcommercePages.placeOrder();
    }
    @Then("User enters the payment details page")
    public void user_enters_the_payment_details_page() {
        EcommercePages.paymentDetails();
    }
    @Then("User clicks on Pay and Confirm Button")
    public void user_clicks_on_pay_and_confirm_button() {
        EcommercePages.clickPayAndConfirmButton();
    }
    @Then("User performs validation on the Congratulations page")
    public void user_performs_validation_on_the_congratulations_page() {
        EcommercePages.validateCongratulationsText();
    }

}
