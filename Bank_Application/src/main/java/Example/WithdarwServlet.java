package Example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/withdraw")
public class WithdarwServlet  extends HttpServlet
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
			   
			   int k = new WithdrawDAO().withdrw(b);
			   if(k>0)
			   {
				   hs.setAttribute("withd", b);
				   req.getRequestDispatcher("withdraw.jsp").forward(req, res);
			   }
		   }
	   }
	   catch(Exception e)
	   {
		   e.printStackTrace();
	   }
   }
}
