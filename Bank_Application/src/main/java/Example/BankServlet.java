package Example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/bal")
public class BankServlet extends HttpServlet
{
   @Override
   protected void doPost(HttpServletRequest req,HttpServletResponse res)
   {
	   try
	   {
		   HttpSession hs = req.getSession(false);
		   if(hs==null)
		   {
			   req.setAttribute("mesg", "Session Expired");
			   req.getRequestDispatcher("Msg.jsp").forward(req, res);
		   }
		   else 
		   {
			   int acno = Integer.parseInt(req.getParameter("accno"));
			   BankBean b = new BankDAO().get(acno);
			  
			   if(b==null)
			   {
				   req.setAttribute("mesg", "Wrong Accno");
				   req.getRequestDispatcher("Msg.jsp").forward(req, res);
			   }
			   else
			   {
				 
				   hs.setAttribute("balan",b);
				   req.getRequestDispatcher("balance.jsp").forward(req, res);
			   }
		   }
	   }
	   catch(Exception e)
	   {
		   e.printStackTrace();
	   }
   }
}
