package Example;

import java.sql.Connection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/transfer")
public class TransferServlet extends HttpServlet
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
			   int sacc = Integer.parseInt(req.getParameter("sacc"));
			   int racc = Integer.parseInt(req.getParameter("racc"));
			   double amt = Double.parseDouble(req.getParameter("amount"));
			   
			   int k = new TransferDAO().transfer(sacc, racc, amt);
			   if(k>0)
			   {
				   req.setAttribute("transfer", "Transfered Success");
				   req.getRequestDispatcher("transfer.jsp").forward(req, res);
			   }
			   
		   }
	  }
	  catch (Exception e) 
	  {
		
	}
  }
}
