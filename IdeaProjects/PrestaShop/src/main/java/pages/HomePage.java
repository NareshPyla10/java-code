package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage{

    private WebDriverWait homePageWait;

    public HomePage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//h1[@class='display-3']")
    WebElement welcomeMessage;

    @FindBy(xpath = "//a[contains(text(), 'Browse Sweets')]")
    WebElement browseSweetsButton;

    @FindBy(xpath = "//a[@class='navbar-brand']")
    WebElement sweetShopButton;

    @FindBy(xpath = "//a[text()='Sweets']")
    WebElement sweetsLink;

    @FindBy(xpath = "//a[text()='About']")
    WebElement aboutLink;

    @FindBy(xpath = "//a[text()='Login']")
    WebElement loginLink;

    @FindBy(xpath = "//a[text()=' Basket']")
    WebElement basketLink;


    @Override
    public boolean waitForPageLoad() {
        try {
            homePageWait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return homePageWait.until(driver -> welcomeMessage.isDisplayed());
        }catch (Exception e){
            System.out.println("Failed in waiting for menu page to load : " + e.getMessage());
            return false;
        }
    }

    public void launchingWebpage(String url){
        getWebLaunchCommands().openingBrowser(url);
    }

    public String getPageTitle(){
        return getWebLaunchCommands().getTitle();
    }

    public void sweetsPage(){
        getWebClickCommands().clickElement(sweetsLink);
    }

    public void basketPage(){
        getWebClickCommands().clickElement(basketLink);
    }

    public void loginPage(){
        getWebClickCommands().clickElement(loginLink);
    }

}
