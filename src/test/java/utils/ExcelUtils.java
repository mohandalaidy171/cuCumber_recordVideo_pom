package utils;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {

    private static Workbook workbook;
    public static String getValueByKey(String sheetName, String key) {
        Sheet sheet = workbook.getSheet(sheetName);

        for (Row row : sheet) {
            Cell keyCell = row.getCell(0); // العمود A = index 0
            if (keyCell != null && keyCell.getCellType() == CellType.STRING) {
                String cellValue = keyCell.getStringCellValue().trim();
                if (cellValue.equalsIgnoreCase(key.trim())) {
                    Cell valueCell = row.getCell(1); // العمود B = index 1
                    if (valueCell != null) {
                        return valueCell.toString().trim();
                    }
                }
            }
        }

        throw new RuntimeException("لم يتم العثور على المفتاح: " + key);
    }
    public static void loadExcel(String filePath) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fis);
    }

}

