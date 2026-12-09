package online.opencart_automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class BrowserUtils {

    public static void acceptConsent(WebDriver driver) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement consentButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space()='Consent']")
                )
        );

        consentButton.click();
    }



    public static void removeAds(WebDriver driver){
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll(\"iframe[id^='aswift'], iframe[title='Advertisement'], div[id^='aswift'][id$='_host'], ins.adsbygoogle, div.fc-dialog-overlay\").forEach(e => e.remove());"
        );
    }


    public static void safeClick(WebDriver driver, By locator)
    {
        WebElement element=driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        removeAds(driver);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", element);
    }


}
