package Utilites;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {

    private Sheet sheet;

    // ✔ Correct constructor (same name as class, no return type)
    public ExcelReader(String excelPath, String sheetName) {
        try {
            FileInputStream fis = new FileInputStream(excelPath);
            Workbook workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            workbook.close();
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ✔ Get single cell data
    public String getCellData(int rowNum, int colNum) {
        try {
            Row row = sheet.getRow(rowNum);
            Cell cell = row.getCell(colNum);
            return cell.toString();
        } catch (Exception e) {
            return "";
        }
    }

    // ✔ Total rows
    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    // ✔ Total columns in row 0
    public int getColCount() {
        return sheet.getRow(0).getPhysicalNumberOfCells();
    }
}
