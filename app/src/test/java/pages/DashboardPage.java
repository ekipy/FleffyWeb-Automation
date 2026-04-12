package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {

    WebDriver driver;
    
    //tab beranda konten
    By berandaTab = By.xpath("//a[normalize-space()='Beranda']");
    By berandaKonten = By.xpath("//h1[contains(text(),'Kelola Bisnis')]");
    By getItOnGplay = By.xpath("//a[@href='https://play.google.com/store/apps/details?id=com.fleffy.mobile']//img[@alt='Get it on Google Play']");
    By getItOnAppStore = By.xpath("//img[@src='https://developer.apple.com/assets/elements/badges/download-on-the-app-store.svg']");
    
    //tab fitur konten
    By fiturTab = By.xpath("//a[@class='text-sm font-medium hover:text-primary transition-colors'][normalize-space()='Fitur']");
    By sectionFitur = By.xpath("//a[@class='text-sm font-medium hover:text-primary transition-colors'][normalize-space()='Fitur']");
    By titleFiturKonten = By.xpath("//section[@id='features']//h2[@class='text-3xl md:text-5xl font-bold mb-4']");

    //tab harga konten
    By hargaTab = By.xpath("//a[@class='text-sm font-medium hover:text-primary transition-colors'][normalize-space()='Harga']");
    By titlePaketKonten = By.xpath("//section[@id='pricing']//h2[@class='text-3xl md:text-5xl font-bold mb-4']");
    By paketFreemium = By.xpath("//h3[normalize-space()='Freemium']");
    By paketFleffyBasic = By.xpath("//h3[normalize-space()='Fleffy Basic']");
    By paketFleffyPro = By.xpath("//h3[normalize-space()='Fleffy Pro']");
    By paketFleffyEnterprise = By.xpath("//h3[normalize-space()='Fleffy Enterprise']");

    //tab registrasi konten
    By registrasiTab = By.xpath("//a[normalize-space()='Cara Registrasi']");
    By registrasiKonten = By.xpath("//span[normalize-space()='Registrasi']");
    By alurRegistrasi = By.xpath("//body/main[@class='min-h-screen']/section[@id='registration']/div[@class='container mx-auto px-4 relative z-10']/div[@class='grid md:grid-cols-2 lg:grid-cols-4 gap-8 max-w-7xl mx-auto mb-12']/div[@class='relative']/div[1]/div[1]");

    //tab testimoni konten
    By testimoniTab = By.xpath("//a[@class='text-sm font-medium hover:text-primary transition-colors'][normalize-space()='Testimoni']");
    By testimoniKonten = By.xpath("//section[@id='testimoni']//h2[@class='text-3xl md:text-5xl font-bold mb-4']");

    //tab FAQ konten
    By faqTab = By.xpath("//a[@class='text-sm font-medium hover:text-primary transition-colors'][normalize-space()='FAQ']");
    By faqKonten = By.xpath("//section[@id='faq']//div[@class='absolute inset-0 bg-grid-pattern opacity-5']");

    //tab kontak konten
    By kontakTab = By.xpath("//a[normalize-space()='Kontak']");
    By kontakInfo = By.xpath("//h2[normalize-space()='Informasi Kontak']");
    By kontakEmail = By.xpath("//a[@class='text-foreground font-medium hover:text-primary transition-colors']");
    By kontakWhatsapp = By.xpath("//span[normalize-space()='+62852-8088-8753']");
    By kontakAlamat = By.xpath("//span[@class='text-foreground font-medium']");

    public DashboardPage (WebDriver driver){
        this.driver = driver;
    }

    public void openPage(){
        driver.get("https://www.fleffy.id/");
    }

    //method untuk scroll manual agar element terlihat
    public void scrollToElement(By locator){
        WebElement elementLocatorScroll = driver.findElement(locator);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", 
            elementLocatorScroll
        );
    }

    //method untuk click tab navigation
    public void clickTabNavigation(String tabName){
        By tabLocator;

        switch (tabName.toLowerCase()) {
            case "beranda":
                tabLocator = berandaTab;
                break;
            case "fitur":
                tabLocator = fiturTab;
                break;
            case "harga":
                tabLocator = hargaTab;
                break;
            case "registrasi":
                tabLocator = registrasiTab;
                break;
            case "testimoni":
                tabLocator = testimoniTab;
                break;
            case "faq":
                tabLocator = faqTab;
                break;
            case "kontak":
                tabLocator = kontakTab;
                break;
            default:
                throw new IllegalArgumentException("Tab tidak ditemukan: " + tabName);
        }
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(tabLocator));

        element.click();
    }

    //method untuk validasi element tampil
    public boolean areElementsDisplayed(List<By> locators){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        for (By locator : locators) {
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

                if (!element.isDisplayed()) {
                    return false;
                }
            } catch (Exception e) {
                return false;
            }
        }
        return true;
    }

    //method untuk mapping locator pada setiap tab navigation
    private Map<String, List<By>> sectionMap = Map.of(
        "beranda", List.of(getItOnAppStore, getItOnGplay, berandaKonten),
        "fitur", List.of(sectionFitur, titleFiturKonten),
        "harga", List.of(titlePaketKonten, paketFreemium, paketFleffyBasic, paketFleffyEnterprise, paketFleffyPro),
        "registrasi", List.of(registrasiKonten, alurRegistrasi),
        "testimoni", List.of(testimoniKonten),
        "faq", List.of(faqKonten),
        "kontak", List.of(kontakEmail, kontakAlamat, kontakWhatsapp)
    );

    public boolean validationSection(String sectionName){
        List<By> locators = sectionMap.get(sectionName.toLowerCase());

        if(locators == null){
            throw new IllegalArgumentException("Section tidak ditemukan: " + sectionName);
        }

        if(sectionName.equalsIgnoreCase("kontak")){
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(locators.get(0)));
            
            scrollToElement(locators.get(0));
        }
        return areElementsDisplayed(locators);
    }

    public void switchToNewTab() {
        Set<String> handles = driver.getWindowHandles();
        List<String> tabs = new ArrayList<>(handles);

        driver.switchTo().window(tabs.get(1)); // pindah ke tab ke-2
    }

    //mapping locator
    private Map<String, By> externalLinkMap = Map.of(
        "playstore", getItOnGplay,
        "appstore", getItOnAppStore,
        "whatsapp", kontakWhatsapp,
        "email", kontakEmail
    );

    //mapping expected behaviour
    private Map<String, String> expectedLinkMap = Map.of(
        "playstore", "https://play.google.com/store/apps/details?id=com.fleffy.mobile",
        "appstore", "https://apps.apple.com/id/app/fleffy-kasir-laundry-sepatu/id6757413683",
        "whatsapp", "https://api.whatsapp.com/send/?phone=6285280888753&text&type=phone_number&app_absent=0",
        "email", "mailto:"
    );

    public void clickExternalLink(String type){
        By locator = externalLinkMap.get(type.toLowerCase());

        if(locator == null){
            throw new IllegalArgumentException("Link tidak ditemukan: " + type);
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        );

        System.out.println("[DEBUG] Click: " + type);

        element.click();
    }

    public boolean validateRedirectedURL(String type){
        String expected = expectedLinkMap.get(type.toLowerCase());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(driver -> driver.getCurrentUrl().contains(expected));
    }
}
