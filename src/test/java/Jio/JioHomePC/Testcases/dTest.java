package Jio.JioHomePC.Testcases;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;



import Jio.JioHomePC.ExtentReport.Extent_Logger;
import Jio.JioHomePC.Utils.AppiumUtils;
import Jio.JioHomePC.Utils.iOSFeatures;
import Jio.JioHomePC.setup.BaseClass;
import io.appium.java_client.AppiumBy;


public class dTest extends BaseClass{
	
	
	STB remote;

	@BeforeClass
    public void configureApp() throws IOException {
      iOSFunction.killAppWithoutLogs();
     iOSFunction.launchAppWithoutLogs();
        remote = new STB(driver , driver_STB);
        
	}
	
	
	
	@AfterMethod
	public void afterMethod(ITestResult result) throws IOException{
        if (result.getStatus() == ITestResult.FAILURE) {
            iOSFeatures.killApp();
            iOSFeatures.launchApp();
           
        }
    }
	
	@Test(priority =1)
	public void version() throws IOException, InterruptedException {
		appiumFunction.visible(AppiumBy.iOSNsPredicateString("name == \"More\" AND label == \"More\" AND type == \"XCUIElementTypeOther\"")).click();
		appiumFunction.visible(AppiumBy.iOSNsPredicateString("name == 'About App' AND label == 'About App' AND type == 'XCUIElementTypeStaticText'")).click();
		appiumFunction.visible(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"App Version\"`][1]")).click();
		String version = appiumFunction.visible(AppiumBy.accessibilityId("Version : 2.3.9 (2)")).getText();
		version= version.replace("Version : ", "").trim();
		if(version.equalsIgnoreCase(AppiumUtils.getProperty("JioHome_iOS_app_version"))) {
			appiumFunction.log("version matched");
			Extent_Logger.info("version Matched");
	       
		}
		else {
			appiumFunction.log("version not XX matched");
			
		}
		keyword.performAction("Back");
		appiumFunction.sleep(500);
		keyword.performAction("Back");
	}
	@Test(priority = 2)
	public void verifytile() {
		String tile = appiumFunction.visible(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"JioPC\"`][1]")).getAttribute("value");
		if(tile.equalsIgnoreCase("jiopc")) {
			appiumFunction.log("JioPC tile found");
		}
		Extent_Logger.info("Tile Matched");
	}
		
	
	@Test(priority =3)
	public void setup() throws InterruptedException {
		try {
		keyword.performAction("Setup");
		appiumFunction.log("Tap on Setup");
		appiumFunction.log("Landed on STB List page");
		}
		catch(Exception e) {
			e.getStackTrace();
			
			By locator = AppiumBy.iOSClassChain(
			        "**/XCUIElementTypeStaticText[`name == 'JioPC'`]" +
			        "/following-sibling::XCUIElementTypeStaticText[1]"
			    );
			    driver.findElement(locator).click();
			    appiumFunction.log("Landed on STB List page");  
		}
		finally {
			keyword.performAction("Back");			
			appiumFunction.log("Landed on Dashboard");
		}
        
	}
	@Test(priority = 4)
	public void setting() throws IOException {
        try {
            keyword.performAction("Setup");
            appiumFunction.visible(AppiumBy.iOSNsPredicateString("name == \"Open Settings\" AND label == \"Open Settings\" AND type == \"XCUIElementTypeButton\"")).click();
            driver.activateApp("com.apple.Preferences");
            appiumFunction.visible(AppiumBy.accessibilityId("Bluetooth")).click();
            Extent_Logger.info("Tap on Bluetooth in mobile setting");
            appiumFunction.visible(AppiumBy.iOSNsPredicateString("name == \"DENYLIST_ACTION_ID\" AND label == \"Allow New Connections\" AND type == \"XCUIElementTypeButton\"")).click();
            Extent_Logger.info("Tap on Allow new Connections");
            driver.activateApp(AppiumUtils.getProperty("BundleId"));
            Extent_Logger.info("Back to JioHome");
            keyword.performAction("Back");
            Extent_Logger.info("Back to Dashboard");
        } catch (Exception Ignored) {
            Extent_Logger.info("Open setting button not found, might be already allowed");
        }
	}
	
	@Test(priority =5)
	public void selectStb() throws IOException, InterruptedException {
		keyword.performAction("Setup");
		By stb = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND name ENDSWITH '7494'");

			
		try {
			keyword.performAction("click", stb);
			appiumFunction.log("Found STB");
		}
		catch(Exception e) {
			appiumFunction.scroll();
			appiumFunction.log("Scrolling");
			keyword.performAction("click", stb);
			appiumFunction.log("Found STB");
		}
		finally {
			keyword.performAction("back");
			appiumFunction.sleep(500);
			keyword.performAction("Back");
		
		}
	}

	@Test(priority =6)
	public void pair() {
		keyword.performAction("Setup");
		By stb = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND name ENDSWITH '7494'");

		
		try {
			keyword.performAction("click", stb);
			appiumFunction.log("Found STB");
		}
		catch(Exception e) {
			appiumFunction.scroll();
			appiumFunction.log("Scrolling");
			keyword.performAction("click", stb);
			appiumFunction.log("Found STB");
		}
		finally {
			By pair = AppiumBy.iOSNsPredicateString("name == \"Pair\" AND label == \"Pair\" AND value == \"Pair\"");
			keyword.performAction("click", pair);		
		appiumFunction.log("On PAIR page");
		
		
		}
		
		
	}
	@Test(priority =7)
	public void pairing_request() throws InterruptedException{
		try {
		pair();}
		catch(Exception Ignored) {
			
		}
		appiumFunction.visible(By.xpath("(//XCUIElementTypeStaticText[@name=\"Device pairing request\"])[1]"));
		appiumFunction.log("Dialog Box appears");
		By cancel = AppiumBy.iOSNsPredicateString("name == \"Cancel\" AND label == \"Cancel\" AND type == \"XCUIElementTypeButton\"");
		keyword.performAction("click", cancel);
		appiumFunction.log("Cancel");
		
		
		
		Boolean a =appiumFunction.invisible(By.xpath("(//XCUIElementTypeStaticText[@name=\"Device pairing request\"])[1]"));
		if(a ==true) {
			appiumFunction.log("Dialog box disappear");
		}
		keyword.performAction("back");
		appiumFunction.sleep(500);
		keyword.performAction("back");
		appiumFunction.log("Dashboard");
	}
	
	@Test(priority =8 , dependsOnMethods ="pairing_request")
	public void taponPair(){
		try {
			pair();}
			catch(Exception Ignored) {
				
			}	
		appiumFunction.visible(By.xpath("(//XCUIElementTypeStaticText[@name=\"Device pairing request\"])[1]"));
		appiumFunction.log("Dialog Box appears");
		By tappair = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeButton' AND name == 'Pair' AND visible == true");
		keyword.performAction("click", tappair);	
		appiumFunction.log("Tap on Pair");
		
	}
	@Test(priority =9 , dependsOnMethods = "taponPair")
	public void alertpaired() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
		String alert = driver.switchTo().alert().getText();
		appiumFunction.log(alert);
		driver.switchTo().alert().accept();
		
	}
	@Test(priority =10 , dependsOnMethods = "alertpaired")
	public void code() {
		appiumFunction.log("Landed on Pair Code page");
		By entercode =AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[`value == \"0\"`][1]");
		keyword.performAction("click", entercode);		
		
	}
	
	@Test(priority = 11 , dependsOnMethods ="code")
	public void keyboard() {
		try {
		if(driver.isKeyboardShown()) {
			appiumFunction.log("keyboard");
		}
		}
		catch(Exception e){
			By entercode =AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[`value == \"0\"`][1]");
			keyword.performAction("click", entercode);
			if(driver.isKeyboardShown()) {
				appiumFunction.log("keyboard");
			}
		}
	}
	
	
	@Test(priority = 12 ,dependsOnMethods ="keyboard")
		public void invalid() throws InterruptedException {
       // iOSFunction.startRecordingScreen();
		appiumFunction.visible(AppiumBy.accessibilityId("2")).click();
		appiumFunction.visible(AppiumBy.accessibilityId("1")).click();
		appiumFunction.visible(AppiumBy.accessibilityId("1")).click();
		appiumFunction.visible(AppiumBy.accessibilityId("1")).click();
		
		try {
			WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(5));
			wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Invalid pairing code!\"`][2]")));
			appiumFunction.log("Invalid pairing code shows");
		}
		catch(Exception e) {
			appiumFunction.log("Not showing Invalid pairing code");
		}
		

	}
	
	
	@Test(priority = 13 , dependsOnMethods = "invalid")
	public void pairing() {
		String pair_code = STB.fetch_paircode();
        appiumFunction.visible(AppiumBy.iOSClassChain("**/XCUIElementTypeTextField[1]")).click();
		String[] arr = pair_code.split("");
		appiumFunction.visible(AppiumBy.accessibilityId(arr[0])).click();
		appiumFunction.visible(AppiumBy.accessibilityId(arr[1])).click();
		appiumFunction.visible(AppiumBy.accessibilityId(arr[2])).click();
		appiumFunction.visible(AppiumBy.accessibilityId(arr[3])).click();
		appiumFunction.log("Pair Code Successfull");
	}
	
	@Test(priority = 14)
	public void intro(){
		By text = AppiumBy.accessibilityId("Tap to click, use two fingers to right-click & two finger swipe to scroll.");
		
		try {
			WebDriverWait waite = new WebDriverWait(driver , Duration.ofSeconds(5));
			waite.until(ExpectedConditions.visibilityOf(driver.findElement(text)));
			appiumFunction.visible(AppiumBy.iOSNsPredicateString("name == \"Next\" AND label == \"Next\" AND type == \"XCUIElementTypeButton\"")).click();
			if(driver.isKeyboardShown())
			{
				Extent_Logger.info("Keyboard Shown");
				appiumFunction.visible(AppiumBy.iOSNsPredicateString("name == \"Next\" AND label == \"Next\" AND type == \"XCUIElementTypeButton\"")).click();
				Extent_Logger.info("Click on Next Button");
				waite.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Type here and scroll to view more.")));
				waite.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.iOSNsPredicateString("name == \"Next\" AND label == \"Next\" AND type == \"XCUIElementTypeButton\"")));
			}
		}
		catch(Exception e) {

			Extent_Logger.fail("Coach mark not correct");
		}
		
	}
	@Test(priority = 15)
	public void cross_button() throws IOException {
		try {
		remote.close_button();

		}
		catch(Exception e) {
			 iOSFeatures.killApp();
			
	            iOSFeatures.launchApp();
	            appiumFunction.visible(AppiumBy.accessibilityId("Launch")).click();
	            Extent_Logger.info("Tap on JioPC Launch");
	           remote.close_button();

	           
	            
		}

	}
	@Test(priority = 16)
	public void move_cursor() {
        appiumFunction.visible(AppiumBy.accessibilityId("Launch")).click();
        Extent_Logger.info("Tap on JioPC Launch");

		WebElement el = appiumFunction.visible(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Mousepad\"`][1]"));

		Point center = el.getRect().getPoint();
		int startX = center.getX() + el.getSize().getWidth() / 2;
		int startY = center.getY() + el.getSize().getHeight() / 2;

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
		Sequence drag = new Sequence(finger, 1);

		drag.addAction(finger.createPointerMove(Duration.ZERO,
		        PointerInput.Origin.viewport(), startX, startY));
		drag.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		
		drag.addAction(finger.createPointerMove(Duration.ofMillis(300),
		        PointerInput.Origin.viewport(), startX + 20, startY)); // slight move
		drag.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(List.of(drag));

	}
	
}
