package Example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/deposit")
public class DepositServlet extends HttpServlet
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
			   BankBean b = new BankBean();
			  
			   b.setAcc(Integer.parseInt(req.getParameter("accno")));
			   b.setBalance(Double.parseDouble(req.getParameter("amount")));
			   int k = new DepositDAO().update(b);
			   if(k>0)
			   {
				   hs.setAttribute("depo", b);
				   req.getRequestDispatcher("deposit.jsp").forward(req, res);
			   }
		   }
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
  }
}
