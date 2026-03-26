package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class ScreenShotUtils {

    public String captureScreenshot(String testName) throws IOException {

        WebDriver driver = DriverFactory.getDriver();  

        if (driver == null) {
            throw new RuntimeException("Driver is null");
        }

        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String path = System.getProperty("user.dir") + "/screenshots/"
                + testName + "_" + timestamp + ".png";

        File dest = new File(path);
        dest.getParentFile().mkdirs();

        Files.copy(src, dest);

        return path;
    }
}