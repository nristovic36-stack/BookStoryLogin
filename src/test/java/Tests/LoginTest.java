package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.PracticePage;
import Pages.ProfilePage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    public HomePage homePage;
    public PracticePage practicePage;
    public LoginPage loginPage;
    public ProfilePage profilePage;

    @BeforeMethod
    public void pageSetUp() {
        driver.get("https://practicetestautomation.com");
        homePage = new HomePage(driver);
        practicePage = new PracticePage(driver);
        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);

        homePage.clickOnPracticeButton();
        practicePage.clickOnTestLoginPageButton();
    }

    @Test(priority = 1)
    public void userCanLogIn() {
        loginPage.inputUsername("student");
        loginPage.inputPassword("Password123");
        loginPage.clickOnSubmitButton();

        Assert.assertEquals(driver.getCurrentUrl(), "https://practicetestautomation.com");
        Assert.assertEquals(profilePage.getTitleText(), "Logged In Successfully");
        Assert.assertTrue(profilePage.logOutButton.isDisplayed());
    }


    @Test(priority = 2)
    public void userCannotLogInWithInvalidUsername() {
        loginPage.inputUsername("incorrectUser");
        loginPage.inputPassword("Password123");
        loginPage.clickOnSubmitButton();

        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
        Assert.assertEquals(loginPage.getErrorMessageText(), "Your username is invalid!");
    }

    @Test(priority = 3)
    public void userCannotLogInWithInvalidPassword() {
        loginPage.inputUsername("student");
        loginPage.inputPassword("incorrectPassword");
        loginPage.clickOnSubmitButton();

        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
        Assert.assertEquals(loginPage.getErrorMessageText(), "Your password is invalid!");
    }
}
