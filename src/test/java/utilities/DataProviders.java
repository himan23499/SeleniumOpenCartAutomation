package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException{
		String path=".\\testData\\Opencart_LoginData.xlsx";
		ExcelUtils ex=new ExcelUtils(path);
		
		int rows=ex.getRowCount("Sheet1");
		int cols=ex.getCellCount("Sheet1",0);
		
		String loginData[][]=new String[rows][cols];
		
		for(int i=1;i<=rows;i++) {
			for(int j=0;j<cols;j++) {
				loginData[i-1][j]=ex.getCellData("Sheet1",i,j);
			}
		}
		return loginData;
	}
}
