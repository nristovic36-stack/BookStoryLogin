package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PracticePage {
    WebDriver driver;
    WebDriverWait wait;

    public PracticePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Test Login Page")
    public WebElement testLoginPageButton;

    public void clickOnTestLoginPageButton() {
        wait.until(ExpectedConditions.elementToBeClickable(testLoginPageButton)).click();
    }
}
