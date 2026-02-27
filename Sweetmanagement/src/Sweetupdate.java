import java.sql.*;

public class Sweetupdate {
	public static void usweet()throws Exception{
		String url="jdbc:mysql://localhost:3306/taste";
		String username="root";
		String password="1234";
		String query= "update sweet set sweetname= 'kanjukatli' where sweetid=45";
        Connection con =DriverManager.getConnection(url, username, password);
        PreparedStatement ps =con.prepareStatement(query);
        ps.executeUpdate();
        con.close();
	}
        public static void main(String [] args)throws Exception{
        usweet();
        }
}
