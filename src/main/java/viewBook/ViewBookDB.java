package viewBook;

import java.sql.*;
import java.util.ArrayList;

import DBHandler.DBConnection;
import register.Book;

public class ViewBookDB {
	ArrayList<Book> books=new ArrayList<Book>();
	public ArrayList<Book> view() {
		try {
			Connection con=DBConnection.connect();
			PreparedStatement ps=con.prepareStatement("select * from book07");
			ResultSet rs=ps.executeQuery();
			
			if(rs.next()) {
				 Book book = new Book();
	                book.setId(rs.getString("id"));
	                book.setName(rs.getString("name"));
	                book.setAuthor(rs.getString("author"));
	                book.setPrice(rs.getDouble("price"));
	                book.setQty(rs.getInt("qty"));
	                books.add(book);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return books;
	}
}
