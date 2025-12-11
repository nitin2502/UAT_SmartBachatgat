package tests;

import base.BaseTest;
import base.ExtentManager;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;

import util.ExcelUtil;
import util.RowTracker;

public class AddGroupFlowTest extends BaseTest {

    LoginPagePF login;
    DashboardPagePF dashboard;
    AddGroupPagePF addGroup;

    @BeforeMethod
    public void initPages() {
        login = new LoginPagePF();
        dashboard = new DashboardPagePF();
        addGroup = new AddGroupPagePF();
    }

    @Test
    public void fullFlow() throws Exception {

        ExtentManager.getTest().info("🌐 Opening Login Page");

        login.openUrl("https://uat-shg.shauryatechnosoft.com/");
        login.enterUsername("ngoadmin@gmail.com");
        login.enterPassword("Ngo@1234");
        login.clickLogin();

        ExtentManager.getTest().pass("✔ Login Successful");

        dashboard.openAddGroupPage();
        ExtentManager.getTest().info("📌 Navigated to Add Group Page");

        Object[][] data = ExcelUtil.readExcel(
                "src/test/resources/EXCEL/GroupData.xlsx", "Sheet1"
        );

        int currentRow = RowTracker.getLastUsedRow();
        if (currentRow >= data.length) currentRow = 0;

        String accNo = data[currentRow][0].toString().replace(".0", "").replaceAll("[^0-9]", "");
        String ifsc = data[currentRow][1].toString();

        ExtentManager.getTest().info("📝 Account: " + accNo + " | IFSC: " + ifsc);

        addGroup.fillCompleteGroupForm(accNo, ifsc);

        RowTracker.updateLastUsedRow(currentRow + 1);

        ExtentManager.getTest().pass("🎉 Group Created Successfully");
    }
}
