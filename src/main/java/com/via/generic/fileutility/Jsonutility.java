package com.via.generic.fileutility;

import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;


import com.google.gson.JsonObject;

public class Jsonutility {
	public String getDataFromJsonfile(String key) throws Exception
	{
		FileReader fr=new FileReader("");
		JSONParser parser=new JSONParser();
		              Object obj = parser.parse(fr);
		              JSONObject map=(JSONObject)obj;
		 	         String data = (String) map.get(key);
		                return data;
	}
}
