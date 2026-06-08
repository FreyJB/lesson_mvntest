package maventest.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

import org.apache.commons.lang.ObjectUtils;




/**
 * JDBC 工具：以 Connection → Statement → ResultSet 查詢，回傳 List&lt;Map&lt;String, String&gt;&gt;。
 */
public final class DBUtils {
	
/**
 * 取得連線
 * @param jdbcName
 * @return
 * @throws Exception
 */
    public static Connection getConnection(String jdbcName) throws Exception {
		Connection connection = null;
		try {
			DataSource ds = null;
			Context ctx = new InitialContext();

			if (ctx == null) {
				throw new Exception("無法取得伺服器環境JNDI.");
			}

			ds = (DataSource) ctx.lookup("java:comp/env/jdbc/" + jdbcName.toLowerCase());
			if (ds == null) {
				throw new Exception("無法取得伺服器的連線儲存池資源.");
			}
			connection = ds.getConnection();
			System.out.println("從連線儲存池取得:" + connection); // for test
			return connection;
		} catch (Exception ex) {
			String driver = "com.mysql.cj.jdbc.Driver";
			String dbUrl = "jdbc:mysql://localhost:3306/world?useSSL=false&serverTimezone=Asia/Taipei&characterEncoding=utf8";
			String userId = "root";
			String passWord = "123456";
			try {
				Class.forName(driver);// 1.載入JDBC Driver
				try {
					connection = DriverManager.getConnection(dbUrl, userId, passWord);// 2.建立連線
					System.out.println("取得一般連線物件:" + connection.getClass().getName()); // for test
					return connection;
				} catch (SQLException e) {
					throw new Exception("建立連線失敗", e);
				}
			} catch (ClassNotFoundException e) {
				throw new Exception("載入JDBC Driver失敗:" + driver);
			}
		}
	}

/**
 * 關閉連線
 * @param con
 */
    public static void closeConnection(Connection con) {
		if (null != con) {
			try {
				con.close();
			} catch (SQLException e) {
				System.out.println("關閉連線發生錯誤,, e:" + e.getMessage());
			}
		}

	}
    
    /**
     * 使用 Statment 查詢資料
     * @param queryString
     * @param con
     * @return
     * @throws Exception
     */
	public static List<Map<String, String>> queryDataByStatement(String queryString, Connection con) throws Exception {
			
			if (null == con) {
				throw new Exception("連線為空，請先取得連線後再操作..!");
			}
	
			Statement stmt = null;
			ResultSet rs = null;
			List<Map<String, String>> rtnList = new ArrayList<Map<String, String>>();
	
			try {
	
				stmt = con.createStatement();
				rs = stmt.executeQuery(queryString);
	
				ResultSetMetaData rsmd = rs.getMetaData();
	
				while (rs.next()) {
					Map<String, String> dataMap = new HashMap<String, String>();
					for (int i = 1; i <= rsmd.getColumnCount(); i++) {
						Object obj = rs.getObject(i);
						dataMap.put(rsmd.getColumnName(i), ObjectUtils.toString(obj, ""));
					}
					rtnList.add(dataMap);
	
				}
			} catch (Exception e) {
				throw new Exception("查詢資料發生異常, e:" + e.getMessage());
				
			} finally {
	
				if (null != rs) {
					rs.close();
				}
	
				if (stmt != null) {
					stmt.close();
				}
	
			}
			return rtnList;
		}
	
	
	/**
	 * PreparedStatement 連線
	 * @param queryString
	 * @param paramMap
	 * @param con
	 * @return
	 * @throws Exception
	 */
	public static List<Map<String, String>> queryDataByPreparedStatement(String queryString, Map<String, String> paramMap, Connection con) throws Exception {
			
			if (null == con) {
				throw new Exception("連線為空，請先取得連線後再操作..!");
			}
	
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			List<Map<String, String>> rtnList = new ArrayList<Map<String, String>>();
	
			try {
	
				pstmt = con.prepareStatement(queryString);
				rs = pstmt.executeQuery(queryString);
	
				ResultSetMetaData rsmd = rs.getMetaData();
	
				while (rs.next()) {
					Map<String, String> dataMap = new HashMap<String, String>();
					for (int i = 1; i <= rsmd.getColumnCount(); i++) {
						Object obj = rs.getObject(i);
						dataMap.put(rsmd.getColumnName(i), ObjectUtils.toString(obj, ""));
					}
					rtnList.add(dataMap);
	
				}
			} catch (Exception e) {
				throw new Exception("查詢資料發生異常, e:" + e.getMessage());
				
			} finally {
	
				if (null != rs) {
					rs.close();
				}
	
				if (pstmt != null) {
					pstmt.close();
				}
	
			}
			return rtnList;
		}

}