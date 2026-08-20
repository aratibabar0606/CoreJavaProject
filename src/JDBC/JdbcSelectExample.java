package JDBC;

import java.sql.*;

public class JdbcSelectExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			Connection c = JdbcConnection.getcon();
			Statement s = c.createStatement();
			
			String sql="select ename,sal from  emp";
			
			ResultSet rs = s.executeQuery(sql);
			
			while(rs.next()) {
				System.out.println("name="+rs.getString("ename")+"sal="+rs.getFloat("sal"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}

class JdbcConnection{
	public static Connection conn=null;
	public static Connection getcon() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/employee";
			String user="root";
			String password=null;
			
			conn=DriverManager.getConnection(url, user, password);
			System.out.println("Connection created=");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	
		return conn;
		
	}
}
