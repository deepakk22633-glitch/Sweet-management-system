import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Sweetdelete {
	public static void dsweet()throws Exception{
		String url="jdbc:mysql://localhost:3306/taste";
		String username="root";
		String password="1234";
		String query= "delete from sweet where sweetid";
        Connection con =DriverManager.getConnection(url, username, password);
        PreparedStatement ps =con.prepareStatement(query);
        ps.executeUpdate();
        con.close();
	}
        public static void main(String [] args)throws Exception{
        dsweet();
	}
}

