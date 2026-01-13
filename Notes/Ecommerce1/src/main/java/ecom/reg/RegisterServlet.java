package ecom.reg;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import ecom.dao.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet 
{
//	public void service(ServletRequest req,ServletResponse resp)
//	{
//		String method=req.getMethod();
//		if(method.equals("post"))
//		{
//			doPost(req,resp);
//		}else if(method.equals("get"))
//		{
//			doGet(req,resp);
//		}
//	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{	
		   PrintWriter out=response.getWriter();
			String phone=request.getParameter("phone");
			String pwd=request.getParameter("pwd");
			String email=request.getParameter("email");
			String gender=request.getParameter("gender");
			String address=request.getParameter("address");
			DAO dao=new DAO();
			if(dao.doRegister(phone, pwd, email, gender, address))
			{
				 response.sendRedirect("register.jsp?msg=RegistrationSuccessfull");
			}else 
			{
				response.sendRedirect("register.jsp?msg=RegistrationFailed");
			}
	}
}
