package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    public static ExtentReports getExtent() {

        if (extent == null) {

            ExtentSparkReporter spark = new ExtentSparkReporter("reports/AddGroupSparkReport.html");

            spark.config().setDocumentTitle("Automation Execution Report");
            spark.config().setReportName("Add Group Functional Test Report");

            // ⭐ DARK THEME HERE ⭐
            spark.config().setTheme(Theme.DARK);

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Framework", "Selenium + TestNG");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Environment", "UAT");
        }

        return extent;
    }

    public static ExtentTest createTest(String name) {
        ExtentTest test = getExtent().createTest(name);
        testThread.set(test);
        return test;
    }

    public static ExtentTest getTest() {
        return testThread.get();
    }
}
