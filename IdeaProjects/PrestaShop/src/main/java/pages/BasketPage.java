package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasketPage extends BasePage{

    WebDriverWait basketPageWait;

    public BasketPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//h1[@class='display-3']")
    WebElement basketText;

    @Override
    public boolean waitForPageLoad() {
        try {
            basketPageWait = new WebDriverWait(driver, Duration.ofSeconds(2));
            return basketPageWait.until(ExpectedConditions.visibilityOf(basketText)).isDisplayed();
        }catch (Exception e){
            System.out.println("Failed in waiting for menu page to load : " + e.getMessage());
            return false;
        }
    }

    @FindBy(xpath = "//input[@id='name' and preceding::label[text()='First name']]")
    WebElement firstnameInputFiled;

    @FindBy(xpath = "//input[@id='name' and preceding::label[text()='Last name']]")
    WebElement lastnameInputFiled;

    @FindBy(id = "email")
    WebElement emailInput;

    @FindBy(id = "address")
    WebElement addressInputFiled;

    @FindBy(id = "address2")
    WebElement address2InputFiled;

    @FindBy(id = "country")
    WebElement countryElement;

    @FindBy(id = "city")
    WebElement cityElement;

    @FindBy(id = "zip")
    WebElement zipElement;

    @FindBy(id = "cc-name")
    WebElement nameOnCardFiled;

    @FindBy(id = "cc-number")
    WebElement creditCardField;

    @FindBy(id = "cc-expiration")
    WebElement expireFiled;

    @FindBy(id = "cc-cvv")
    WebElement cvvFiled;

    @FindBy(xpath = "//button[contains (text(),'checkout')]")
    WebElement checkoutButton;

    @FindBy(xpath = "//label[@for='exampleRadios1']")
    WebElement collectRadioButton1;

    @FindBy(xpath = "//label[@for='exampleRadios2']")
    WebElement collectRadioButton2;

    @FindBy(id = "basketCount")
    WebElement count;

    public void validCredentials(){
        getWebTextCommands().enterText(firstnameInputFiled,"Leo");
        getWebTextCommands().enterText(lastnameInputFiled,"Dass");
        getWebTextCommands().enterText(emailInput,"leodass@gmail.com");
        getWebTextCommands().enterText(addressInputFiled,"01 Mulberry Crescent");
        getWebTextCommands().enterText(address2InputFiled,"23 Small Street");
        getWebSelectCommands().selectByVisibleText(countryElement,"United Kingdom");
        getWebSelectCommands().selectByVisibleText(cityElement,"Cardiff");
        getWebTextCommands().clearAndEnterText(zipElement,"520001");
        getWebTextCommands().clearAndEnterText(nameOnCardFiled,"Leo Dass");
        getWebTextCommands().clearAndEnterText(creditCardField,"123456789123");
        getWebTextCommands().clearAndEnterText(expireFiled,"12/28");
        getWebTextCommands().clearAndEnterText(cvvFiled,"270");
        getWebClickCommands().clickElement(collectRadioButton2);
        getWebClickCommands().clickElement(checkoutButton);
    }

    public void gettingCount(){
        String itemCount = count.getText();
        int basketItemCount = Integer.parseInt(itemCount);

        if (basketItemCount>0){
            System.out.println("Basket has items: " + itemCount);
        }else{
            System.out.println("Basket is empty.");
        }
    }
}
