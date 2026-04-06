package steps;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashboardPage;

public class DashboardStep {
    WebDriver driver;

    DashboardPage dashboardPage = new DashboardPage(DriverFactory.getDriver());

    @Given("user access website fleffy")
    public void openFleffyWeb(){
        dashboardPage.openPage();
    }

    @When("user click tab {string}")
    public void clickTabNavigation(String tabName){
        dashboardPage.clickTabNavigation(tabName);
    }

    @Then("system display {string} konten correctly")
    public void displayKontenTabNavigation(String section){
        assertTrue(dashboardPage.validationSection(section));
    }
    
}
