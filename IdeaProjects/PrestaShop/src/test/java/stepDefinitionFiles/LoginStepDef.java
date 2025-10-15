package stepDefinitionFiles;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginStepDef {

    TestContest testContest;

    public LoginStepDef(TestContest testContest){
        this.testContest = testContest;
    }

    @When("Navigating to login page")
    public void navigatingToLoginPage() {
        testContest.getPageObjectManager().getHomePage().loginPage();
    }

    @And("passing valid credentials")
    public void passingValidCredentials(){
        testContest.getPageObjectManager().getLoginPage().loginWithValidCredentialsForLoginPage("husky@gmil.com","987654321");
    }

    @Then("The menu page should be displayed")
    public void theMenuPageShouldBeDisplayed() {
        boolean isPageLoaded = testContest.getPageObjectManager().getLoginPage().waitForPageLoad();
        Assert.assertTrue(isPageLoaded);
        if (isPageLoaded){
            System.out.println("Log in success");
        }else{
            System.out.println("Unable to login");
        }
    }

    @And("No credentials passing")
    public void noCredentialsPassing() {
        testContest.getPageObjectManager().getLoginPage().loginWithValidCredentialsForLoginPage("","");
    }
}
