package com.example.wrapper;

import com.example.dbconnection.ConnectionPool;
import com.example.dbconnection.DBUtil;
import com.example.model.Dispecer;
import com.example.model.Klijent;
import com.example.model.Zaposleni;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DispecerWrapper {
    private static final String SELECT_ALL="select * from zaposleni";

    public static List<Dispecer> selectAllDispeceri()
    {
        List<Dispecer> dispeceri =new ArrayList<>();
        Connection c=null;
        Statement s=null;
        ResultSet rs=null;
        try {
            c = ConnectionPool.getInstance().checkOut();
            s = c.createStatement();
            rs = s.executeQuery(SELECT_ALL);

            while (rs.next())
            {
                if(rs.getString(5).equals("Dispecer"))
                dispeceri.add(new Dispecer(rs.getString(1),rs.getString(2), rs.getString(3),rs.getString(4),rs.getString(5)));
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            DBUtil.close(rs);
            DBUtil.close(s);
            ConnectionPool.getInstance().checkIn(c);
        }

        return dispeceri;
    }
}
