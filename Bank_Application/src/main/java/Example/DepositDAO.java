package Example;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DepositDAO 
{
  public int k = 0;
  
  public int update(BankBean x)
  {
	  try
	  {
		  Connection con = Connect.getcon();
		  PreparedStatement st = con.prepareStatement("update acc set balance=balance+? where acno=?");
		  st.setDouble(1, x.getBalance());
		  st.setInt(2, x.getAcc());
		  k = st.executeUpdate();
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
	  return k;
  }
}
