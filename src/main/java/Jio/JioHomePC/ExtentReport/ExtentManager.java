package Jio.JioHomePC.ExtentReport;

import com.aventstack.extentreports.ExtentTest;

public class ExtentManager {

    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static synchronized void createTest(String testName) {
        ExtentTest extentTest = ConfigureExtent.getInstance().createTest(testName);
        test.set(extentTest);
    }

    public static synchronized ExtentTest getTest() {
        return test.get();
    }

    public static synchronized void unload() {
        test.remove();
    }
}

