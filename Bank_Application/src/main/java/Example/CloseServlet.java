package Example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/close")
public class CloseServlet extends HttpServlet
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
			   int accno = Integer.parseInt(req.getParameter("accno"));
			   int k = new CloseDAO().close(accno);
			   if(k>0)
			   {
				   req.setAttribute("close", "Successfully Closed..");
				   req.getRequestDispatcher("close.jsp").forward(req, res);
			   }
		   }
	  }
	  catch(Exception e)
	  {
		e.printStackTrace();  
	  }
  }
}
