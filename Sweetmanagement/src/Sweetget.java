import java.sql.*;

public class Sweetget {
	public static void gfood() throws Exception{
		String url ="jdbc:mysql://localhost:3306/taste";
		String username ="root";
		String password = "1234";
		String query = "select * from sweet";
		Connection con = DriverManager.getConnection(url,username,password);
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(query);
		while(rs.next()){
			System.out.println("Food id :"+ rs.getInt(1));
			System.out.println("Food name :"+rs.getString(2));
		}
		con.close();
	}

	public static void main(String [] args) throws Exception{ 
		gfood();
}

}
