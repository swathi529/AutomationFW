package utils;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriter {

    static Workbook workbook;
    static Sheet sheet;
    static int rowNum = 0;

    static {
        workbook = new XSSFWorkbook();
        sheet = workbook.createSheet("Test Results");

        // Header row
        Row header = sheet.createRow(rowNum++);
        header.createCell(0).setCellValue("Test Case Name");
        header.createCell(1).setCellValue("Status");
    }

    public static void writeResult(String testName, String status) {
        Row row = sheet.createRow(rowNum++);
        row.createCell(0).setCellValue(testName);
        row.createCell(1).setCellValue(status);
    }

    public static void saveExcel() {
        try {
            FileOutputStream fos = new FileOutputStream(
                System.getProperty("user.dir") + "/TestResults.xlsx"
            );
            workbook.write(fos);
            fos.close();
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
