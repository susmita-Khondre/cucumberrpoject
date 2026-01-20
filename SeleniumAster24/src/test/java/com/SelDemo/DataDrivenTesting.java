package com.SelDemo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenTesting {


	@Test(dataProvider="validpincode")
	public void productWithValidPincode(String cityName,String pincode) {
		
	System.out.println("valid Pincodes: "+pincode);
	
	}
	
	@DataProvider(name="validpincode")
	public Object[][] pincodes(){
		
		Object [][] pincodes= {{"pune","875649",},{"thane","387463"},{"Sangavi","87638"}};
		
		return pincodes;
		
	}
	

	}
	

