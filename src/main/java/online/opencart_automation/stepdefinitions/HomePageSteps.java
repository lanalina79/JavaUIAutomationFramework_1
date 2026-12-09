package online.opencart_automation.stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.HomePage;
import org.openqa.selenium.WebDriver;

public class HomePageSteps {

    WebDriver driver= DriverManager.getInstance().getDriver();//singleton obtinem instanta adresa de memorie unde se pastreaza driver singleton
    HomePage homePage = new HomePage(driver); //constructor cu parametru driver

    @Given("the HomePage is accessed")
    public void theHomePageIsAccessed() {// cu ajut acest metodei se cereeaza instanta clase Dr man, se initializaea driver, care formeaza elementele Home page, dupa asta, se aplica driver.get
        driver.get("https://automationexercise.com/");//o sa fie creeaza instanta clase Dr Man, sa fie intilizat drivetr, => construim elemnte Home pAge  instanta de
        // Write code here that turns the phrase above into concrete actions
    }


    @And("user navigates to SignupLogin page")
    public void userNavigatesToSignupPage() {
        homePage.navigateToSignUpLoginPage();

    }
}
