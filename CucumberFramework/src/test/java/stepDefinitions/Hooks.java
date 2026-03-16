package stepDefinitions;


import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import utils.TestContextSetup;
import utils.AllureUtils;

public class Hooks {
TestContextSetup testContextSetup;
//AllureUtils allureUtils;

public WebDriver driver;

    public Hooks(TestContextSetup testContextSetup) {
        this.driver = testContextSetup.driver; // your WebDriver instance
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            // Attach screenshot
            AllureUtils.attachScreenshot(scenario.getName(), driver);
        }
        if (driver != null) {
            driver.quit(); // close browser
        }
    }
	
}
