package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SweetPage extends BasePage{

    public SweetPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//h1[@class='display-3']")
    WebElement browseSweetsText;

    WebDriverWait sweetPageWebDriverWait;

    @Override
    public boolean waitForPageLoad() {
        try {
            sweetPageWebDriverWait = new WebDriverWait(driver, Duration.ofSeconds(2));
            return sweetPageWebDriverWait.until(driver1 -> browseSweetsText.isDisplayed());
        }catch (Exception e){
            System.out.println("Failed in waiting for menu page to load : " + e.getMessage());
            return false;
        }
    }

    @FindBy(xpath = "//a[@data-id='1']")
    WebElement item1;


    public void addingItem(){
        getWebClickCommands().clickElement(item1);
    }

    public void allItems(){
        List<WebElement> elements = driver.findElements(By.xpath("//a[@data-id]"));
        for (WebElement element : elements) {
            getWebClickCommands().clickElement(element);
        }
    }


}
