package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class LoginPage extends BasePage {
    @FindBy(css = "a[data-testid='navbar-login']")
    WebElement loginIcon;
    @FindBy(css = "input[data-testid='username-textbox']")
    WebElement emailInput;
    @FindBy(css = "input[data-testid='password-textbox']")
    WebElement passwordInput;
    @FindBy(css = "button[data-testid='login-button']")
    WebElement submitLogin;
    @FindBy(css = "a[data-testid='navbar-logout']")
    WebElement expectedHomePage;
    @FindBy(className = "error")
    WebElement errorMessage;

    SoftAssert softAssert=new SoftAssert();

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void checkLoginPage() {
        elementToBeClickable(loginIcon);
        boolean actual = emailInput.isDisplayed();
        softAssert.assertEquals(actual, true);
        softAssert.assertAll();

    }


    public void enterUsername(String email) {
    sendText(emailInput,email);
    }

    public void enterPassword(String pass) throws InterruptedException {
        Thread.sleep(2000);
        sendText(passwordInput,pass);
    }

    public void clickLogin() {
        elementToBeClickable(submitLogin);
    }

    public void checkHomePage() {
        boolean home = expectedHomePage.isDisplayed();
        softAssert.assertEquals(home,true);
        softAssert.assertAll();
    }

    public void messageShouldBeAppear() {
        boolean actualMessage = errorMessage.isDisplayed();
        String actualMessageText=getTextByElement(errorMessage);
        softAssert.assertEquals(actualMessage,true);
        softAssert.assertEquals(actualMessageText,"Invalid username or password");
        softAssert.assertAll();
    }
}
