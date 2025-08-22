package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDAOImpl implements AdminDAO{
    private Connection con;

    public AdminDAOImpl(Connection con){
        this.con = con;
    }

    public boolean login(String username, String password){
        try {
            String query = "Select * FROM admin WHERE username = ? AND password = ? ";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
        catch(Exception E){
            E.printStackTrace();
        }
        return false;
    }

//    public void addAdmin(){
//
//    }
}
