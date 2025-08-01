package com.systemax.selenium.utility;

import java.util.HashMap;
import java.util.Map;

public class ColorNamesFinder {
	// Predefined color names and their RGB values
	private static final Map<String, int[]> COLORS = new HashMap<>();

	static {
		COLORS.put("Red", new int[] { 255, 0, 0 });
		COLORS.put("Green", new int[] { 0, 255, 0 });
		COLORS.put("Blue", new int[] { 0, 0, 255 });
		COLORS.put("Yellow", new int[] { 255, 255, 0 });
		COLORS.put("Cyan", new int[] { 0, 255, 255 });
		COLORS.put("Magenta", new int[] { 255, 0, 255 });
		COLORS.put("Orange", new int[] { 255, 165, 0 });
		COLORS.put("Purple", new int[] { 128, 0, 128 });
		COLORS.put("Brown", new int[] { 139, 69, 19 });
		COLORS.put("Pink", new int[] { 255, 192, 203 });
		COLORS.put("Seafoam", new int[] { 159, 226, 191 });
		COLORS.put("Gray", new int[] { 128, 128, 128 });
		COLORS.put("Black", new int[] { 0, 0, 0 });
		// Add more color names and values as needed
	}

	public static String findClosestColorName(int r, int g, int b) {
		String closestColorName = null;
		int closestColorDistance = Integer.MAX_VALUE;

		for (Map.Entry<String, int[]> entry : COLORS.entrySet()) {
			String colorName = entry.getKey();
			int[] colorValue = entry.getValue();
			int colorDistance = getColorDistance(r, g, b, colorValue[0], colorValue[1], colorValue[2]);

			if (colorDistance < closestColorDistance) {
				closestColorDistance = colorDistance;
				closestColorName = colorName;
			}
		}

		return closestColorName;
	}

	private static int getColorDistance(int r1, int g1, int b1, int r2, int g2, int b2) {
		int dr = r1 - r2;
		int dg = g1 - g2;
		int db = b1 - b2;
		return dr * dr + dg * dg + db * db;
	}
}