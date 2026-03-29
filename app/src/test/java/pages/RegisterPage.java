package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import models.User;

public class RegisterPage {
    WebDriver driver;

    By cobaRegister = By.xpath("//span[normalize-space()='Coba Gratis']");
    By registerPageValidation = By.xpath("//h2[normalize-space()='Registrasi Akun Fleffy']");
    By namaLengkapField = By.xpath("//input[@name='namaLengkap']");
    By emailField = By.xpath("//input[@name='email']");
    By noHPField = By.xpath("//input[@name='nomorHp']");
    By provinsiDropdown = By.xpath("//select[@name='provinsi']");
    By kotaKabDropdown = By.xpath("//select[@name='kota']");
    By usernameField = By.xpath("//input[@name='username']");
    By passwordField = By.xpath("//input[@name='password']");
    By konfirmPasswordField = By.xpath("//input[@name='confirmPassword']");
    By daftarButton = By.xpath("//button[@type='submit']");
    By successMessage = By.xpath("//p[contains(text(),'Registrasi berhasil')]");
    By errorNama = By.xpath("//p[normalize-space()='Nama lengkap wajib diisi']");
    By errorEmail = By.xpath("//p[normalize-space()='Email wajib diisi']");
    By errorNoHP = By.xpath("//p[normalize-space()='Nomor HP tidak valid']");
    By errorProvinsi = By.xpath("//p[normalize-space()='Provinsi wajib']");
    By errorKota = By.xpath("//p[normalize-space()='Kota wajib']");
    By errorUsername = By.xpath("//p[normalize-space()='Username wajib']");
    By errorPassword = By.xpath("//p[normalize-space()='Password harus kombinasi huruf besar, kecil, angka, simbol']");

    public RegisterPage(WebDriver driver){
        this.driver = driver;
    }

    public void openPage(){
        driver.get("https://www.fleffy.id/");
    }

    public void clickButtonCobaGratis(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.elementToBeClickable(cobaRegister)).click();
        //driver.findElement(cobaRegister).click();
    }

    public void switchToNewTab() {
        Set<String> handles = driver.getWindowHandles();
        List<String> tabs = new ArrayList<>(handles);

        driver.switchTo().window(tabs.get(1)); // pindah ke tab ke-2
    }

    public void displayRegisterPage(){
        driver.findElement(registerPageValidation).isDisplayed();
    }

    public void inputNamaLengkap(String nama){
        driver.findElement(namaLengkapField).sendKeys(nama);
    }

    public void inputEmail(String email){
        driver.findElement(emailField).sendKeys(email);
    }

    public void inputNoHP(String nomor){
        driver.findElement(noHPField).sendKeys(nomor);
    }

    public void selectProvinsi(String provinsi){
        Select select = new Select(driver.findElement(provinsiDropdown));
        select.selectByVisibleText(provinsi);
    }

    public void selectKota(String kota){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(kotaKabDropdown));

        Select select = new Select(dropdown);
        select.selectByVisibleText(kota);
    }

    public void inputUsername(String username){
        driver.findElement(usernameField).sendKeys(username);
    }

    public void inputPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }

    public void inputConfirmPassword(String confirmpass){
        driver.findElement(konfirmPasswordField).sendKeys(confirmpass);
    }

    public void fillForm(User user){
        inputNamaLengkap(user.namalengkap);
        inputEmail(user.email);
        inputNoHP(user.nomorhp);
        selectProvinsi(user.provinsi);
        selectKota(user.kotakab);
        inputUsername(user.username);
        inputPassword(user.password);
        inputConfirmPassword(user.konfirmPassword);
    }

    public void clickDaftarButton(){
        WebElement elementDaftar = driver.findElement(daftarButton);

        //scroll ke element
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", 
            elementDaftar
        );

        // optional: kasih sedikit delay biar stabil
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        elementDaftar.click();
    }

    public boolean getSuccessMessage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));

        wait.until(ExpectedConditions.textToBePresentInElement(element, "Registrasi berhasil! 🎉"));

        return element.isDisplayed();
    }

    public String getErrorMessage(String field){
        By errorLocator;

        switch (field.toLowerCase()) {
            case "nama":
                errorLocator = errorNama;
                break;
            case "email":
                errorLocator = errorEmail;
                break;
            case "nomorhp":
                errorLocator = errorNoHP;
                break;
            case "provinsi":
                errorLocator = errorProvinsi;
                break;
            case "kota":
                errorLocator = errorKota;
                break;
            case "username":
                errorLocator = errorUsername;
                break;
            case "password":
                errorLocator = errorPassword;
                break;
            default:
                throw new IllegalArgumentException("Field tidak dikenali: " + field);
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorLocator)).getText();
    }
    
}
