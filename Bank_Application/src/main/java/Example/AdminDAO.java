package Example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDAO 
{
  public AdminBean ab = null;
  
  public AdminBean login(String username,String pass)
  {
	  try
	  {
		  Connection con = Connect.getcon();
		  PreparedStatement st = con.prepareStatement("select*from Bankreg where username=? and pass=?");
		  st.setString(1, username);
		  st.setString(2, pass);
		  ResultSet ex = st.executeQuery();
		  if(ex.next())
		  {
			  ab = new AdminBean();
			  ab.setUsername(ex.getString(3));
			  ab.setPass(ex.getString(4));
		  }
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
	  return ab;
  }
}
