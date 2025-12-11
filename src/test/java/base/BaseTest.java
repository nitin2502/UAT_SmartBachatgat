package base;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.util.Properties;
import java.io.FileInputStream;

public class BaseTest {

    protected WebDriver driver;
    protected static Properties prop = new Properties();

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        ExtentManager.getExtent();   // initialize spark report
    }

    @BeforeClass
    public void loadConfig() throws Exception {
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        driver = DriverFactory.initDriver("chrome");

        ExtentTest test = ExtentManager.createTest(method.getName());
        test.info("🟢 Starting Test: " + method.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        ExtentManager.getTest().info("🔴 Closing driver");
        DriverFactory.quitDriver();
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        ExtentManager.getExtent().flush();
    }
}
