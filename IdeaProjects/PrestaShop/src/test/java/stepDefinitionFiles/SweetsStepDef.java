package stepDefinitionFiles;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SweetsStepDef {

    TestContest testContest;

    public SweetsStepDef(TestContest testContest){
        this.testContest = testContest;
    }




    @When("Navigating to sweet page")
    public void navigatingToSweetPage() {
        testContest.getPageObjectManager().getHomePage().sweetsPage();
    }

    @And("adding one item to the basket")
    public void addingOneItemToTheBasket() {
        testContest.getPageObjectManager().getSweetPage().addingItem();
    }

    @When("Navigating to basket page")
    public void navigatingToBasketPage() {
        testContest.getPageObjectManager().getHomePage().basketPage();
    }

    @Then("filling the details and checkout")
    public void fillingTheDetailsAndCheckout() {
        testContest.getPageObjectManager().getBasketPage().validCredentials();
    }

    @And("Adding all the item to the basket")
    public void addingAllTheItemToTheBasket() {
        testContest.getPageObjectManager().getSweetPage().allItems();
    }

    @Then("checking the count")
    public void checkingTheCount() {
        testContest.getPageObjectManager().getBasketPage().gettingCount();
        System.out.println("All items are added");
    }

    @Then("quit the browser")
    public void quitTheBrowser() {
        testContest.getPageObjectManager().getBasketPage().getWebLaunchCommands().quitBrowser();
    }


}
