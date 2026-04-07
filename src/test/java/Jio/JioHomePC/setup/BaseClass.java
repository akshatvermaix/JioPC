package Jio.JioHomePC.setup;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

import java.io.IOException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import Jio.JioHomePC.ExtentReport.ConfigureExtent;
import Jio.JioHomePC.ExtentReport.ExtentListener;
import Jio.JioHomePC.ExtentReport.Extent_Logger;
import Jio.JioHomePC.TestData.KeywordActionHandler;
import Jio.JioHomePC.Utils.AppiumUtils;
import Jio.JioHomePC.Utils.iOSFeatures;

public class BaseClass {

    public static IOSDriver driver;
    StartAndStopAllServers servers;
    public static AndroidDriver driver_STB;

    ExtentListener listener;
    ConfigureExtent configure;

    public static AppiumUtils appiumFunction;
    public static iOSFeatures iOSFunction;
    public static KeywordActionHandler keyword;

    @BeforeSuite
    public void configure() throws IOException, InterruptedException {
        servers = new StartAndStopAllServers();

        
        // Start and configure Mobile
        System.out.println("=== Starting Mobile Configuration ===");
        servers.StartAppiumServerForMobile();
        Thread.sleep(5000);
        driver = XCUITestOptionsClass.configureMobile();

        if (driver == null) {
            throw new RuntimeException("Failed to initialize iOS driver");
        }
        System.out.println(">> iOS driver initialized successfully: " + driver);

        // Start and configure STB
        System.out.println("\n=== Starting STB Configuration ===");
        servers.StartAppiumServerForSTB();
        Thread.sleep(5000);
        driver_STB = XCUITestOptionsClass.configureSTB();

        if (driver_STB == null) {
            throw new RuntimeException("Failed to initialize STB driver");
        }
        System.out.println(">> STB driver initialized successfully: " + driver_STB);

        listener = new ExtentListener();
        Extent_Logger.driver = driver;
        appiumFunction = new AppiumUtils(driver);
        iOSFunction = new iOSFeatures(driver);
        keyword = new KeywordActionHandler(driver);
        configure = new ConfigureExtent();
        ConfigureExtent.getInstance();

        System.out.println("\n=== Configuration Complete ===");
    }

    @AfterSuite
    public void tearDown() {
        System.out.println("=== Starting Teardown ===");

        try {
            if (driver != null) {
                driver.quit();
                System.out.println("iOS driver closed successfully");
            }
        } catch (Exception e) {
            System.err.println("Error closing iOS driver: " + e.getMessage());
        }

        try {
            if (driver_STB != null) {
                driver_STB.quit();
                System.out.println("STB driver closed successfully");
            }
        } catch (Exception e) {
            System.err.println("Error closing STB driver: " + e.getMessage());
        }

        ConfigureExtent.getInstance().flush();
        servers.StopAppiumServerForMobile();
        servers.StopAppiumServerForSTB(); // Make sure you stop STB server too

        System.out.println("=== Teardown Complete ===");
    }
}