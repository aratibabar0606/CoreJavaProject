package JDBC;
import java.sql.*;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Types;

public class PreparedStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "root", "");2
			System.out.println("connection establish");
			
//-----------------------------------------------------Prepare stmt---------------------------------------------------------
//		    java.sql.PreparedStatement ps = conn.prepareStatement("select*from emp where empno=? and ename=? and job=?");
//			  ps.setInt(1,7369);
//			  ps.setString(2,"SMITH");
//			  ps.setString(3,"CLERK" );
//			  ResultSet rs = ps.executeQuery();	
//			  
//			  while(rs.next()) {
//				  System.out.println("empid= "+rs.getInt("empno")+"     ename= "+rs.getString("ename")+"      job= "+rs.getString("job"));
//			  }
//			  
			  
			  
//---------------------------------------------------Prepare(procodure-call)----------------------------------------------------
//				CallableStatement cs = conn.prepareCall("{call emp(?,?)}");
//				cs.setInt(1, 10);
//				cs.registerOutParameter(2,Types.VARCHAR);
//				cs.execute();
//				
//				System.out.println(cs.getString(2));
//			
//CallableStatement cs = conn.prepareCall("{call GetStudentDetails()}");
//
//			
//			ResultSet rs = cs.executeQuery();
//
//			
//			if (rs.next()) {
//			    
//			    System.out.println("ID = " + rs.getInt("StudentId"));
//			    System.out.println("Name = " + rs.getString("StudentName"));
//			} else {
//			    System.out.println("No data returned from procedure.");
//			}
			
			
			
		conn.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
