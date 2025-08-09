package addBooks;

import register.Book;
import java.sql.*;

import DBHandler.DBConnection;

public class AddBookDB {
	
	//AddBooksServlet abs=new AddBooksServlet();
	int k;
	public int addBook(Book book) {
		try {
			Connection con=DBConnection.connect();
			PreparedStatement ps=con.prepareStatement("insert into book07 values(?,?,?,?,?)");
			ps.setString(1, book.getId());
			ps.setString(2,book.getName());
			ps.setString(3, book.getAuthor());
			ps.setDouble(4, book.getPrice());
			ps.setInt(5, book.getQty());
			
			k=ps.executeUpdate();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return k;
	}
}
