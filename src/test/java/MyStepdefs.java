import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.Assert.assertEquals;

public class MyStepdefs {
    WebDriver driver;
    WebDriver driver1;
    WebDriverWait wait;

    @Given("I am on the Demo Web Shop homepage")
    public void iAmOnTheDemoWebShopHomepage() {
        driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");

    }

    // @When("I click on Books")
    // public void iClickOnBooks() {
    //  WebElement bookLink = driver.findElement(By.linkText("Books"));
    // bookLink.click();
    // }

    //  @Then("I should see the Books page")
    //  public void iShouldSeeTheBooksPage() {
    //    WebElement title = driver.findElement(By.cssSelector(".page-title"));

    //  driver.quit();
    // }


   // @Then("I should see the Books page")
   //public void iShouldSeeTheBooksPage() {
   // }

    @When("I click on {}")
    public void iClickOn(String category) {
        driver.findElement(By.linkText(category)).click();
    }
    @Then("I should see the page title {}")
    public void iShouldSeeThePageTitle(String expectedTitle) {
        WebElement title = driver.findElement(By.cssSelector(".page-title"));
        assertEquals(expectedTitle, title.getText());
        driver.quit();

    }

}
