package com.crm.javaUtility;

import java.util.Date;

public class FetchTime {
	public String getTime() {
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		return time;
	}

}
