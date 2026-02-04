package page;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_ex {

	public static void main(String[] args) throws IOException {
		
		String prjpath = System.getProperty("user.dir");
		FileInputStream fis = new FileInputStream(prjpath + "/excel/sri.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		
	System.out.println(sheet.getLastRowNum());
	System.out.println(sheet.getRow(1).getCell(0).getNumericCellValue());
	System.out.println(sheet.getRow(1).getCell(1).getNumericCellValue());
	
	sheet.getRow(5).createCell(2).setCellValue("true");
	FileOutputStream fout = new FileOutputStream(prjpath+ "/excel/sri.xlsx");
	workbook.write(fout);
	workbook.close();
	
	}
}

