package com.systemax.selenium.action;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
//import java.sql.Statement;
import java.text.ParseException;

import javax.sql.DataSource;

import org.apache.commons.dbcp2.BasicDataSource;
import org.testng.Reporter;

import com.systemax.selenium.utility.PropertyLoader;

public class DBConnectAction {

	// final static String DB_URL2= "jdbc:oracle:thin:@(DESCRIPTION =(ADDRESS =
	// (PROTOCOL = TCP)(HOST = qaexadb-ol0i6-scan.dbsn.qavcn.oraclevcn.com)(PORT
	// = 1521))(CONNECT_DATA =(SERVER = DEDICATED)(SERVICE_NAME =
	// PDBGECQ2.dbsn.qavcn.oraclevcn.com)(FAILOVER_MODE = (TYPE = select)(METHOD
	// = basic))))";
	// final static String pdbgecu = "(jdbc:oracle:thin:@DESCRIPTION
	// =(ADDRESS=(PROTOCOL = TCP)(HOST =
	// QAEXADB-OL0I6-SCAN.DBSN.QAVCN.ORACLEVCN.COM)(PORT = 1521))(CONNECT_DATA
	// =( SERVER = DEDICATED)(SERVICE_NAME =
	// PDBGECQ2.DBSN.QAVCN.ORACLEVCN.COM)))";

	// final static String DB_URL = "jdbc:oracle:thin:@(DESCRIPTION =(ADDRESS
	// =(PROTOCOL = TCP)(HOST =
	// qaexadb-ol0i6-scan.dbsn.qavcn.oraclevcn.com)(PORT = 1521))(CONNECT_DATA =
	// (SERVER = DEDICATED)(SERVICE_NAME
	// =PDBGECQ2.dbsn.qavcn.oraclevcn.com)(FAILOVER_MODE = (TYPE = select)
	// (METHOD = basic))))";

	// final static String DB_URL = "jdbc:oracle:thin:@(DESCRIPTION =(ADDRESS
	// =(PROTOCOL = TCP)(HOST =
	// qaexadb-ol0i6-scan.dbsn.qavcn.oraclevcn.com)(PORT = 1521))(CONNECT_DATA =
	// (SERVER = DEDICATED)(SERVICE_NAME
	// =PDBGECQ2.dbsn.qavcn.oraclevcn.com)(FAILOVER_MODE = (TYPE = select)
	// (METHOD = basic))))";

	static String DB_URL = "jdbc:oracle:thin:@(DESCRIPTION =(ADDRESS =(PROTOCOL = TCP)(HOST = qaexadb-ol0i6-scan.dbsn.qavcn.oraclevcn.com)(PORT = 1521))(CONNECT_DATA = (SERVER = DEDICATED)(SERVICE_NAME =PDBGECQ2.dbsn.qavcn.oraclevcn.com)(FAILOVER_MODE = (TYPE = select)(METHOD = basic))))";

	static String DB_URL_QA = PropertyLoader.getInstance().getProperty("ORACLE_DB_URL_QA");
	static String DB_URL_UAT = PropertyLoader.getInstance().getProperty("ORACLE_DB_URL_UAT");

	final static String USER = "pcsapp";
	final static String PASS = "apppcs";
	String QUERY = "SELECT item_key FROM pcs_product_header where item_key=30019882";

	// PDBGECU =
	// (DESCRIPTION =
	// (ADDRESS = (PROTOCOL = TCP)(HOST =
	// qaexadb-ol0i6-scan.dbsn.qavcn.oraclevcn.com)(PORT = 1521))
	// (CONNECT_DATA =
	// (SERVER = DEDICATED)
	// (SERVICE_NAME = PDBGECU.dbsn.qavcn.oraclevcn.com)
	// (FAILOVER_MODE =
	// (TYPE = select)
	// (METHOD = basic)
	// )
	// )
	// )

	// select * from PCS_ORDER_TRACKING where division_key=1 and
	// order_key=12139837;
	static String getResult = "";

