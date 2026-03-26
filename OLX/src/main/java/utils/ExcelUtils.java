package utils;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    public static String getCellData(String filePath, String sheetName, int row, int col) {

        try {

            FileInputStream fis = new FileInputStream(filePath);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);

            XSSFSheet sheet = workbook.getSheet(sheetName);

            String data = sheet.getRow(row).getCell(col).toString();

            workbook.close();

            return data;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}