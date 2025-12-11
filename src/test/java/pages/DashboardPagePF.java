package pages;

import base.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPagePF {

    private WebDriver driver;

    public DashboardPagePF() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }

    // गट व्यवस्थापन
    @FindBy(xpath = "//*[contains(text(),'गट व्यवस्थापन')]")
    private WebElement groupManagementMenu;

    // गट जोडा
    @FindBy(xpath = "//*[contains(text(),'गट जोडा')]")
    private WebElement addGroupMenu;

    public void openAddGroupPage() throws InterruptedException {
        Thread.sleep(1500);
        groupManagementMenu.click();
        Thread.sleep(1500);
        addGroupMenu.click();
        Thread.sleep(1500);
    }
}
