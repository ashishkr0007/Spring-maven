package noXml.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/register")
public class formRegister extends HttpServlet {
  @Override
protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	  String name= req.getParameter("name");
	  String email= req.getParameter("email");
	  
	  PrintWriter out = resp.getWriter();
	  out.print("Your Name " +name);
	  out.print("Email " + email);
	  
	  
	  System.out.print("Your Name " +name);
	  System.out.print("Email " + email);
}
}
