package Example;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterDAO
{
  public int k = 0;
  
  public int insert(AdminBean x)
  {
	  try
	  {
		  Connection con = Connect.getcon();
		  PreparedStatement st = con.prepareStatement("insert into Bankreg values(?,?,?,?)");
		  st.setString(1, x.getFullname());
		  st.setString(2, x.getEmail());
		  st.setString(3, x.getUsername());
		  st.setString(4, x.getPass());
		   k = st.executeUpdate();
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
	  return k;
  }
}
