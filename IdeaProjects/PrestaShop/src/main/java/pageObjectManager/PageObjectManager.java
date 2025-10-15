package pageObjectManager;

import org.openqa.selenium.WebDriver;
import pages.*;
import webDriverManager.WebDriverManager;

public class PageObjectManager {

    WebDriver driver;
    private HomePage homePage;
    private AboutPage aboutPage;
    private BasketPage basketPage;
    private LoginPage loginPage;
    private SweetPage sweetPage;

    public PageObjectManager(WebDriver driver){
        this.driver = driver;
    }

    public HomePage getHomePage(){
        if (homePage==null){
            homePage = new HomePage(driver);
        }
        return homePage;
    }

    public SweetPage getSweetPage(){
        if(sweetPage==null){
            sweetPage = new SweetPage(driver);
        }
        return sweetPage;
    }

    public BasketPage getBasketPage(){
        if(basketPage==null){
            basketPage = new BasketPage(driver);
        }
        return basketPage;
    }

    public LoginPage getLoginPage(){
        if(loginPage==null){
            loginPage = new LoginPage(driver);
        }
        return loginPage;
    }

}
