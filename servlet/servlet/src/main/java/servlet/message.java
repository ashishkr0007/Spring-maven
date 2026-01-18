package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class message extends HttpServlet {
	public void service(HttpServletRequest req, HttpServletResponse res ) throws IOException {
		String n= req.getParameter("name");
		PrintWriter out=res.getWriter();
		out.print("Hello "+n);
	}

}
//@Override
//protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//	String n= req.getParameter("name");
//	PrintWriter out=resp.getWriter();
//	out.print("Hello "+n);