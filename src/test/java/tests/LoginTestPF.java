package tests;

import base.BaseTest;
import base.DriverFactory;
import base.ExtentManager;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginPagePF;
import util.RetryAnalyzer;

import java.time.Duration;

// Using TestNG listener via annotation is optional if included in testng.xml
@Listeners({listeners.TestListener.class})
public class LoginTestPF extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void verifyLogin() throws InterruptedException {
        LoginPagePF login = new LoginPagePF();

        String url = prop.getProperty("base.url");
        login.openUrl(url);
        ExtentManager.getTest().info("Opened URL: " + url);

        login.enterUsername(prop.getProperty("username"));
        ExtentManager.getTest().info("Entered username");

        login.enterPassword(prop.getProperty("password"));
        ExtentManager.getTest().info("Entered password");

        login.clickLogin();
        ExtentManager.getTest().info("Clicked Login");

// wait for group management page
        Thread.sleep(1500);  // replace with WebDriverWait later

    }
}
