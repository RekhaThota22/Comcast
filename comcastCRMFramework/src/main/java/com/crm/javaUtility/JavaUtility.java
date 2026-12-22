package com.crm.javaUtility;

import java.util.Random;

public class JavaUtility {
	public int createRandomInteger(int number) {
		int randInt;
		Random rand = new Random();
		randInt = rand.nextInt(number);
		return randInt;
	}
}
