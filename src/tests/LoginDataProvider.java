package tests;

import org.testng.annotations.DataProvider;
import utils.ExcelReader;

public class LoginDataProvider {

    @DataProvider(name = "loginData")

    public Object[][] getLoginData() {

        return ExcelReader.getExcelData(
                "./TestData/LoginData.xlsx",
                "Sheet1"
        );
    }
}