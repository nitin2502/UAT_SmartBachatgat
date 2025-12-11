package util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelUtil {

    public static Object[][] readExcel(String filePath, String sheetName) throws Exception {

        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        Sheet sheet = workbook.getSheet(sheetName);
        int rowCount = sheet.getPhysicalNumberOfRows();

        Object[][] data = new Object[rowCount - 1][2]; // 2 columns only

        for (int i = 1; i < rowCount; i++) {
            Row row = sheet.getRow(i);

            data[i - 1][0] = getCellValue(row.getCell(0)); // Account
            data[i - 1][1] = getCellValue(row.getCell(1)); // IFSC
        }

        workbook.close();
        fis.close();

        return data;
    }

    private static String getCellValue(Cell cell) {
        if (cell == null) return "";

        if (cell.getCellType() == CellType.NUMERIC) {
            return String.valueOf((long) cell.getNumericCellValue());
        }

        return cell.getStringCellValue();
    }
}
