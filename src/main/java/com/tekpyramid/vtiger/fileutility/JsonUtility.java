package com.tekpyramid.vtiger.fileutility;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {

	String path = "./TestData/ReadDataFromJSON.json";
	public String getDataFromJson(String key) throws IOException, ParseException {

		JSONParser parser = new JSONParser();
		 Object obj = parser.parse(new FileReader(path));
		 JSONObject map = (JSONObject)obj;
		 String value = map.get(key).toString();
		return value;
	}
}
