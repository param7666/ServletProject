package addBooks;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import register.Book;
@WebServlet("/add")
public class AddBooksServlet extends HttpServlet {
	
	Book book=new Book();
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		book.setId(req.getParameter("bid"));
		book.setName(req.getParameter("name"));
		book.setAuthor(req.getParameter("aut"));
		book.setPrice(Double.parseDouble(req.getParameter("price")));
		book.setQty(Integer.parseInt(req.getParameter("qty")));
		
		int k= new AddBookDB().addBook(book);
		req.setAttribute("k", k);
		req.getRequestDispatcher("add.jsp").forward(req, resp);
	}
}
