package register;

import DBHandler.DBConnection;
import java.sql.*;
public class RegisterDB {
	
	Admin admin=new Admin();
	public int k;
	public int register(Admin admin) {
		try {
			
			Connection con= DBConnection.connect();
			PreparedStatement ps=con.prepareStatement("insert into admin07 values (?,?,?,?,?,?)");
			ps.setString(1, admin.getUname());
			ps.setString(2, admin.getPass());
			ps.setString(3, admin.getFname());
			ps.setString(4, admin.getLname());
			ps.setString(5, admin.getEmail());
			ps.setLong(6, admin.getPhno());
			
			 k=ps.executeUpdate();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return k;
	}
}
