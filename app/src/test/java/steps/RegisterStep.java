package steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.User;
import pages.RegisterPage;
import utils.DataGenerator;

public class RegisterStep {
    User user;
    WebDriver driver;
    String field;

    RegisterPage registerPage = new RegisterPage(DriverFactory.getDriver());

    @Given("user access the website")
    public void openFleffyWeb(){
        registerPage.openPage();
    }

    @When("user click Button Coba Gratis")
    public void clickButtonCobaGratis(){
        registerPage.clickButtonCobaGratis();
    }

    @When("Register Page will be display")
    public void registerPage(){
        registerPage.switchToNewTab();
        registerPage.displayRegisterPage();
    }

    @When("user fill all field")
    public void fillNamaLengkap(){
        user = DataGenerator.generatedValidData();
        registerPage.fillForm(user);
    }

    @When("user click button Daftar")
    public void clickDaftar(){
        registerPage.clickDaftarButton();
    }

    @Then("Message successfully created account will be display")
    public void successRegister(){
        assertTrue(registerPage.getSuccessMessage());
    }

    // @When("user fill {string} with empty value")
    // public void validationField(String field){
    //     registerPage.inputNamaLengkap("");
    //     registerPage.inputEmail("");
    //     registerPage.inputNoHP("");
    //     registerPage.inputUsername("");
    //     registerPage.inputPassword("");
    // }

    @Then("all error message are displayed")
    public void errorMessage(){
        assertEquals("Nama lengkap wajib diisi", registerPage.getErrorMessage("nama"));
        assertEquals("Email wajib diisi", registerPage.getErrorMessage("email"));
        assertEquals("Nomor HP tidak valid", registerPage.getErrorMessage("nomorhp"));
        assertEquals("Provinsi wajib", registerPage.getErrorMessage("provinsi"));
        assertEquals("Kota wajib", registerPage.getErrorMessage("kota"));
        assertEquals("Username wajib", registerPage.getErrorMessage("username"));
        assertEquals("Password harus kombinasi huruf besar, kecil, angka, simbol",
                 registerPage.getErrorMessage("password"));
    }
}
