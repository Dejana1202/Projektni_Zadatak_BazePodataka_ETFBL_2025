package com.example.wrapper;

import com.example.dbconnection.ConnectionPool;
import com.example.dbconnection.DBUtil;
import com.example.model.Dispecer;
import com.example.model.Klijent;
import com.example.model.Telefon;
import com.example.model.Zaposleni;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ZaposleniWrapper {
    private static final String SELECT_ALL="select * from Pogled_Zaposleni_Telefon_SviElementi";
  //  private static final String SELECT_ALL="SELECT * FROM Pogled_Zaposleni_Telefon";
    private static final String ADD_NEW_STUFF="{call InsertIntoZAPOSLENI_BROJTELEFONA(?, ?, ?, ?, ?, ?)}";

    public static List<Zaposleni> selectAllZaposleni()
    {
        List<Zaposleni> zaposleni =new ArrayList<>();
        Connection c=null;
        Statement s=null;
        ResultSet rs=null;
        try {
            c = ConnectionPool.getInstance().checkOut();
            s = c.createStatement();
            rs = s.executeQuery(SELECT_ALL);

            while (rs.next())
            {

                    zaposleni.add(new Zaposleni(rs.getString(1),rs.getString(2), rs.getString(3),rs.getString(4),rs.getString(5), rs.getString(6)));

            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            DBUtil.close(rs);
            DBUtil.close(s);
            ConnectionPool.getInstance().checkIn(c);
        }

        return zaposleni;
    }
    public static void dodajNovogZaposlenog(Zaposleni zaposleni, Telefon telefon)
    {
        Connection c = null;
        CallableStatement cs = null;

        try {
            c = ConnectionPool.getInstance().checkOut();
            cs = c.prepareCall(ADD_NEW_STUFF);
            cs.setString(1, zaposleni.getJmb());
            cs.setString(2, zaposleni.getIme());
            cs.setString(3, zaposleni.getPrezime());
            cs.setString(4, zaposleni.getAdresaStanovanja());
            cs.setString(5, zaposleni.getPozicija());
            cs.setString(6, telefon.getBrojTelefonaZaposlenog());
            cs.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(cs);
            ConnectionPool.getInstance().checkIn(c);
        }
    }
}
