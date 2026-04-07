package Jio.JioHomePC.Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;

public class AppiumUtils {
	public static IOSDriver driver;
	 private static Properties prop;
	 private static String path = System.getProperty("user.dir")+"/src/test/java/resources/EnvironmentData.properties";;
	WebDriverWait wait;
	public AppiumUtils(IOSDriver driver) {
		AppiumUtils.driver = driver;
	}
	public static String getProperty(String Key) throws IOException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream(path);
		prop.load(fis);
		return prop.getProperty(Key);
	}
 public WebElement visible(WebElement element) {
	 wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	 return wait.until(ExpectedConditions.visibilityOf(element));
 }
 
 public WebElement visible(WebElement element , AppiumDriver driver) {
	 wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	 return wait.until(ExpectedConditions.visibilityOf(element));
 }
 
 public WebElement clickable(WebElement element) {
	 wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	 return wait.until(ExpectedConditions.elementToBeClickable(element));
 }
 
 public WebElement clickable(WebElement element, AppiumDriver driver) {
	 wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	 return wait.until(ExpectedConditions.elementToBeClickable(element));
 }
 
 public WebElement visible(By locator) {
	 wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	 return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
 }
 public WebElement visible(AppiumDriver driver ,By locator) {
	 wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	 return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
 }
 
 public WebElement clickable(By locator) {
	 wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	 return wait.until(ExpectedConditions.elementToBeClickable(locator));
 }
 
 public Boolean invisible(WebElement element) {
	 wait = new WebDriverWait(driver , Duration.ofSeconds(5));
	 return wait.until(ExpectedConditions.invisibilityOf(element));
 }
	
 public Boolean invisible(By locator) {
	 wait = new WebDriverWait(driver , Duration.ofSeconds(5));
	 return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
 }
 
 public void log(String message) {
	System.out.println('"' + message + '"');
 }
 
 public void sleep(long time) throws InterruptedException {
	 Thread.sleep(time);
 }
 public void scroll() {
	 Dimension size = driver.manage().window().getSize();
	 int startX = size.getWidth() / 2;
	 int startY = (int) (size.getHeight() * 0.8); // Start near the bottom
	 int endY = (int) (size.getHeight() * 0.2); // End near the top

	 PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	 Sequence scroll = new Sequence(finger, 0);
	 scroll.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, startY));
	 scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	 scroll.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
	 scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	 driver.perform(Collections.singletonList(scroll));
 }
 public static int getFreePort() {
	    try (ServerSocket socket = new ServerSocket(0)) {
	        return socket.getLocalPort();
	    } catch (IOException e) {
	        throw new RuntimeException(e);
	    }
	}

}
