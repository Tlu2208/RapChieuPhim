package connectDB;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectDB {
	public static Connection con = null;
	public static ConnectDB instance = new ConnectDB();
	public static ConnectDB getInstance() {
		return instance;
	}
	
	public void connect() {
		String url = "jdbc:sqlserver://localhost:1433;databasename=CinemaDB;encrypt=false;trustServerCertificate=true;";
		String user = "sa";
		String pass = "Tluan2208*";
		try {
			con = DriverManager.getConnection(url, user, pass);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public static void disconnect() {
		if(con != null) {
			try {
				con.close();
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		}
	}
	
	public static Connection getConnection() {
	    try {
	        String url = "jdbc:sqlserver://localhost:1433;databaseName=CinemaDB;encrypt=false;";
	        String user = "sa";
	        String pass = "Tluan2208*";

	        // Luôn tạo connection mới -> không bị đóng bởi nơi khác
	        return DriverManager.getConnection(url, user, pass);

	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}
}