	public static String updateSQLQuery(String strQuery, String StrQryParameter, String searchColumnName,
			String QryType) throws InterruptedException, ParseException {

		DB_URL = DB_URL_UAT;
		System.out.println("DB_URL=> " + DB_URL);

		System.out.println("Accessing QA Database ... ");
		Reporter.log("Accessing QA Database ... ");

		try {

			Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
			System.out.println("Connection established successfully!");

//			Statement stmt = conn.createStatement();
//			int intResponse = stmt.executeUpdate(strQuery);
//			System.out.println("intResponse=> " + intResponse);
//			if (intResponse > 0) {
//				System.out.println("success");
//			} else {
//				System.out.println("stuck somewhere");
//			}
//			conn.setAutoCommit(false);
//			conn.commit();
//			stmt.close();
//			conn.close();

		} catch (SQLException e) {
			System.out.println("e=>" + e);
			e.printStackTrace();
		}
		return getResult;
	}

	public static String getQueryOutput(String strQuery, String StrQryParameter, String searchColumnName)
			throws InterruptedException, ParseException {

		System.out.println("Accessing QA Database ... ");
		Reporter.log("Accessing QA Database ... ");

		DB_URL = DB_URL_UAT;
		System.out.println("DB_URL=> " + DB_URL);

		// Open a connection
//		try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
//				Statement stmt = conn.createStatement();
//				ResultSet rs = stmt.executeQuery(strQuery);) {
//			// Extract data from result set
//			while (rs.next()) {
//				// Retrieve by column name
//				System.out.println(rs.getInt(searchColumnName));
//				getResult = String.valueOf(rs.getInt(searchColumnName));
//
//				System.out.println("getResult=> " + getResult);
//			}
//
//		} catch (SQLException e) {
//			System.out.println("e=>" + e);
//			e.printStackTrace();
//		}
		return getResult;
	}

	public static String getQueryOutput_multiple(String strQuery, String StrParameter, String searchColumnName)
			throws InterruptedException, ParseException {

		System.out.println("Accessing QA Database ... ");
		Reporter.log("Accessing QA Database ... ");

		DB_URL = DB_URL_UAT;
		System.out.println("DB_URL=> " + DB_URL);

		// Open a connection
//		try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
//				Statement stmt = conn.createStatement();
//				ResultSet rs = stmt.executeQuery(strQuery);) {
//			// Extract data from result set
//			while (rs.next()) {
//				// Retrieve by column name
//				System.out.println(rs.getInt(searchColumnName));
//				getResult = String.valueOf(rs.getInt(searchColumnName));
//
//				System.out.println("getResult=> " + getResult);
//			}
//
//		} catch (SQLException e) {
//			System.out.println("e=>" + e);
//			e.printStackTrace();
//		}
		return getResult;
	}

	public static DataSource getQueryOutput() {
		DataSource dataSource = null;
		if (dataSource == null) {
			@SuppressWarnings("resource")
			BasicDataSource ds = new BasicDataSource();
			ds.setUrl(
					"jdbc:oracle:thin:@//qaexadb-ol0i6-scan.dbsn.qavcn.oraclevcn.com:1521/PDBGECU.dbsn.qavcn.oraclevcn.com");

			ds.setUsername("pcsapp");
			ds.setPassword("apppcs");

			ds.setMinIdle(20);
			ds.setMaxIdle(25);
			dataSource = ds;
		}
		return dataSource;
	}

	public static String getQueryOutput(String strQuery, String searchColumnName)
			throws InterruptedException, ParseException {

		System.out.println("Accessing QA Database ... ");
		Reporter.log("Accessing QA Database ... ");

		// Open a connection
		// int intReponse =0;
		try {

			// ResultSet rs = stmt.executeQuery(strQuery);) {
			Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
			System.out.println("Connection established successfully!");
//
//			Statement stmt = conn.createStatement();
//
//			int intReponse = stmt.executeUpdate(strQuery);
//
//	
//
//			System.out.println("intReponse=> " + intReponse);
//			conn.setAutoCommit(false);
//			conn.commit();
//			// rs.close();
//			stmt.close();
//			conn.close();

		} catch (SQLException e) {
			System.out.println("e=>" + e);
			e.printStackTrace();
		}
		return getResult;
	}
}
