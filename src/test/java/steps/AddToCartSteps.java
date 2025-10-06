package steps;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.AddToCartPage;
import pages.LoginPage;
import utils.ExcelUtils;

import java.io.IOException;

public class AddToCartSteps {

    public WebDriver driver = Hooks.driver;
    private AddToCartPage addToCartPage;

    @Before
    public void setup() throws IOException {
            addToCartPage = new AddToCartPage(driver);
    }

    @Given("the user is logged in")
    public void check_user_is_logged_in() {
        addToCartPage.checkLoginPage();
    }


    @When("enter product name {string}")
    public void enter_product_name(String productName) throws InterruptedException {
        String passValue = ExcelUtils.getValueByKey("product", productName);
        addToCartPage.enterProductName(passValue);
    }
    @When("enter product price {string}")
    public void enter_product_price(String productPrice) throws InterruptedException {
        String passValue = ExcelUtils.getValueByKey("product", productPrice);
        addToCartPage.enterProductPrice(passValue);
    }
    @When("enter product date")
    public void enter_product_date() throws InterruptedException {
        addToCartPage.enterProductDate();
    }
    @When("click on submit form")
    public void click_on_submit_form() throws InterruptedException {
        addToCartPage.clickOnSubmitForm();
    }
    @Then("the product should be added to the cart successfully {string}")
    public void added_to_the_cart_successfully(String productName) throws InterruptedException {
        String passValue = ExcelUtils.getValueByKey("product", productName);
        addToCartPage.checkIfTheProductAddedSuccessfully(passValue);

    }




}
