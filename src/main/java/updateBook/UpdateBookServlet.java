package updateBook;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import register.Book;
@WebServlet("/upd")
public class UpdateBookServlet extends HttpServlet {
	
	Book book=new Book();
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String oldid=req.getParameter("obid");
		book.setId(req.getParameter("nbid"));
		book.setName(req.getParameter("name"));
		book.setAuthor(req.getParameter("aut"));
		book.setPrice(Double.parseDouble(req.getParameter("price")));
		book.setQty(Integer.parseInt(req.getParameter("qty")));
		String result=new UpdateBookDB().update(oldid, book);
		req.setAttribute("result", result);
		req.getRequestDispatcher("update.jsp").forward(req, resp);
		
	}
}
