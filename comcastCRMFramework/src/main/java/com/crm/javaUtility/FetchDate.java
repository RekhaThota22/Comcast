package com.crm.javaUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class FetchDate {
	
public String getCurrentDate() {
	Date dobj = new Date();
	SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
	String startDate =sim.format(dobj);
	return startDate;
}
public String dateAfterThirtyDays() {
	SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
	Calendar cal = Calendar.getInstance();
	cal.add(Calendar.DAY_OF_MONTH, 30);
	String endDate = sim.format(cal.getTime());
	return endDate;
	
}
}
