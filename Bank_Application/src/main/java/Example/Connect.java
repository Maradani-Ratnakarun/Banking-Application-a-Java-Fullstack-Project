package Example;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connect
{
   private static Connection con = null;
   
   public Connect() {}
   static
   {
	   try
	   {
		   Class.forName(DBconnection.driver);
		   con = DriverManager.getConnection(DBconnection.dburl,DBconnection.usname,DBconnection.pass);
	   }
	   catch(Exception e)
	   {
		   e.printStackTrace();
	   }
   }
   public static  Connection getcon()
   {
	   return con;
   }
   
   
}
