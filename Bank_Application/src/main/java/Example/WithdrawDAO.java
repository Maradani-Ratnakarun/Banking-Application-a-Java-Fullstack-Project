package Example;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class WithdrawDAO 
{
    public int k = 0;

    public int withdrw(BankBean x) 
    {
        try 
        {
            Connection con = Connect.getcon();
            PreparedStatement st = con.prepareStatement("UPDATE acc SET balance = balance - ? WHERE acno = ?");
            st.setDouble(1, x.getBalance());
            st.setInt(2, x.getAcc());
            k = st.executeUpdate();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return k;
    }
}
