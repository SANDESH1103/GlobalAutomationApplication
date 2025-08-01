
package com.systemax.selenium.utility;

import java.io.UnsupportedEncodingException;

import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.binary.Hex;

/// ******************************************************Copyright(c)2013,Systemax
/// Inc.*All rights
/// reserved.*****************************************************/
//
//// package com.pcs.web.util;
// package com.systemax.selenium.utility;
//
// import java.beans.XMLDecoder;import java.beans.XMLEncoder;import
/// java.io.ByteArrayInputStream;import java.io.ByteArrayOutputStream;import
/// java.io.InputStream;import java.io.UnsupportedEncodingException;
//
// import javax.servlet.http.HttpServletRequest;import
/// javax.servlet.http.HttpServletResponse;
//
// import org.apache.commons.codec.DecoderException;import
/// org.apache.commons.codec.binary.Hex;import
/// org.apache.commons.validator.GenericValidator;
//
// import com.pcs.web.constants.BuildConstants;import
/// com.pcs.web.manager.PcsContext;
//
/// ***The Class CookieUtils.*/
//
public final class CookieUtils {

	/** The cookie prefix. */
	@SuppressWarnings("unused")
	private static String cookiePrefix = null;

	/**
	 * Instantiates a new cookie utils.
	 */
	private CookieUtils() {
		// private
	}

	/**
	 * Gets the cookie name.
	 *
	 * @param name
	 *            the name
	 *
	 * @return the cookie name
	 */
	// public static String getCookieName(final String name) {
	//
	// if (!GenericValidator.isBlankOrNull(name) && name.startsWith("_nho")) {
	// return name;
	// } else {
	// return getCookiePrefix() + name;
	// }
	//
	// }

	/**
	 * Gets the cookie prefix.
	 *
	 * @return the cookie prefix
	 */
	// private static String getCookiePrefix() {
	// if (GenericValidator.isBlankOrNull(cookiePrefix)) {
	// cookiePrefix =
	// PcsContext.getConfigurationManager().getString("web.cookie.prefix");
	// }
	//
	// boolean prodBuild = "true"
	// .equalsIgnoreCase(PcsContext.getConfigurationManager().getString(BuildConstants.PRODUCTION_BUILD));
	//
	// if (prodBuild) {
	// return cookiePrefix;
	// } else {
	// return cookiePrefix + "test-";
	// }
	//
	// }

	/**
	 * Gets the cookie value.
	 *
	 * @param request
	 *            the request
	 * @param name
	 *            the name
	 *
	 * @return the cookie value
	 */
	// public static String getCookieValue(final HttpServletRequest request,
	// final String name) {
	//
	// if (request == null) {
	// return null;
	// }
	//
	// Cookie[] cookies = request.getCookies();
	// if (cookies == null) {
	// return null;
	// }
	//
	// for (Cookie cookie : cookies) {
	// if (getCookieName(name).equals(cookie.getName())) {
	// return cookie.getValue();
	// }
	// }
	//
	// return null;
	// }

	/**
	 * Delete cookie.
	 *
	 * @param resp
	 *            the resp
	 * @param name
	 *            the name
	 */
	// public static void deleteCookie(final HttpServletResponse resp, final
	// String name) {
	// setCookie(resp, name, "", 0);
	// }

	/**
	 * Sets the cookie.
	 *
	 * @param resp
	 *            the resp
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 */
	// public static void setCookie(final HttpServletResponse resp, final String
	// name, final String value) {
	//
	// // by default save for 30 days
	// setCookie(resp, name, value, 30 * 24 * 60 * 60);
	// }

	/**
	 * Sets the cookie.
	 *
	 * @param resp
	 *            the resp
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 * @param expire
	 *            the expire
	 */
	// public static void setCookie(final HttpServletResponse resp, final String
	// name, final String value,
	// final int expire) {
	//
	// setCookie(resp, name, value, expire, false);
	// }

	/**
	 * Sets the cookie.
	 *
	 * @param resp
	 *            the resp
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 * @param expire
	 *            the expire
	 * @param isAutoLogin
	 *            the is auto login
	 */
	// public static void setCookie(final HttpServletResponse resp, final String
	// name, final String value,
	// final int expire, final boolean isAutoLogin) {
	//
	// Cookie cookie = new Cookie(getCookieName(name), value);
	// cookie.setMaxAge(expire);
	// cookie.setPath("/");
	// if (PcsContext.getRequest() != null &&
	// PcsContext.getRequest().getScheme().equalsIgnoreCase("https")
	// && !isAutoLogin) {
	// cookie.setSecure(true);
	// }
	// if (!resp.isCommitted()) {
	// resp.addCookie(cookie);
	// }
	// }

