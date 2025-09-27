package Example;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransferDAO 
{
 public int k = 0;
 
 public int transfer(int sacc,int racc,double amount)
 {
	 try
	 {
		 Connection con = Connect.getcon();
		 PreparedStatement st = con.prepareStatement("update acc set balance=balance-? where acno=?");
		 PreparedStatement st1 = con.prepareStatement("update acc set balance=balance+? where acno=?");
		 st.setDouble(1, amount);
		 st.setInt(2, sacc);
		 int k1 = st.executeUpdate();
		 if(k1>0)
		 {
		 st1.setDouble(1,amount);
		 st1.setInt(2,racc);
		 k = st.executeUpdate();
		 } 
		 
	 }
	 catch(Exception e)
	 {
		 e.printStackTrace();
	 }
	 return k;
 }
}
