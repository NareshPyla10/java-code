package stepDefinitionFiles;

import io.cucumber.java.en.Given;
import org.testng.Assert;

public class HomeStepDef {
    TestContest testContest;

    public HomeStepDef(TestContest testContest){
        this.testContest = testContest;
    }

    @Given("Launching the website")
    public void launchingTheWebsite(){
        testContest.getPageObjectManager().getHomePage().
                launchingWebpage(testContest.getFileReaderManager().getPropertyFileReader().getProperty("url"));
        Assert.assertEquals(testContest.getPageObjectManager()
                .getHomePage().getPageTitle(),"Sweet Shop");
    }
}
