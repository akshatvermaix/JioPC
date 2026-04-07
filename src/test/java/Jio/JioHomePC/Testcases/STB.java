package Jio.JioHomePC.Testcases;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Jio.JioHomePC.ExtentReport.Extent_Logger;
import Jio.JioHomePC.Utils.AppiumUtils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

public class STB  {
	public static IOSDriver driver;
   public static AndroidDriver driver_STB;
    
    static AppiumUtils a;
  //  private static String rsn;
    public static String edit_stb_name;
    

    public STB(IOSDriver driver , AndroidDriver driver_STB) throws IOException {
    	
    	 STB.driver = driver;
         this.driver_STB = driver_STB;
      //  rsn = AppiumUtils.getProperty("STB_RSN");
       
       
    }

   

       
    
    
    public static String fetch_paircode() {
        WebDriverWait wait = new WebDriverWait(driver_STB, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.jio.remote.btserver:id/pair_pin_view")));
        WebElement pair_code = driver_STB.findElement(By.xpath("//android.widget.TextView[@resource-id='com.jio.remote.btserver:id/pin']"));
        return pair_code.getText();
    }

	public static void Bluetooth_fail() {
		
	}

	public void close_button() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		List<WebElement> images = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(AppiumBy.className("XCUIElementTypeImage")));
		images.get(0).click();
		Extent_Logger.info("Tap on cross");
		a.visible(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Exit JioPC\"`][1]"));
		Extent_Logger.info("Exit JioPC dialog box appears");
		a.visible(AppiumBy.iOSNsPredicateString("name == \"Cancel\" AND label == \"Cancel\" AND type == \"XCUIElementTypeButton\"")).click();
		Extent_Logger.info("Tap on Cancel");
		a.invisible(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Exit JioPC\"`][1]"));
		Extent_Logger.info("Exit JioPC dialog box disappears");
		a.visible(AppiumBy.iOSNsPredicateString("name == \"Yes\" AND label == \"Yes\" AND type == \"XCUIElementTypeButton\"")).click();
		Extent_Logger.info("Tap on Yes");
		a.visible(AppiumBy.accessibilityId("keyboard_mouse"));
		Extent_Logger.info("Buy Now dialog box appears");
		a.visible(AppiumBy.accessibilityId("Close")).click();
		Extent_Logger.info("Tap on Close");
		a.visible(AppiumBy.accessibilityId("Launch"));
		Extent_Logger.info("Back on Dashboard");
	}
}
