package Example;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CloseDAO
{
  public int k = 0;
  
  public int close(int acno)
  {
	  try
	  {
		  Connection con = Connect.getcon();
		  PreparedStatement st = con.prepareStatement("delete from acc where acno=?");
		  st.setInt(1, acno);
		  k = st.executeUpdate();
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
	  return k;
  }
}
