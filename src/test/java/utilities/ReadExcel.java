package utilities;


import java.io.FileNotFoundException;
import java.io.FileInputStream;  
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadExcel {
FileInputStream fis;
Workbook wb;
public String fetchProperty(String sheetname,int rownum,int cellnum) {
	try {
		fis=new FileInputStream("./Data/Book1.xlsx");
	} catch (FileNotFoundException e) {
		
		e.printStackTrace();
	}
	
	try {
	    wb = WorkbookFactory.create(fis);
	} catch (Exception e) {
	    e.printStackTrace();
	}
   Sheet sheet=wb.getSheet(sheetname);
   Row row=sheet.getRow(rownum);
   Cell cell=row.getCell(cellnum);
   String data=cell.getStringCellValue();
   return data;
   
	}
public static void main(String[] args) {
	ReadExcel excel=new ReadExcel();
	String data=excel.fetchProperty("Sheet1", 3, 1);
	System.out.println(data);
}
}


