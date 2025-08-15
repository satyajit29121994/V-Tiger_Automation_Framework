package com.crm.vtiger.genericutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
/**
 * @author Satya
 */
public class FileUtility {
	/**
	 * This method will read data from property file and return value to the caller
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String GetDataFromProperty(String key) throws IOException {	
		FileInputStream fis = new FileInputStream("./src/test/resources/TestData/Commondata.properties");
		Properties prop= new Properties();
		prop.load(fis);
		return prop.getProperty(key);
	} 
	
}
