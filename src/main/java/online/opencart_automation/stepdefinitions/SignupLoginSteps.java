package online.opencart_automation.stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import online.opencart_automation.managers.DataGeneratorManager;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.SignUpLoginPage;
import org.openqa.selenium.WebDriver;

public class SignupLoginSteps {
    WebDriver driver= DriverManager.getInstance().getDriver();
    SignUpLoginPage signUpLoginPage=new SignUpLoginPage(driver);


    @And("Signup form populated with valid data")
    public void signupFormPopulatedWithValidData() {
        String username = DataGeneratorManager.getRandomUsername();
        String email = DataGeneratorManager.getRandomEmail();
        signUpLoginPage.CompleteInitialDataSignUp(username,email);
    }
}
