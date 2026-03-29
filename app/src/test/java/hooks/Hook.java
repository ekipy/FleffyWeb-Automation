package hooks;

// import java.io.File;
// import java.nio.file.Files;
// import java.nio.file.Path;
// import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;


public class Hook {

     public static WebDriver driver;

    @Before
    public void setup() {
        DriverFactory.initDriver();
    }

    @AfterStep
    public void takeScreenshotEveryStep(Scenario scenario) {

        byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                .getScreenshotAs(OutputType.BYTES);

        scenario.attach(screenshot, "image/png", "Step Screenshot");
    }

    @After
    public void teardown(Scenario scenario) {
        // if (scenario.isFailed()) {
        //     try {
        //         TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
        //         File src = ts.getScreenshotAs(OutputType.FILE);

        //         // 🔥 bikin folder kalau belum ada
        //         Path folderPath = Paths.get("screenshots");
        //         if (!Files.exists(folderPath)) {
        //             Files.createDirectories(folderPath);
        //         }

        //         // 🔥 nama file biar unik
        //         String fileName = scenario.getName().replaceAll(" ", "_")
        //                 + "_" + System.currentTimeMillis() + ".png";

        //         Path destination = Paths.get("screenshots/" + fileName);

        //         Files.copy(src.toPath(), destination);

        //         System.out.println("Screenshot saved: " + destination.toAbsolutePath());

        //     } catch (Exception e) {
        //         e.printStackTrace();
        //     }
        // }

        DriverFactory.quitDriver();
    }

}
