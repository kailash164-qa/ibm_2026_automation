package utills;
import java.io.File;
import java.io.FileOutputStream;
import org.apache.poi.xssf.usermodel.*;

public class ExcelWriteRead {

    public static void main(String[] args) throws Exception {

        File file = new File("writeExcel2.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("MYSHEET2");

        // Create header row
        int rowNum = 0;
        XSSFRow row = sheet.createRow(rowNum);

        row.createCell(0).setCellValue("userName");
        row.createCell(1).setCellValue("password");

        // Write data into file
        FileOutputStream fos = new FileOutputStream(file);
        workbook.write(fos);
        fos.close();

        // Get row count
        int rowCount = sheet.getPhysicalNumberOfRows();
        System.out.println("Rows: " + rowCount);

        // Get column count (from first row)
        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();
        System.out.println("Columns: " + colCount);

        // Read data
        for (int i = 0; i < rowCount; i++) {
            XSSFRow currentRow = sheet.getRow(i);

            for (int j = 0; j < colCount; j++) {
                XSSFCell cell = currentRow.getCell(j);

                if (cell != null) {
                    System.out.print(cell.getStringCellValue() + " | ");
                } else {
                    System.out.print("NULL | ");
                }
            }
            System.out.println();
        }

        workbook.close();
        System.out.println("Done");
    }
}