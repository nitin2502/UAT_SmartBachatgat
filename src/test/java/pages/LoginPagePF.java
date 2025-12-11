package pages;

import base.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
Using PageFactory for reusable methods.
Locators chosen based on the screenshot; update if DOM differs.
*/
public class LoginPagePF {
    private WebDriver driver;

    public LoginPagePF() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }

    // Realistic locators inferred from screenshot
    @FindBy(xpath = "//input[@placeholder='वापरकर्तानाव']")
    private WebElement usernameInput;

    @FindBy(xpath = "//input[@placeholder='पासवर्ड']")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[contains(normalize-space(),'लॉगिन') or contains(.,'लॉगिन')]")
    private WebElement loginBtn;

    public void openUrl(String url) throws InterruptedException {
        driver.get(url);
        Thread.sleep(2000);
    }

    public void enterUsername(String username) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLogin() throws InterruptedException {
        Thread.sleep(2000);
        loginBtn.click();
    }
}
