package com.via.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class Fileutility {

	public String getdataPropertiesfile(String key) throws Exception
	{
		// Step 1 Get the Physical Representation of the Class
		
		FileInputStream fis=new FileInputStream("");
		// Step 2 Using Propoerties Class load all the Key
		Properties prop=new Properties();
		prop.load(fis);
		String data=prop.getProperty(key);
		return data;
	}
}
