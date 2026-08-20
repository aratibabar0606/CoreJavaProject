package JDBC;


import java.sql.*;

public class jdbcExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			
				Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "root", "");
				System.out.println("connection established..."+conn);
				
				String sql=("create table arati(id int(10) primary key, name varchar(120))");
				Statement stmt = conn.createStatement();
				stmt.executeUpdate(sql);
				System.out.println("query excuted....");
				
				
				conn.close();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	
	
	
		

	}

}
