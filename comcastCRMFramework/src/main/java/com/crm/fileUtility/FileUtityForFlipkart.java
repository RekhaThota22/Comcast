package com.crm.fileUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtityForFlipkart {
 public String readDataFromFile(String key) throws Exception {
	 FileInputStream fi = new FileInputStream("./configAppData/Filpkart.properties");
	 String data ="";
	 Properties pObj = new Properties();
	 pObj.load(fi);
	 data = pObj.getProperty(key);
	return data;
 }
}
