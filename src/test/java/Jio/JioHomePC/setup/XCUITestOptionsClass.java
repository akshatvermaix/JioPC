package Jio.JioHomePC.setup;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.io.IOException;
import java.net.URI;
import java.time.Duration;

import Jio.JioHomePC.Utils.AppiumUtils;

public class XCUITestOptionsClass {

    public static IOSDriver configureMobile() {
        IOSDriver driver = null;
        try {
            XCUITestOptions options = new XCUITestOptions();
            //options.setDeviceName(AppiumUtils.getProperty("iOS_Device_Model"));
            options.setUdid(AppiumUtils.getProperty("UDID"));
            options.setPlatformName("iOS");
            options.setBundleId(AppiumUtils.getProperty("BundleId"));
           options.setPlatformVersion(AppiumUtils.getProperty("PlatformVersion"));
            options.setAutomationName("XCUITest");
            options.setNewCommandTimeout(Duration.ofSeconds(300));
            options.setCapability("shouldWaitForQuiescence", false);
            options.setCapability("useNewWDA", false);
            options.setCapability("noReset", true);
            options.setCapability("animationCoolOffTimeout", 0);
            options.setCapability("autoGrantPermissions", true);
            String serverUrl = "http://127.0.0.1:" + AppiumUtils.getProperty("iOS_Appium_server_port");
            System.out.println("Connecting iOS driver to: " + serverUrl);

            driver = new IOSDriver(new URI(serverUrl).toURL(), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            System.out.println("Driver created inside phone configure: " + driver);
            System.out.println(AppiumUtils.getProperty("iOS_Device_Model") + " CONFIGURED SUCCESSFULLY");

        } catch (Exception e) {
            System.err.println("ERROR: Failed to configure iOS Mobile Driver");
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize iOS driver", e);
        }
        return driver;
    }

    public static AndroidDriver configureSTB() throws IOException {
        AndroidDriver driver_additional_device = null;
        try {
            UiAutomator2Options options2 = new UiAutomator2Options();
            options2.setCapability("appium:platformVersion", AppiumUtils.getProperty("STB_PlatformVersion"));
            options2.setCapability("udid", AppiumUtils.getProperty("STB_UDID"));
            options2.setCapability("appium:automationName", "uiautomator2");
            options2.setCapability("skipServerInstallation", false);
            options2.setCapability("autoGrantPermissions", true);
            options2.setCapability("appium:ignoreHiddenApiPolicyError", true);
            options2.setNewCommandTimeout(Duration.ofMillis(120000));
            options2.setAdbExecTimeout(Duration.ofMillis(120000));
            options2.setUiautomator2ServerLaunchTimeout(Duration.ofMillis(120000));
            options2.setUiautomator2ServerInstallTimeout(Duration.ofMillis(120000));

            String serverUrl = "http://127.0.0.1:" + AppiumUtils.getProperty("STB_Appium_server_port");
            System.out.println("Connecting STB driver to: " + serverUrl);
            System.out.println("STB UDID: " + AppiumUtils.getProperty("STB_UDID"));

            driver_additional_device = new AndroidDriver(new URI(serverUrl).toURL(), options2);
            driver_additional_device.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            System.out.println("STB Driver created successfully: " + driver_additional_device);
            System.out.println("DEVICE: " + AppiumUtils.getProperty("STB_Model") + " CONFIGURED SUCCESSFULLY");

        } catch (Exception e) {
            System.err.println("ERROR: Failed to configure STB Android Driver");
            System.err.println("Check if:");
            System.err.println("1. Appium server is running on port: " + AppiumUtils.getProperty("STB_Appium_server_port"));
            System.err.println("2. STB device is connected (adb devices)");
            System.err.println("3. UDID is correct: " + AppiumUtils.getProperty("STB_UDID"));
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize STB driver", e);
        }
        return driver_additional_device;
    }
}