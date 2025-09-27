package Example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/reg")
public class RegisterServlet extends HttpServlet
{
   @Override
   protected void doPost(HttpServletRequest req,HttpServletResponse res)
   {
	   try
	   {	   
			   AdminBean b = new AdminBean();
			   b.setFullname(req.getParameter("fname"));
			   b.setEmail(req.getParameter("mail"));
			   b.setUsername(req.getParameter("name"));
			   String pwd = req.getParameter("pass");
			   String pwd1 = req.getParameter("cpass");
			   if(pwd.equals(pwd1))
			   {
				   b.setPass(pwd);
				   int k = new   RegisterDAO().insert(b);
				   
				   if(k>0)
				   {
					   HttpSession se = req.getSession();
					   se.setAttribute("sf", b);
					   req.getRequestDispatcher("Reg.jsp").forward(req, res);
				   }
			   }
			   else
			   {
				   req.setAttribute("mesg", "Passowrd Incorrect");
				   req.getRequestDispatcher("Msg.jsp").forward(req, res);
			   }
		   
	   }
	   catch(Exception e)
	   {
		   e.printStackTrace();
	   }
   }
}
