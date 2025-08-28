package utilities;

// Required Apache POI imports for working with Excel files
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

import java.io.*;

public class ExcelUtility {

    // Declare class variables for file handling and workbook manipulation
    public FileInputStream fi;
    public FileOutputStream fo;
    public XSSFWorkbook workbook;
    public XSSFSheet sheet;
    public XSSFRow row;
    public XSSFCell cell;
    public CellStyle style;
    public final String path;  // File path for Excel file

    // Constructor to initialize the file path when object is created
    public ExcelUtility(String path) {
        this.path = path;
    }

    // Get total number of rows (not including header)
    public int getRowCount(String sheetName) throws IOException {
        fi = new FileInputStream(path);  // Load the Excel file
        workbook = new XSSFWorkbook(fi);  // Load the workbook
        sheet = workbook.getSheet(sheetName);  // Get the specified sheet
        int rowcount = sheet.getLastRowNum();  // Get last row number (0-based index)
        workbook.close();
        fi.close();
        return rowcount;  // Return total number of rows
    }

    // Get total number of cells/columns in a specific row
    public int getCellCount(String sheetName, int rownum) throws IOException {
        fi = new FileInputStream(path);  // Load file
        workbook = new XSSFWorkbook(fi);  // Load workbook
        sheet = workbook.getSheet(sheetName);  // Get sheet
        row = sheet.getRow(rownum);  // Get row
        int cellcount = (row != null) ? row.getLastCellNum() : 0;  // Check if row is null
        workbook.close();
        fi.close();
        return cellcount;  // Return number of cells
    }

    // Read and return cell data as a formatted string
    public String getCellData(String sheetName, int rownum, int colnum) throws IOException {
        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(rownum);
        cell = (row != null) ? row.getCell(colnum) : null;  // Handle null row
        DataFormatter formatter = new DataFormatter();  // Format cell value
        String data;
        try {
            data = formatter.formatCellValue(cell);  // Get readable cell data
        } catch (Exception e) {
            data = "";  // Return blank if error
        }
        workbook.close();
        fi.close();
        return data;
    }

    // Write data to a specific cell
    public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException {
        File xlfile = new File(path);
        if (!xlfile.exists()) {
            // If file doesn't exist, create a new workbook and sheet
            workbook = new XSSFWorkbook();
            workbook.createSheet(sheetName);
            fo = new FileOutputStream(path);
            workbook.write(fo);
            workbook.close();
            fo.close();
        }

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);

        if (workbook.getSheetIndex(sheetName) == -1) {
            workbook.createSheet(sheetName);  // Create sheet if not found
        }

        sheet = workbook.getSheet(sheetName);
        if (sheet.getRow(rownum) == null) {
            sheet.createRow(rownum);  // Create row if not found
        }

        row = sheet.getRow(rownum);
        cell = row.createCell(colnum);  // Create cell
        cell.setCellValue(data);  // Set cell value

        fo = new FileOutputStream(path);  // Write data to file
        workbook.write(fo);
        workbook.close();
        fi.close();
        fo.close();
    }

    // Apply green background to cell (used for PASS)
    public void fillGreenColor(String sheetName, int rownum, int colnum) throws IOException {
        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(rownum);
        cell = row.getCell(colnum);
        style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.GREEN.getIndex());  // Green color
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        cell.setCellStyle(style);  // Apply style

        fo = new FileOutputStream(path);  // Save file
        workbook.write(fo);
        workbook.close();
        fi.close();
        fo.close();
    }

    // Apply red background to cell (used for FAIL)
    public void fillRedColor(String sheetName, int rownum, int colnum) throws IOException {
        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(rownum);
        cell = row.getCell(colnum);
        style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.RED.getIndex());  // Red color
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        cell.setCellStyle(style);

        fo = new FileOutputStream(path);
        workbook.write(fo);
        workbook.close();
        fi.close();
        fo.close();
    }
}
