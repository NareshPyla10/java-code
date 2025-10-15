package RunnerFiles;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "C:\\Users\\nares\\IdeaProjects\\PrestaShop\\src\\test\\resources\\features\\Home.feature",
        glue = "stepDefinitionFiles",
        plugin = { "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        monochrome = true
)
public class HomeRunner extends AbstractTestNGCucumberTests {
}
