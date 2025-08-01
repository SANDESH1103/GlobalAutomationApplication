package com.systemax.selenium.utility;

import java.util.Properties;

public class SetSystemProperties {
	public static void main(String[] args) {
		Properties systemProperties = System.getProperties();
		systemProperties = System.getProperties();
		systemProperties.setProperty("-Doracle.jdbc.fanEnabled", "false");
		System.setProperty("oracle.jdbc.fanEnabled", "false");
		System.out.print("-Doracle.jdbc.fanEnabled==> " + System.getProperty("-Doracle.jdbc.fanEnabled"));
	}
}
