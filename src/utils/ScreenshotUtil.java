package utils;

import base.BaseClass;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String captureScreenshot(String testName) {

        try {

            File source =
                    ((TakesScreenshot) BaseClass.driver)
                            .getScreenshotAs(OutputType.FILE);

            String timestamp =
                    new SimpleDateFormat("yyyyMMdd_HHmmss")
                            .format(new Date());

            String fileName =
                    testName + "_" + timestamp + ".png";

            File destination =
                    new File(
                            System.getProperty("user.dir")
                                    + "/screenshots/"
                                    + fileName
                    );

            FileUtils.copyFile(source, destination);

            // Relative path used by Extent Report
            return "../screenshots/" + fileName;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}