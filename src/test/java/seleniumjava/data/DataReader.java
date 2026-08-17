package seleniumjava.data;


import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	
	public List<HashMap<String,String>> getJsonDataToMap(String filePath) throws IOException {
		
		
		//reading (json to string)- we have inbuilt dependencies-FileUtils.
		//and we need to send file as an argument so new file of - 
		
		// .readFileTo String (whole cut ) which means it is getting deprecated boz in the newest method they did is apart from 1st arument when it is trynug to read json file to string it is also asking in what encoding format you are trying to write the string 
		//so that deprecated error will be gone 
		String jsonContent = FileUtils.readFileToString(new File (filePath),StandardCharsets.UTF_8);
		
		
		//String to HashMap - new dependencies called - Jackson Databind - this one of the dependencies which will help to convert json(String Content) to hashmap
		//for convertng we have class called ObjectMapper
		
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		return data;
		

		
		//data is a list with 2 arguments  {map , map1}
}
}
