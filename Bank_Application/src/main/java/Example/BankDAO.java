package Example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BankDAO 
{
  public BankBean k = null;
  
  public BankBean get(int acno)
  { 
	  try
	  {
		  Connection con = Connect.getcon();
		  PreparedStatement st = con.prepareStatement("select*from acc where acno=?");
		  st.setInt(1, acno);
		  
		  ResultSet ex = st.executeQuery();
		  if(ex.next())
		  {
			  k = new BankBean();
			  k.setAcc(ex.getInt(1));
			  k.setName(ex.getString(2));
			  k.setPhno(ex.getLong(3));
			  k.setAdd(ex.getString(4));
			  k.setBalance(ex.getDouble(5));
		  }
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
	  return k;
  }
}
