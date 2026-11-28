package orangehrm.automation;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	public String getExcelFileData(String sheetname,int Rownum,int Cellno) throws EncryptedDocumentException, IOException {
		FileInputStream fis1=new FileInputStream("./src/test/resources/testScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		String data=wb.getSheet(sheetname).getRow(Rownum).getCell(Cellno).getStringCellValue();
		wb.close();
		return data;
	}

}
