package day13;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BasicOpsDB {

	static void executeSelect(Connection con, String query) {
		
	}
	static void executeInsert(Connection con, String query, int id, String name, String address, String mobile) {
		try {
			PreparedStatement st= con.prepareStatement(query);
			st.setInt(1, id);
			st.setString(2, name);
			st.setString(3, address);
			st.setString(4, mobile);
			
			
		}catch (SQLException e) {
			System.out.println(e);
		}
	}
	
	
	
	public static void main(String[] args) throws ClassNotFoundException {
		Connection con=null;
		String url="jdbc:mysql://localhost:3306/four";
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String query=	 "select * from supplier;";
		
		
		try {
			con=DriverManager.getConnection(url,"root","dbda");
			java.sql.Statement st = con.createStatement();
			ResultSet records=st.executeQuery(query);
			while(records.next()) {
				System.out.println( ""+records.getInt(1)
									+","+ records.getString(2)
									+","+ records.getString(3)
									+","+ records.getString(4)
									);
			}
			
		}
		catch(SQLException e){
			System.out.println(e);
		}
		
	}
}
