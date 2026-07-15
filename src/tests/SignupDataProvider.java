package tests;

import org.testng.annotations.DataProvider;
import utils.ExcelReader;

public class SignupDataProvider {

    @DataProvider(name = "signupData")

    public Object[][] getSignupData() {

        return ExcelReader.getExcelData(
                "./TestData/SignupData.xlsx",
                "Sheet1"
        );
    }
}