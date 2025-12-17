package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "Data")
	public String[][] getAllData() throws IOException {
		String path = System.getProperty("user.dir")+"//testData//Userdata.xlsx";
		XLUtility xl = new XLUtility(path);
		
		int rowCount = xl.getRowCount("Sheet1");
		int colCount = xl.getCellCount("Sheet1", 1);
		
		String apiData[][] = new String[rowCount][colCount];
		
		// In excel, rowCount starts from 1 but column count starts from 0
		for(int row=1; row<=rowCount; row++) {
			for(int col=0; col<colCount; col++) {
				apiData[row-1][col] = xl.getCellData("Sheet1", row, col);
			}
		}
		
		return apiData;
	}
	
	@DataProvider(name = "UserNames")
	public String[] getUserNames() throws IOException {
		String path = System.getProperty("user.dir")+"//testData//Userdata.xlsx";
		XLUtility xl = new XLUtility(path);
		int rowCount = xl.getRowCount("Sheet1");
		
		String userData[] = new String[rowCount]; 
		
		for(int row=1; row<=rowCount; row++) {
			userData[row-1] = xl.getCellData("Sheet1", row, 1);
		}
		
		return userData;
	}
}
