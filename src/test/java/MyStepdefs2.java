import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyStepdefs2 {
    WebDriver driver;
    WebDriverWait wait;
    @Given("I open DuckDuckGo in{}")
    public void iOpenDuckDuckGoIn(String browser ) {
        if (browser.equals("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equals("edge")) {
            driver = new EdgeDriver();
        } else {
            driver = new ChromeDriver();
        }
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://duckduckgo.com/");
    }
    public WebElement waitForVisible (By locator) {
        System.out.println();

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    @When("I search for {string}")
    public void iSearchFor(String searchText) {
        WebElement searchField  =waitForVisible(By.name("q"));
        searchField.sendKeys(searchText);
        searchField.sendKeys(Keys.ENTER);
        
    }

    @And("I open a page from the search results")
    public void iOpenAPageFromTheSearchResults() {
        WebElement firstResult = waitForVisible(
                By.cssSelector("a[data-testid='result-title-a']"));
        firstResult.click();
        System.out.println();
        
    }

    @Then("I should see that the page is about rain jackets")
    public void iShouldSeeThatThePageIsAboutRainJackets() {
        driver.getTitle();
        driver.quit();
    }
}
