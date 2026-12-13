package coding;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.RowId;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadAndWriteExcel {

	public static Workbook workbook;
	public static Sheet sheet;
	public static Row row;
	public static Cell cell;

	public static void main(String[] args) throws IOException {

		File file = new File("writeExcel2.xlsx");

		workbook = new XSSFWorkbook();
		sheet = workbook.createSheet("MYSHEET2");
		int rowNum = 0;
		int colNum = 0;

		sheet.createRow(rowNum).createCell(colNum).setCellValue("userName");
		sheet.getRow(rowNum).createCell(colNum + 1).setCellValue("password");

		FileOutputStream fos = new FileOutputStream(file);
		workbook.write(fos);
		// get row
		int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
		System.out.println("row:"+physicalNumberOfRows);
		// get column
		int physicalNumberOfCells = sheet.getRow(rowNum).getPhysicalNumberOfCells();
		System.out.println("column:"+physicalNumberOfCells);

		for (int i = 0; i < physicalNumberOfRows; i++) {

			for (int j = 0; j < physicalNumberOfCells; j++) {

				System.out.print(sheet.getRow(i).getCell(j).getStringCellValue() + "|");

			}

			System.out.println();

		}

		System.out.println("done");
		workbook.close();

	}

}
