package pages;

import base.DriverFactory;
import com.github.javafaker.Faker;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddGroupPagePF {

    private WebDriver driver;
    private Faker faker = new Faker();

    public AddGroupPagePF() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }

    // --------------------------
    // BANK DETAILS SECTION
    // --------------------------
    @FindBy(xpath = "//input[@placeholder='आपला खाते क्रमांक टाका']")
    private WebElement accountNumberInput;

    @FindBy(xpath = "//input[@placeholder='IFSC टाका']")
    private WebElement ifscInput;

    @FindBy(xpath = "//*[contains(text(),'बँक माहिती तपासा')]")
    private WebElement verifyBankButton;


    // --------------------------
    // GAT INFORMATION SECTION
    // --------------------------
    @FindBy(xpath = "//input[@placeholder='गट स्थापनेची दिनांक निवडा']")
    private WebElement GroupFormationDate;

    @FindBy(xpath = "//*[@id=\":r44:\"]/div/div/div/table/tbody/tr[2]/td[3]/button")
    private WebElement EnterDAte;

//
//    @FindBy(xpath = "//input[@type='file']")
//    private WebElement uploadGroupPhoto;


    // --------------------------
    // ADDRESS SECTION
    // --------------------------
    @FindBy(xpath = "//input[@placeholder='पिनकोड टाका']")
    private WebElement pincodeInput;
//
//    @FindBy(xpath = "//select[@name='village']")
//    private WebElement village;

    @FindBy(xpath = "//textarea[@placeholder='पूर्ण पत्ता लिहा']")
    private WebElement fullAddressInput;


    // --------------------------
    // BANK CONFIRM SECTION
    // --------------------------
    @FindBy(xpath = "//*[@id=\"bank-accounts-section\"]/div/div/form/div[1]/div/div/label[1]/span")
    private WebElement activeAccountRadio;

    @FindBy(xpath = "//*[contains(text(),'बँक माहिती जतन करा')]")
    private WebElement verifyBankButtons;

//    @FindBy(xpath = "//*[contains(text(),'बँक खाते जोडा')]")
//    private WebElement AddBankAccounts;

    // --------------------------
    // BUSINESS DETAILS SECTION
    // --------------------------
    @FindBy(xpath = "//*[@id='business-activities-section']//div[contains(@class,'select__control')]")
    private WebElement businessTypeDropdown;

    @FindBy(xpath = "//div[contains(@class,'select__menu')]//div[contains(@class,'option')]")
    private java.util.List<WebElement> dropdownOptions;


    @FindBy(xpath = "//input[@placeholder='व्यवसायाचे नाव प्रविष्ट करा']")
    private WebElement businessNameInput;

    @FindBy(xpath = "//textarea[@placeholder='व्यवसायाचे वर्णन प्रविष्ट करा']")
    private WebElement businessDescriptionInput;


    // --------------------------
    // FINAL BUTTONS
    // --------------------------
    @FindBy(xpath = "//*[text()='जोडा']")
    private WebElement submitButton;

    @FindBy(xpath = "//*[text()='जतन करा']")
    private WebElement submitButtons;

    @FindBy(xpath = "//*[text()='जतन करा']")
    private WebElement submitButtonss;
    // ---------------------------------------------------------------
    // GENERIC METHODS
    // ---------------------------------------------------------------
    private void waitFor(int ms) throws InterruptedException {
        Thread.sleep(ms);
    }

    private void chooseDropdown(WebElement element, String text) {
        new Select(element).selectByVisibleText(text);
    }

    // ---------------------------------------------------------------
    // MAIN FILL METHOD (CALL FROM TEST)
    // ---------------------------------------------------------------
    public void fillBankDetails(String acc, String ifsc) throws Exception {
        accountNumberInput.clear();
        accountNumberInput.sendKeys(acc);

        ifscInput.clear();
        ifscInput.sendKeys(ifsc);

        waitFor(800);
        verifyBankButton.click();
        waitFor(4000);
    }

    public void fillGroupInformation() throws Exception {

        GroupFormationDate.click();
        waitFor(800);
        EnterDAte.click();
        waitFor(800);

    }

    public void fillAddress() throws Exception {

        pincodeInput.sendKeys("414403");

        waitFor(800);

        fullAddressInput.sendKeys("पूर्ण पत्ता: " + faker.address().fullAddress());

        waitFor(800);
    }

    public void confirmBankDetails() throws Exception {
        activeAccountRadio.click();
        waitFor(500);
        verifyBankButtons.click();
//        waitFor(500);
//        AddBankAccounts.click();
    }

    public void selectReactDropdown(WebElement dropdown, String text) throws Exception {
        dropdown.click();
        waitFor(800);

        for (WebElement option : dropdownOptions) {
            if (option.getText().trim().contains(text)) {
                option.click();
                break;
            }
        }
    }



    public void fillBusinessDetails() throws Exception {
        waitFor(700);

        selectReactDropdown(businessTypeDropdown, "भाजीपाला व फळांची शेती");


        String bizName = generateEnglishBusinessName();
        businessNameInput.sendKeys(bizName);

        businessDescriptionInput.sendKeys(
                faker.lorem().sentence().replace(".", "")
        );


        waitFor(700);
    }
    public String generateEnglishBusinessName() {
        String[] names = {
                "Samruddhi Dairy Farm",
                "Shivneri Food Industry",
                "Maiboli Home Industry",
                "Sahyadri Agro Services"
        };

        java.util.Random r = new java.util.Random();
        return names[r.nextInt(names.length)];
    }



    public void submitGroup() throws InterruptedException {
        submitButton.click();
        waitFor(900);
        submitButtons.click();
        waitFor(2000);
        submitButtonss.click();
        waitFor(4000);

    }

    // ---------------------------------------------------------------
    // MASTER METHOD – CALL THIS IN TEST
    // ---------------------------------------------------------------
    public void fillCompleteGroupForm(String acc, String ifsc) throws Exception {
        fillBankDetails(acc, ifsc);
        fillGroupInformation();
        fillAddress();
        confirmBankDetails();
        fillBusinessDetails();
        submitGroup();
    }

}
