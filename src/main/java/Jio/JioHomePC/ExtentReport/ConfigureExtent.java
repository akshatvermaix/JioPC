package Jio.JioHomePC.ExtentReport;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ConfigureExtent {
	
	
	private static ExtentReports extent;
	static String path = System.getProperty("user.dir")+ "index.html";
    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            extent = new ExtentReports();
            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(path);
            reporter.config().setReportName("JioHome Automation");
            reporter.config().setDocumentTitle("Automation Report");

            extent.attachReporter(reporter);
            extent.setSystemInfo("OS", "Mac");
            extent.setSystemInfo("Automation", "Appium + TestNG");
        }
        return extent;
    }
}

