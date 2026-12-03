package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {
	
	private static final String SCREENSHOT_DIR = "screenshots";
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");
    
    public static byte[] captureScreenshot(WebDriver driver, String namePrefix) {
        if (!(driver instanceof TakesScreenshot)) {
            return new byte[0];
        }
        
        byte[] pngBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        File tempFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        
        try {
            Path dirPath = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(dirPath);
            
            String safeName = namePrefix.replaceAll("[^a-zA-Z0-9_-]", "_");
            
            String fileName = safeName + "_" + LocalDateTime.now().format(FORMATTER) + ".png";
            Path destination = dirPath.resolve(fileName);
            
            
            Files.copy(tempFile.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Saved screenshot: " + destination.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
        }
        
        return pngBytes;
    }

}
