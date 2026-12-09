package online.opencart_automation.stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.AccountCreatedPage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class AccountCreatedPageSteps {
    WebDriver driver= DriverManager.getInstance().getDriver();//
    AccountCreatedPage accountCreatedPage=new AccountCreatedPage(driver);// la acest driver se face referinta la acelas celule de memorie care se gaseste un singur driver
    @Then("Account Created keyword is visible to user")
    public void keywordIsVisibleToUser() throws InterruptedException {
        Thread.sleep(1000);
        Assertions.assertTrue(accountCreatedPage.isAccountCreatedTitleDisplayed(),"The account created title is displayed");

    }
}

/*
public void keywordIsVisibleToUser(String collectedStringValue) throws InterruptedException {
        Thread.sleep(1000);
boolean theUrlContainsCollectedKeywordFromTheStep =driver.getCurrentUrl().contains(collectedStringValue);
        System.out.println(driver.getCurrentUrl());*/
