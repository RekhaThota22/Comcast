package com.crm.fileUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtilty {
  public String getDataFromPropertyFile(String Key) throws Exception {
	  FileInputStream fi = new FileInputStream("./configAppData/comm_data.properties");
	  Properties pObj = new Properties();
	  pObj.load(fi);
	  String data = pObj.getProperty(Key);
	return data;
}
}
