package com.systemax.selenium.utility;

import java.io.File;
import java.io.IOException;
import java.util.Properties;

public class PropertyLoader {

	private static final String RESOURCE_FOLDER = "src/main/resources";
	private Properties props;
	private static PropertyLoader me;

	public static PropertyLoader getInstance() {
		if (me == null) {
			initialize();
		}
		return me;
	}

	private static synchronized void initialize() {
		if (me == null) {
			me = new PropertyLoader();
		}
	}

	private PropertyLoader() {
		try {
			props = new Properties();
			loadAllPropertiesFiles();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void loadAllPropertiesFiles() throws IOException {
		// List all property files in the src/main/resources folder
		File resourceFolder = new File(RESOURCE_FOLDER);
		File[] propertyFiles = resourceFolder.listFiles((dir, name) -> name.endsWith(".properties"));

		if (propertyFiles != null) {
			for (File propertyFile : propertyFiles) {
				String fileName = propertyFile.getName();
				load(fileName);
			}
		}
	}

	public synchronized void load(final String propFile) throws IOException {
		Properties localProps = new Properties();
		localProps.load(PropertyLoader.class.getResourceAsStream("/" + propFile));

		props.putAll(localProps);
	}

	public String getProperty(final String key, final String defaultValue) {
		String value = "";
		try {
			if (props != null && key != null && !key.trim().isEmpty()) {
				value = props.getProperty(key, defaultValue);
			}
		} catch (Throwable e) {
			e.printStackTrace();
		}
		return value;
	}

	public String getProperty(final String key) {
		return getProperty(key, "");
	}
}
