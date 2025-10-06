package utilities;

import org.testng.annotations.DataProvider;

public class DaataProviders {
	@DataProvider(name="list")
	public Object[][] dataprov() {
		Object[][] data= {{"aki@gmail.com","134"},
				{"123@gmail.com","134"},
				{"Avcf@gmail.com","134"},
				{"tenanta24@gmail.com","RITHU1234"},
				{"abi@gmail.com","134"},
		};
		return data;
	}

}
//dataProvider="list", dataProviderClass=DaataProviders.class
