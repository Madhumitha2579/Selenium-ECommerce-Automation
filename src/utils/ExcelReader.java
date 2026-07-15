package utils;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelReader {

    public static Object[][] getExcelData(
            String filePath,
            String sheetName) {

        Object[][] data = null;

        try {

            System.out.println(
                    "File Path : " + filePath
            );

            System.out.println(
                    "Sheet Name : " + sheetName
            );

            FileInputStream fis =
                    new FileInputStream(filePath);

            XSSFWorkbook workbook =
                    new XSSFWorkbook(fis);

            XSSFSheet sheet =
                    workbook.getSheet(sheetName);

            int rows =
                    sheet.getLastRowNum();

            System.out.println(
                    "Rows = " + rows
            );

            data =
                    new Object[rows][2];

            for (int i = 1; i <= rows; i++) {

                data[i - 1][0] =
                        sheet.getRow(i)
                                .getCell(0)
                                .toString()
                                .trim();

                data[i - 1][1] =
                        sheet.getRow(i)
                                .getCell(1)
                                .toString()
                                .trim();

                System.out.println(
                        "Data[" + (i - 1) + "][0] = "
                                + data[i - 1][0]
                );

                System.out.println(
                        "Data[" + (i - 1) + "][1] = "
                                + data[i - 1][1]
                );
            }

            workbook.close();
            fis.close();

        }

        catch (Exception e) {

            e.printStackTrace();
        }

        return data;
    }
}