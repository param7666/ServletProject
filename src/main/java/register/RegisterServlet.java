package register;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/reg")
public class RegisterServlet extends HttpServlet {
	
	RegisterDB rdb=new RegisterDB();
	Admin admin=new Admin();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		admin.setUname(req.getParameter("name"));
		admin.setPass(req.getParameter("pass"));
		admin.setFname(req.getParameter("fname"));
		admin.setLname(req.getParameter("lname"));
		admin.setEmail(req.getParameter("email"));
		admin.setPhno(Long.parseLong(req.getParameter("phno")));
		int k=rdb.register(admin);
		req.setAttribute("k", k);
		RequestDispatcher rd=req.getRequestDispatcher("Register.jsp");
		rd.forward(req, res);
	}
		
}
