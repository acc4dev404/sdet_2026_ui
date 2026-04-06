package utils;

import io.qameta.allure.Attachment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TestListener implements ITestListener {

    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Test FAILED: {}", result.getName());
        takeScreenshot();
        attachLogs();
    }

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("Starting test: {}", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("Test PASSED: {}", result.getName());
        attachLogs();
    }

    @Attachment(value = "Screenshot on failure", type = "image/png")
    public byte[] takeScreenshot() {
        if (DriverSetup.getDriver() instanceof TakesScreenshot) {
            return ((TakesScreenshot) DriverSetup.getDriver()).getScreenshotAs(OutputType.BYTES);
        }
        return new byte[0];
    }

    @Attachment(value = "Test Logs", type = "text/plain")
    public byte[] attachLogs() {
        try {
            Path logPath = Paths.get("target/logs/test.log");
            if (Files.exists(logPath)) {
                return Files.readAllBytes(logPath);
            }
        } catch (Exception e) {
            // Ignoring the read error
        }
        return "Logs are not available".getBytes();
    }
}