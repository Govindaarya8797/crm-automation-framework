package extraa;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class GetDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\DELL\\eclipse-workspace\\ninja.RM\\src\\test\\resources\\New Microsoft Excel NinjaData.xlsx");

		Workbook wb = WorkbookFactory.create(fis);
		String value = wb.getSheet("product").getRow(1).getCell(0).getStringCellValue();
		System.out.println(value);

	}

}
