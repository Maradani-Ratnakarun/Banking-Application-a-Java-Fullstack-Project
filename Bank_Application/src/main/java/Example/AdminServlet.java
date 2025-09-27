package Example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/login")
public class AdminServlet extends HttpServlet
{

	@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res)
	{
		try
		{		
			String username = req.getParameter("name");
			String pass = req.getParameter("pass");
			AdminBean b = new AdminDAO().login(username, pass);
			
			if(b==null)
			{
				req.setAttribute("mesg", "Login Failed");
				req.getRequestDispatcher("Msg.jsp").forward(req, res);
			}
			else
			{
				HttpSession hs = req.getSession();
				hs.setAttribute("sfi", b);
				req.getRequestDispatcher("login.jsp").forward(req, res);
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