	/**
	 * Escape cookie value.
	 *
	 * @param value
	 *            the value
	 *
	 * @return the string
	 */
	// public static String escapeCookieValue2(final String value) {
	//
	// if (value == null) {
	// return null;
	// }
	//
	// String escaped = value;
	// escaped = escaped.replace("%", "%25");
	// escaped = escaped.replace(" ", "%20");
	// escaped = escaped.replace(",", "%2C");
	// escaped = escaped.replace(";", "%3B");
	// escaped = escaped.replace("-", "%2D");
	// escaped = escaped.replace(":", "%3A");
	// return escaped;
	// }

	/**
	 * Unescape cookie value.
	 *
	 * @param value
	 *            the value
	 *
	 * @return the string
	 */
	// public static String unescapeCookieValue2(final String value) {
	//
	// if (value == null) {
	// return null;
	// }
	// String unescaped = value;
	// unescaped = unescaped.replace("%3A", ":");
	// unescaped = unescaped.replace("%2D", "-");
	// unescaped = unescaped.replace("%3B", ";");
	// unescaped = unescaped.replace("%2C", ",");
	// unescaped = unescaped.replace("%20", " ");
	// unescaped = unescaped.replace("%25", "%");
	// return unescaped;
	// }

	/**
	 * Accepts an array of cookies to parse through, seeking for the name you
	 * provide in the second parameter of the method definition.
	 *
	 * @param oCookies
	 *            The array of cookies retrieved from the Response object
	 * @param sCookieName
	 *            The name of the specific cookie you are looking for
	 *
	 * @return The cookie value
	 */
	// public static String getCookieValue(final Cookie[] oCookies, final String
	// sCookieName) {
	// String sResult = null;
	// if (oCookies != null) {
	// int cookiesLength = oCookies.length;
	// for (int i = 0; i < cookiesLength; i++) {
	// if (oCookies[i].getName().equals(getCookieName(sCookieName))) {
	// sResult = oCookies[i].getValue();
	// break;
	// }
	// }
	// }
	// return sResult;
	// }

	/**
	 * Builds the xml.
	 *
	 * @param o
	 *            the o
	 *
	 * @return the string
	 */
	// public static String buildXml(final Object o) {
	// ByteArrayOutputStream out = new ByteArrayOutputStream();
	// XMLEncoder encoder = null;
	//
	// try {
	// encoder = new XMLEncoder(out);
	// encoder.writeObject(o);
	// } finally {
	// encoder.close();
	// }
	//
	// return out.toString().replace("\n", "");
	// }

	/**
	 * Builds the object.
	 *
	 * @param inputString
	 *            the input string
	 *
	 * @return the object
	 */
	// public static Object buildObject(final String inputString) {
	// InputStream in = new ByteArrayInputStream(inputString.getBytes());
	// Object out = null;
	// XMLDecoder decoder = null;
	//
	// try {
	// decoder = new XMLDecoder(in);
	// out = decoder.readObject();
	// } finally {
	// decoder.close();
	// }
	//
	// return out;
	// }

	/**
	 * Encode.
	 *
	 * @param value
	 *            the value
	 *
	 * @return the char[]
	 *
	 * @throws UnsupportedEncodingException
	 *             the unsupported encoding exception
	 */
	public static char[] encode(final String value) throws UnsupportedEncodingException {

		String valueToConvert = value;
		if (valueToConvert == null) {
			valueToConvert = "";
		}

		return Hex.encodeHex(valueToConvert.getBytes("UTF-8"));
	}

	/**
	 * Encode.
	 *
	 * @param value
	 *            the value
	 *
	 * @return the char[]
	 *
	 * @throws UnsupportedEncodingException
	 *             the unsupported encoding exception
	 */
	public static char[] encode(final double value) throws UnsupportedEncodingException {
		return encode(String.valueOf(value));
	}

	/**
	 * Encode.
	 *
	 * @param value
	 *            the value
	 *
	 * @return the char[]
	 *
	 * @throws UnsupportedEncodingException
	 *             the unsupported encoding exception
	 */
	public static char[] encode(final long value) throws UnsupportedEncodingException {
		return encode(String.valueOf(value));
	}

	/**
	 * Encode.
	 *
	 * @param value
	 *            the value
	 *
	 * @return the char[]
	 *
	 * @throws UnsupportedEncodingException
	 *             the unsupported encoding exception
	 */
	public static char[] encode(final int value) throws UnsupportedEncodingException {
		return encode(String.valueOf(value));
	}

	/**
	 * Decode.
	 *
	 * @param value
	 *            the value
	 *
	 * @return the string
	 *
	 * @throws UnsupportedEncodingException
	 *             the unsupported encoding exception
	 * @throws DecoderException
	 *             the decoder exception
	 */
	public static String decode(final String value) throws DecoderException, UnsupportedEncodingException {

		if (value == null) {
			return "";
		}

		return new String(Hex.decodeHex(value.toCharArray()), "UTF-8");

	}

}
