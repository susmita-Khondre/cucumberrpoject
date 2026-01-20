package com.SelDemo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class datadrivendemo {
@Test(dataProvider="pincodes")
	public Object[][] productWithValidPincodes() {
	Object[][]pincodes=readExcel();
		return pincodes;

	}


	@DataProvider(name="pincodes")
	public Object[][] readExcel() {
		Object[][]data=null;
		
		try {
			FileInputStream fis = new FileInputStream("C:/Users/PRAVIN/Desktop/Levis_Myntra_Pincodes.xlsx");
			Workbook book = new XSSFWorkbook(fis);
			Sheet sheet = book.getSheet("Levi's Myntra Pincodes");
			int lastrow=sheet.getLastRowNum(); 
			
           data =new Object [lastrow][2];
			for (int i = 1; i < sheet.getLastRowNum(); i++) {
				Row row = sheet.getRow(i);
				for (int j = 0; j < row.getLastCellNum(); j++) {
					Cell cell = row.getCell(j);

					switch (cell.getCellType()) {
					case STRING:
						data[i-1][j]=cell.getStringCellValue();
						

						break;

					case NUMERIC:
						data[i-1][j]=cell.getStringCellValue();
						
						break;
					}

				}
				System.out.println();
			}

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return data;
	}
	

}
