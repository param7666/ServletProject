package deleteBook;

import java.sql.Connection;
import java.sql.PreparedStatement;

import DBHandler.DBConnection;

public class DeleteBookDB {
	
	public int k;
	public int delete(String id) {
		try {
			Connection con=DBConnection.connect();
			PreparedStatement ps=con.prepareStatement("DELETE FROM book07 WHERE id=?");
			ps.setString(1, id);
			k=ps.executeUpdate();
		} catch(Exception e) {
			e.printStackTrace();
		}
		return k;
	}
}
