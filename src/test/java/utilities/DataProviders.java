package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException {
	    String path = ".\\testData\\OpenCartLoginData.xlsx"; // taking xl file from testData

	    ExcelUtility xlutil = new ExcelUtility(path); // creating an object for XLUtility

	    int totalrows = xlutil.getRowCount("Sheet1");
	    int totalcols = xlutil.getCellCount("Sheet1", 1);

	    String logindata[][] = new String[totalrows][totalcols]; // two-dimensional array to store data

	    for (int i = 1; i <= totalrows; i++) { // rows start from 1
	        for (int j = 0; j < totalcols; j++) { // columns start from 0
	            logindata[i - 1][j] = xlutil.getCellData("Sheet1", i, j);
	        }
	    }
	    return logindata; // returning two-dimensional array
	}

}
