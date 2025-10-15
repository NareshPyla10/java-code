package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasketPage {

    WebDriverWait loginPageWait;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[@class='display-3']")
    WebElement textDisplay;

    @Override
    public boolean waitForPageLoad() {
        try {
            loginPageWait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return loginPageWait.until(driver -> textDisplay.isDisplayed());
        } catch (Exception e) {
            System.out.println("Failed in waiting for menu page to load : " + e.getMessage());
            return false;
        }
    }

    @FindBy(xpath = "//a[@class='small']")
    WebElement deleteItemButton;

    @FindBy(id = "exampleInputEmail")
    WebElement emailFiled;

    @FindBy(id = "exampleInputPassword")
    WebElement passwordFiled;

    @FindBy(xpath = "//button[text()='Login']")
    WebElement loginButton;

    @FindBy(xpath = "//div[contains(@class, 'invalid-email') and contains(text(), 'Please enter a valid email address')]")
    WebElement emailErrorMsg;

    @FindBy(xpath = "//div[contains(@class, 'invalid-password') and contains(text(), 'Please enter a valid password')]")
    WebElement passwordErrorMsg;

    public void loginWithValidCredentialsForLoginPage(String name,String password){
        getWebTextCommands().enterText(emailFiled,name);
        getWebTextCommands().enterText(passwordFiled,password);
        getWebClickCommands().clickElement(loginButton);
    }

    public void errors(String name, String password){
        if (name == null || name.trim().isEmpty()) {
            // Email is missing
            System.out.println(getWebTextCommands().getText(emailErrorMsg));
        } else if (password == null || password.trim().isEmpty()) {
            // Password is missing
            System.out.println(getWebTextCommands().getText(passwordFiled));
        } else {
            // Both fields entered, check if any error is displayed
            String emailError = getWebTextCommands().getText(emailErrorMsg);
            String passwordError = getWebTextCommands().getText(passwordFiled);

            if (!emailError.isEmpty()) {
                System.out.println(emailError);
            }
            if (!passwordError.isEmpty()) {
                System.out.println(passwordError);
            }
        }
    }
}