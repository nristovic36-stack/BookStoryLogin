package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static Base.BaseTest.driver;

public class LoggedInPage {

    public LoggedInPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "post-title")
    public WebElement message;

    @FindBy(linkText = "Log out")
    public WebElement logOutButton;

    public void clickOnLogOutButton() {
        logOutButton.click();
    }
}
