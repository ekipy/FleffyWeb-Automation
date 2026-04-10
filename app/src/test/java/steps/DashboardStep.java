package steps;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.java.en.And;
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

    @And("user click button download on {string}")
    public void clickButtonExternalLink(String type){
        dashboardPage.clickExternalLink(type);
    }

    @Then("user will be direct to {string}")
    public void directToExternalLink(String type){
        dashboardPage.switchToNewTab();
        assertTrue(dashboardPage.validateRedirectedURL(type));
    }

    @Then("user will be direct the screen to {string}")
    public void directToExternalLinkWhatsapp(String type){
        assertTrue(dashboardPage.validateRedirectedURL(type));
    }
    
}
