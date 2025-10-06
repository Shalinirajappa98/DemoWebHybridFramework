package utilities;

import java.io.FileInputStream;
import java.util.Arrays;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadExcel2 {
	FileInputStream fis2;
	Workbook wb;
	public Object[][] fetchProp2() {
		try {
		fis2=new FileInputStream("./Data/Book1.xlsx");
		}catch(Exception e) {
			e.printStackTrace();
		}
		try {
			wb=WorkbookFactory.create(fis2);
		}catch(Exception e) {
			e.printStackTrace();
		}
		Sheet sheet=wb.getSheet("Sheet1");
		int rowcount=sheet.getPhysicalNumberOfRows();
		int cellcount=sheet.getRow(0).getPhysicalNumberOfCells();
		Object[][] data=new Object[rowcount-1][cellcount];		
		for(int i=1;i<rowcount;i++) {
			for(int j=0;j<cellcount;j++) {
				data[i-1][j]=sheet.getRow(i).getCell(j).getStringCellValue();
				
			}
		}
		return data;
	}
	public static void main(String[] args) {
		 ReadExcel2 readexcel2 = new ReadExcel2();
		    Object[][] data = readexcel2.fetchProp2();
		    for(int i=0;i<data.length;i++) {
		    	for(int j=0;j<2;j++) {
		    		System.out.println(data[i][j]);
		    	}
		    	 
		    }	
		    
		    System.out.println();
				}
}
