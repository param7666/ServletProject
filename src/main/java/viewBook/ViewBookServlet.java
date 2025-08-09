package viewBook;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import register.Book;
@WebServlet("/view")
public class ViewBookServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ArrayList<Book> books=new ViewBookDB().view();
		req.setAttribute("books", books);
		req.getRequestDispatcher("view.jsp").forward(req, resp);
	}
}
