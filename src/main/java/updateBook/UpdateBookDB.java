package updateBook;

import java.sql.*;
import DBHandler.DBConnection;
import register.Book;

public class UpdateBookDB {
	
	public String update(String id,Book book) {
		try {
			Connection con=DBConnection.connect();
			PreparedStatement ps=con.prepareStatement("update book07 set id=?,name=? ,author=?,price=?,qty=? where id=?");
			ps.setString(1, book.getId());
			ps.setString(2, book.getName());
			ps.setString(3, book.getAuthor());
			ps.setDouble(4, book.getPrice());
			ps.setInt(5, book.getQty());
			ps.setString(6, id);
			ps.executeUpdate();
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return "Book Details Updated";
	}
}
