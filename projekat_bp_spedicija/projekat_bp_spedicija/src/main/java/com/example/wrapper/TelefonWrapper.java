package com.example.wrapper;

import com.example.dbconnection.ConnectionPool;
import com.example.dbconnection.DBUtil;
import com.example.model.Telefon;
import com.example.model.Zaposleni;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TelefonWrapper {
    private static final String SELECT_BR_TEL="select BrojTelefona from Pogled_Zaposleni_Telefon";

    public static List<Telefon> selectAllTelefoni()
    {
        List<Telefon> telefoni =new ArrayList<>();
        Connection c=null;
        Statement s=null;
        ResultSet rs=null;
        try {
            c = ConnectionPool.getInstance().checkOut();
            s = c.createStatement();
            rs = s.executeQuery(SELECT_BR_TEL);

            while (rs.next())
            {

                telefoni.add(new Telefon(rs.getString(1)));
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            DBUtil.close(rs);
            DBUtil.close(s);
            ConnectionPool.getInstance().checkIn(c);
        }

        return telefoni;
    }
//            dodajNoviTelefon
}
