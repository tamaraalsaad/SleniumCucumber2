import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MyStepdefs1 {
    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        driver.get("https://www.selenium.dev/selenium/web/dynamic.html");
    }
    private WebElement waitForVisible(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    @Given("I navigates to selenium homepage")
    public void iNavigatesToSeleniumHomepage() {
    }

    @When("I click to Add a box!")
    public void iClickToAddABox() {
        waitForVisible(By.id("adder")).click();
        
    }

    @Then("I should see a red box")
    public void iShouldSeeARedBox() {
        WebElement box = waitForVisible(By.className("redbox"));
        assertTrue(box.isDisplayed(), "Red box should be visible");
        driver.quit();
    }
}
