package jdbc_demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcDemo {
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		JdbcDemo jd = new JdbcDemo();
//		jd.redirveData();
//		jd.updateData();
//		jd.insertDataPrePare();
		jd.deleteData();
	}
	public void redirveData() throws SQLException, ClassNotFoundException {
		String url = "jdbc:mysql://localhost:3306/test_user";
		String uname = "root";
		String pass="Pandi@0602";
		String query="select * from user";
		
		Connection con = DriverManager.getConnection(url, uname, pass);
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(query);
		
		while(rs.next()) {
			String userData = rs.getInt(1) + rs.getString(2) + rs.getString(3);
			System.out.println(userData);
		}
		st.close();
		con.close();
	}
	private void updateData() throws SQLException {

		String url = "jdbc:mysql://localhost:3306/test_user";
		String username = "root";
		String pass = "Pandi@0602";
		String query = "update user set salary = 15000 where id=1";
		
		Connection con = DriverManager.getConnection(url, username, pass);
		
		Statement st = con.createStatement();
		int rows = st.executeUpdate(query);
		System.out.println("Number of rows affected " + rows);
		st.close();
		con.close();
	}
	private void insertDataPrePare() throws SQLException {
		String url = "jdbc:mysql://localhost:3306/test_user";
		String uname = "root";
		String pass = "Pandi@0602";
		
		
		String name="saranya";
		String salary="25000";
		
		String query = "insert into user values (?,?,?)";
		
		Connection con = DriverManager.getConnection(url, uname, pass);
		
		PreparedStatement pst = con.prepareStatement(query);
		pst.setInt(1,3);
		pst.setString(2,name);
		pst.setString(3,salary);
		
		int rows = pst.executeUpdate();
		System.out.println("number of rows affected " + rows);
		con.close();
		
	}
	private void deleteData() throws SQLException {

		String url = "jdbc:mysql://localhost:3306/test_user";
		String uname = "root";
		String pass = "Pandi@0602";
		int emp_id=2;
		String query="delete from user where id = " + emp_id;
		
		Connection con = DriverManager.getConnection(url, uname, pass);
		Statement st = con.createStatement();
		int rows = st.executeUpdate(query);
		System.out.println("Number of rows affected " + rows);
		
		st.close();
		con.close();
		
	}


}
