package Utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import Base.BaseClass;

// UTILITY CLASS: takes a screenshot
public class SS_Util extends BaseClass{

    public static byte[] takeScreenshot() throws IOException {
        // 1. take the picture
        TakesScreenshot camera = (TakesScreenshot) driver;
        byte[] picture = camera.getScreenshotAs(OutputType.BYTES);

        // 2. create the folder target/screenshots
        File folder = new File("target/screenshots");
        folder.mkdirs();

        // 3. save it; the time makes every file name different
        File file = new File(folder, "shot_" + System.currentTimeMillis() + ".png");
        Files.write(file.toPath(), picture);

        return picture;
    }
}
