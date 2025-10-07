package day13;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//import java.sql.
public class BasicQuery {

	public static void main(String[] args) throws ClassNotFoundException {
		Connection con=null;
		String url="jdbc:mysql://localhost:3306/four";
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String query=	 "select * from supplier;";
		
		
		try {
			con=DriverManager.getConnection(url,"root","dbda");
			java.sql.Statement st = con.createStatement();
			st.executeQuery(query);
			
		}
		catch(SQLException e){
			System.out.println(e);
		}
		
	}
	
}
