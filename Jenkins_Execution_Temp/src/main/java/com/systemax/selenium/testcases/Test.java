package com.systemax.selenium.testcases;

import java.io.IOException;
import java.io.InputStreamReader;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Test {
	public static void main(String[] args) throws IOException {
		
//
//		ArrayList<String> timeList = new ArrayList<String>();
//		// DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd
//		// HH:mm:ss");
//
//		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy h:mm a z");
//		ZoneId istZoneId = ZoneId.of("Asia/Kolkata");
//		// ZoneId istZoneId = ZoneId.of("America/New_York");
//		// ZoneId etZoneId = ZoneId.of("America/New_York");
//		ZoneId etZoneId = ZoneId.of("Europe/Amsterdam");
//
//		String strDateformat = "12/18/2024 05:06 AM Asia/Kolkata";
//		// Get current time in IST
//
//		// ZonedDateTime nowInIst = ZonedDateTime.now(istZoneId);
//
//		ZonedDateTime nowInIst = ZonedDateTime.parse(strDateformat, formatter);
//		// Convert IST to ET
//		// ZonedDateTime nowInEt = nowInIst.withZoneSameInstant(etZoneId);
//		System.out.println("Current India time ---> " + nowInIst.format(formatter));
//		// System.out.println("Current ET time ---> " +
//		// nowInEt.format(formatter));
//		timeList.add(String.valueOf(nowInIst.minusMinutes(1).format(formatter)));
//		for (int i = 0; i <= 2; i++) {
//			timeList.add(String.valueOf(nowInIst.plusMinutes(i).format(formatter)));
//		int[] list= {5,8,5,5,4,7};
//		 int[] result = new int[list.length];
//
//		   for (int i = 0, j = result.length - 1; i < list.length; i++, j--) {
//		      result[j] = list[i];
//		   }
//		   
//		   System.out.println("Result -->"+ result.length);
//		   
//		   for (int i = 0; i < result.length; i++) {
//			System.out.println("result[i]-----------> "+result[i]);
//		}
		   
		   InputStreamReader cin = null;

		      try {
		         cin = new InputStreamReader(System.in);
		         System.out.println("Enter characters, 'q' to quit.");
		         char c;
		         do {
		            c = (char) cin.read();
		            System.out.print(c);
		         } while(c != 'q');
		      }finally {
		         if (cin != null) {
		            cin.close();
		         }
		      }
		//}
	}
}
