package Jio.JioHomePC.TestData;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;

import org.openqa.selenium.By;

import Jio.JioHomePC.Utils.AppiumUtils;



public class KeywordActionHandler extends AppiumUtils {

    public IOSDriver driver;
 

    public KeywordActionHandler(IOSDriver driver) {
    	super(driver);
        this.driver = driver;
    }

    // ================= ENTRY =================
    public void performAction(String action) {

        switch (action.toUpperCase()) {

            case "SETUP":
            	clicksetup();
                break;


            case "BACK":
                clickBack();
                break;
                
            case "LAUNCH":
               clickLaunch();
               break;
            	
            default:
                throw new RuntimeException("Unsupported action: " + action);
        }
        log(action +" performed");
    }

    public void performAction(String action , By locator) {
    	switch (action.toUpperCase()) {
    	case "CLICK":
    		click(locator);
    		break;
    		
    	 default:
             throw new RuntimeException("Unsupported action: " + action);
    	}
    	log(action +" performed");
    }
    // ================= ACTIONS =================

    private void clicksetup() {
    visible(AppiumBy.accessibilityId("Setup")).click();
    }

    // ================= BACK =================

    private void clickBack() {
    	try {
            visible(AppiumBy.accessibilityId("Back")).click();
            return;
        } catch (Exception ignored) {}
 try {
	 visible(AppiumBy.iOSNsPredicateString("name == \"Back\" AND label == \"Back\" AND type == \"XCUIElementTypeButton\"")).click();
	 return;
 }
 catch (Exception ignored) {}
        
        try {
            visible(
                AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeButton' AND name == 'Back'")).click();
            return;
        } catch (Exception ignored) {}

        throw new RuntimeException("Back button not found using any strategy");
    }
    


    private void clickLaunch() {
       visible(AppiumBy.accessibilityId("Launch")).click();
    }
 private void click(By locator) {
	 visible(locator).click();
 }
    

   
}

