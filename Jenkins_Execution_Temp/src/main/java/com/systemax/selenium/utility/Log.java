package com.systemax.selenium.utility;

//import org.apache.logging.log4j.LogManager;import org.apache.logging.log4j.Logger;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// TODO: Auto-generated Javadoc
/**
 * The Class Log.
 */
public class Log {

	/** The Log. */
	// private static Logger Log =LogManager.getLogger(Log.class.getName());

	private static final Logger logger = LogManager.getLogger(Log.class);

	// private static org.slf4j.Logger logger =
	// LoggerFactory.getLogger(LogWeb.class);

	/**
	 * Start test case.
	 *
	 * @param sTestCaseName
	 *            the s test case name
	 */
	public static void startTestCase(String sTestCaseName) {
		Log.info("****************************************************************************************");
		Log.info("****************************************************************************************");
		Log.info("$$$$$$$$$$$$$$$$$$$$$                 " + sTestCaseName + "       $$$$$$$$$$$$$$$$$$$$$$$$$");
		Log.info("****************************************************************************************");
		Log.info("****************************************************************************************");
	}

	/**
	 * End test case.
	 *
	 * @param sTestCaseName
	 *            the s test case name
	 */
	public static void endTestCase(String sTestCaseName) {
		Log.info("XXXXXXXXXXXXXXXXXXXXXXX             " + "-E---N---D-" + "             XXXXXXXXXXXXXXXXXXXXXX");
		Log.info("X");
		Log.info("X");
		Log.info("X");
		Log.info("X");
	}

	/**
	 * Info.
	 *
	 * @param message
	 *            the message
	 */
	public static void info(String message) {
		logger.info(message);
	}

	/**
	 * Warn.
	 *
	 * @param message
	 *            the message
	 */
	public static void warn(String message) {
		logger.warn(message);
	}

	/**
	 * Error.
	 *
	 * @param message
	 *            the message
	 */
	public static void error(String message) {
		logger.error(message);
	}

	/**
	 * Fatal.
	 *
	 * @param message
	 *            the message
	 */
	public static void fatal(String message) {
		logger.fatal(message);
	}

	/**
	 * Debug.
	 *
	 * @param message
	 *            the message
	 */
	public static void debug(String message) {
		logger.debug(message);
	}
}