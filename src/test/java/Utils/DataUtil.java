package Utils;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataUtil {
	
	  public static Object[][] getData() throws Exception {

	        FileInputStream file =
	                new FileInputStream("src/test/resources/testdata.xlsx");

	        XSSFWorkbook workbook = new XSSFWorkbook(file);

	        XSSFSheet sheet = workbook.getSheet("Sheet1");

	        Object data[][] = new Object[1][2];

	        data[0][0] = sheet.getRow(1).getCell(0).toString();

	        data[0][1] = sheet.getRow(1).getCell(1).toString();

	        workbook.close();

	        return data;
	    }

}
