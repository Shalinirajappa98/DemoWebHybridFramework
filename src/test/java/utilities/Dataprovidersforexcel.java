package utilities;

import org.testng.annotations.DataProvider;

public class Dataprovidersforexcel {
	@DataProvider(name="listexcel")
	public Object[][] dataproexcel() {
		 ReadExcel2 readexcel2 = new ReadExcel2();
		    Object[][] data = readexcel2.fetchProp2();
		   return data;
	}

}
