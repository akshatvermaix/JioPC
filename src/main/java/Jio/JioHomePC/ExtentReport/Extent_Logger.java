package Jio.JioHomePC.ExtentReport;

import org.openqa.selenium.OutputType;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import io.appium.java_client.ios.IOSDriver;



public class Extent_Logger {

    public static IOSDriver driver;

    private static ExtentTest getTest() {
        return ExtentManager.getTest();
    }

    public static void info(String message) {
        if (getTest() != null) {
            getTest().log(Status.INFO, message);
        }
    }

    public static void fail(String message) {
        if (getTest() != null) {
            getTest().log(Status.FAIL, message);
        }
    }

    public static void attachScreenshot() {
        try {
            if (driver == null || getTest() == null) return;

            String base64 = driver.getScreenshotAs(OutputType.BASE64);
            getTest().log(
                Status.FAIL,
                "Screenshot",
                MediaEntityBuilder
                    .createScreenCaptureFromBase64String(base64)
                    .build()
            );
        } catch (Exception e) {
            System.err.println("Screenshot skipped: " + e.getMessage());
        }
    }

    public static void startRecording() {
        if (driver != null) {
            driver.startRecordingScreen();
        }
    }

    public static String stopRecording() {
        return driver != null ? driver.stopRecordingScreen() : null;
    }

    public static void attachVideo() {
        try {
            String video = stopRecording();
            if (video != null && getTest() != null) {
                getTest().log(
                    Status.INFO,
                    "Execution Video",
                    MediaEntityBuilder.createVideoFromBase64String(video).build()
                );
            }
        } catch (Exception e) {
            System.err.println("Video attach skipped");
        }
    }
}