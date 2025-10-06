package steps;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.ExcelUtils;

import java.io.IOException;

public class LoginSteps {

    public WebDriver driver = Hooks.driver;
    private LoginPage loginPage;

    @Before
    public void setup() throws IOException {
        loginPage = new LoginPage(driver);
        ExcelUtils.loadExcel("src/test/resources/testData.xlsx");
    }

    @Given("user is on login page")
    public void open_login_page() {
        loginPage.checkLoginPage();
    }

    @When("user enter username {string}")
    public void enter_username(String usernameKey) {
        String emailValue = ExcelUtils.getValueByKey("login", usernameKey);
        loginPage.enterUsername(emailValue);
    }

    @When("user enters password {string}")
    public void enter_password(String passKey) throws InterruptedException {
        String passValue = ExcelUtils.getValueByKey("login", passKey);
        loginPage.enterPassword(passValue);
    }

    @When("clicks login button")
    public void click_login_button() throws InterruptedException {
        loginPage.clickLogin();

    }

    @Then("user should be redirected to homepage")
    public void verify_home_Page() {
        loginPage.checkHomePage();
    }

    @Then("validation message should be appear")
    public void validation_message_should_be_appear() {

        loginPage.messageShouldBeAppear();
    }
}
