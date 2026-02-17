package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.ElementUtils;

public class EcommercePages {
    private WebDriver driver;
    private static ElementUtils elementUtils;

    public EcommercePages(WebDriver driver){
        this.driver=driver;
        elementUtils= new ElementUtils(driver);
    }
    private static By loginlink= By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a");
    private static By emailTextBox= By.xpath("(//input[@name=\"email\"])[1]");
    private static By passTextBox= By.xpath("//input[@name=\"password\"]");
    private static By loginButton= By.xpath("//button[@data-qa=\"login-button\"]");
    private static By deleteAccountButton= By.xpath("//a[text()=' Delete Account']");
    private static By automationText= By.xpath("//span[text()= 'Automation']");
    private static By featuresItems = By.xpath("//h2[text()= 'Features Items']");
    private static By productsLink= By.xpath("//a[text()= ' Products']");
    private static By searchTextBox= By.xpath("//input[@name='search']");
    private static By searchButton= By.xpath("//i[@class='fa fa-search']");
    private static By searchTextHeader= By.xpath("//h2[text()='Searched Products']");
    private static By viewProductButton= By.xpath("(//a[text()='View Product'])[1]");
    private static By priceSymbolOnPDP = By.xpath("//span[contains(text(),'Rs')]");
    private static By productQuantity = By.xpath("//input[@name='quantity']");
    private static By addToCartButton= By.xpath("//i[@class='fa fa-shopping-cart']");
    private static By popupViewCartButton= By.xpath("//u[text()='View Cart']");
   // private static By popUpValidation= By.xpath("//div[@class='modal-content']//p[contains(text(),'added to cart')]");
    private static By validateCrossButton= By.xpath("//i[@class='fa fa-times']");
    private static By proceedToCheckoutButton = By.xpath("//a[@class='btn btn-default check_out']");
    private static By validatesAddressOnCheckout = By.xpath("//h2[text()='Address Details']");
    private static By placeOrderButton = By.xpath("//a[text()='Place Order']");
    private static By nameOnCard= By.xpath("//input[@class='form-control']");
    private static By cardNumber= By.xpath("//input[@name='card_number']");
    private static By cvc= By.xpath("//input[@name='cvc']");
    private static By expiryMonth= By.xpath("//input[@name='expiry_month']");
    private static By expiryYear= By.xpath("//input[@name='expiry_year']");
    private static By payAndConfirmOrder= By.xpath("//button[@id='submit']");
    private static By congratulationsText= By.xpath("//p[text()='Congratulations! Your order has been confirmed!']");

    public static void clickLoginButton(){
        System.out.println("InsideTheLoginPage");
        elementUtils.click(loginlink);
    }
    public static void enterEmail(String email){
        elementUtils.type(emailTextBox, email );
    }
    public static void enterPassword(String password){
        elementUtils.type(passTextBox, password);
    }
    public static void clickLoginButtonInLoginPage(){
        elementUtils.click(loginButton);
    }
    public static boolean checkLoginSuccess(){
        return elementUtils.isDisplayed(deleteAccountButton);
    }
    public static void automationTextValidation(){
        Assert.assertTrue(elementUtils.isDisplayed(automationText));
        Assert.assertTrue(elementUtils.isDisplayed(featuresItems));

    }
    public static void clickProductsButton(){
        elementUtils.click(productsLink);
    }
    public static void performValidationOnProductListingPage(){
        elementUtils.type(searchTextBox, "Men");
        elementUtils.click(searchButton);
        Assert.assertTrue(elementUtils.isDisplayed(searchTextHeader));
    }
    public static void clickViewProductButton(){
        elementUtils.click(viewProductButton);
    }
    public static void performValidationOnPdp(){
        Assert.assertTrue(elementUtils.isDisplayed(priceSymbolOnPDP));
        elementUtils.type(productQuantity, "4");
    }
    public static void addToCart(){
        elementUtils.click(addToCartButton);
    }
    //public static void setPopUpValidation(){
    //    Assert.assertTrue(elementUtils.isDisplayed(popUpValidation));
    //}
   // public static void setPopUpValidation(){
    //    WebElement popup = elementUtils.waitForElementVisible(popUpValidation);
     //   String text = popup.getText();
     //   System.out.println("Popup Text: " + text);
     //   Assert.assertTrue(text.contains("added to cart"));
    //}
   // public static void popupViewCartButton(){
    //    elementUtils.click(popupViewCartButton);
    //}
    public static void performValidationOnCart(){
        Assert.assertTrue(elementUtils.isDisplayed(validateCrossButton));
    }
    public static void clickProceedToCheckout(){
        elementUtils.click(proceedToCheckoutButton);
    }
    public static void validatesCheckoutPage(){
        Assert.assertTrue(elementUtils.isDisplayed(validatesAddressOnCheckout));
    }
    public static void placeOrder(){
        elementUtils.click(placeOrderButton);
    }
    public static void paymentDetails(){
        elementUtils.type(nameOnCard, "Bivasha");
        elementUtils.type(cardNumber, "1234123412341234");
        elementUtils.type(cvc,"123");
        elementUtils.type(expiryMonth,"02");
        elementUtils.type(expiryYear,"2050");
    }
    public static void clickPayAndConfirmButton(){
        elementUtils.click(payAndConfirmOrder);
    }
    public static void validateCongratulationsText(){
        Assert.assertTrue(elementUtils.isDisplayed(congratulationsText));
    }
}
