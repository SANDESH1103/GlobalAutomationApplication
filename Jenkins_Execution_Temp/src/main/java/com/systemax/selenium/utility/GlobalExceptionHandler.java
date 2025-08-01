package com.systemax.selenium.utility;

public class GlobalExceptionHandler {

	public static void main(String[] args) {

		// Handler globalExceptionHandler = new Handler();
		// Thread.setDefaultUncaughtExceptionHandler((UncaughtExceptionHandler)
		// globalExceptionHandler);
		// new GlobalExceptionHandler().performArithmeticOperation(10, 0);
	}

	public int performArithmeticOperation(int num1, int num2) {
		return num1 / num2;
	}
}