package Connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static Connection con;
    public static Connection getConnection(){

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
             con = DriverManager.getConnection("jdbc:mysql://localhost:3306/anudip", "root", "Millioners@42");
        }
        catch (Exception E){
            E.printStackTrace();
        }
        return con;
    }
}
