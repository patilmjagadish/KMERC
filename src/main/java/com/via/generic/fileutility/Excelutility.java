package com.via.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excelutility {

	public String ExcelreadData() throws Exception
	{
		// Step 1 First get the Physical Representation of the File 
		FileInputStream fis=new FileInputStream("");
	// Step 2 get the Workbook or open
		 Workbook wb = WorkbookFactory.create(fis);
	// step 3  get the Sheet
	    Sheet sh = wb.getSheet("");
	    // Step 4 get the Row
     	    Row rw = sh.getRow(0);
     	    // Step 5 get the Cell
	  	  Cell cell = rw.getCell(0);
	  	  // Step 6 get the cell value 
	   String data = cell.getStringCellValue().toString();
	   
	    return data;
		              
		              
		
	}
	
	public void ExcelwriteData() throws Exception
	{
		// Step 1 First get the Physical Representation of the File 
		FileInputStream fis=new FileInputStream("");
	// Step 2 get the Workbook or open
		 Workbook wb = WorkbookFactory.create(fis);
	// step 3  get the Sheet
	    Sheet sh = wb.getSheet("");
	    // Step 4 get the Row
     	    Row rw = sh.getRow(0);
     	    // Step 5 get the Cell
	  	  Cell cell = rw.createCell(0);	  	  
	  	  // Step 6 set the cell value 
	                  cell.setCellValue("");
	     FileOutputStream fos=new FileOutputStream("");             
	                  wb.write(fos);
	                  wb.close();
	   
	   
		              
		              
		
	}
}
