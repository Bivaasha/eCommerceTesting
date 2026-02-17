package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ElementUtils {
    private WebDriver driver;
    private WebDriverWait webDriverWait;

    public ElementUtils(WebDriver driver){
        this.driver= driver;
        this.webDriverWait= new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public WebElement waitForElementClickable(By locator){
        return webDriverWait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForElementVisible(By locator){
        return webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

   // public void click(By locator){
    //    waitForElementClickable(locator).click();
   // }
   public void click(By locator){
       WebElement element = waitForElementClickable(locator);

       ((JavascriptExecutor) driver)
               .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

       ((JavascriptExecutor) driver)
               .executeScript("arguments[0].click();", element);
   }
    public void type(By locator, String text){
        WebElement element= waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }
    public boolean isDisplayed(By locator){
        return waitForElementVisible(locator).isDisplayed();
    }
}
