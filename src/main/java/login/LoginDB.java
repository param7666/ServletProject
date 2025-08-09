package login;

import DBHandler.DBConnection;
import java.sql.*;

public class LoginDB {
	
	public boolean login(String uname,String pass) {
		boolean result=false;
		try {
			Connection con=DBConnection.connect();
			PreparedStatement ps=con.prepareStatement("SELECT * FROM admin07 WHERE username = ? AND password = ?");
			ps.setString(1, uname);
			ps.setString(2, pass);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				result= true;
			} 
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return result;
	}
}
