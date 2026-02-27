import java.sql.*;
public class Sweetcreate {
	public static void csweet()throws Exception{
		String url="jdbc:mysql://localhost:3306/taste";
		String username="root";
		String password="1234";
		String query= "insert into sweet values(?,?,?)";
        Connection con =DriverManager.getConnection(url, username, password);
        PreparedStatement ps =con.prepareStatement(query);
        ps.setInt(1, 45);
        ps.setString(2, "mysorepak");
        ps.setInt(3, 100);
        ps.executeUpdate();
        con.close();
	}
        public static void main(String [] args)throws Exception{
        csweet();
	}

}
