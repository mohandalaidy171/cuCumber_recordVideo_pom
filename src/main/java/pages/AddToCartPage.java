package pages;

import base.BasePage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;

public class AddToCartPage extends BasePage {
    @FindBy(css = "a[data-testid='navbar-logout']")
    WebElement logout;
    @FindBy(css = "a[data-testid='add-a-product-button']")
    WebElement addButton;
    @FindBy(css = "input[data-testid='product-textbox']")
    WebElement productNameInput;
    @FindBy(css = "input[data-testid='price-textbox']")
    WebElement priceInput;
    @FindBy(css = "input[data-testid='date-stocked']")
    WebElement dateInput;
    @FindBy(css = "button[data-testid='submit-form']")
    WebElement submitForm;

    @FindBy(className = "filter-textbox")
    WebElement searchField;
    @FindBy(className = "filter-button")
    WebElement filterButton;
    @FindBy(css = "td[data-testid='name']")
    WebElement RowTable;
    SoftAssert softAssert=new SoftAssert();

    public AddToCartPage(WebDriver driver) {
        super(driver);
    }

    public void checkLoginPage() {

        boolean actual = logout.isDisplayed();
        softAssert.assertEquals(actual, true);
        softAssert.assertAll();

    }


    public void enterProductName(String name) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", addButton);
        elementToBeClickable(addButton);
    sendText(productNameInput,name);
    }

    public void enterProductPrice(String price) {
        sendText(priceInput,price);
    }

    public void enterProductDate() {
        sendText(dateInput,"06/25/2025");
    }

    public void clickOnSubmitForm() {
       elementToBeClickable(submitForm);
    }

    public void checkIfTheProductAddedSuccessfully(String productName) {
       sendText(searchField,productName);
       filterButton.click();
      String actualText=RowTable.getText();
      softAssert.assertEquals(actualText,productName);
        softAssert.assertAll();
    }
}
