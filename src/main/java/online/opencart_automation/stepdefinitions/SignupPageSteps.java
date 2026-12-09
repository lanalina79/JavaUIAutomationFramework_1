package online.opencart_automation.stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import online.opencart_automation.managers.DataGeneratorManager;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.SignUpPage;
import org.openqa.selenium.WebDriver;

public class SignupPageSteps {
    WebDriver driver= DriverManager.getInstance().getDriver();
    SignUpPage signUpPage= new SignUpPage(driver);

    @And("Additional signup form populated on Signup Page")
    public void additionalSignupFormPopulatedOnSignupPage() {
        String password = DataGeneratorManager.getRandomPass(10,20);
        String firstName="Lanaaa";
        String lastName="Linaaa";
        String companyName="Lana@Co";
        String zipcode="123457";
        String mobileNumber="62086308208";
        String city="London";
        String address="Norton str3";
        String state="NY";
        String birtDate="10";
        String birthMonth="January";
        String birthYear="1990";
        String country="India";

        signUpPage.chooseGenderRadiobutton();
        signUpPage.completeFinalSignUpForm(password,firstName,lastName,companyName,zipcode,mobileNumber,city,address,state);
        signUpPage.chooseBirthdayDate(birtDate,birthMonth,birthYear);
        signUpPage.chooseCountryFromDropdown(country);

    }

    @When("{string} button is clicked")
    public void buttonIsClicked(String arg0) {
        signUpPage.clickSignUpButton();
    }
}
