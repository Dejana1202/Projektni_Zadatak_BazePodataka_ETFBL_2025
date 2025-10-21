package com.example.wrapper;

import com.example.dbconnection.ConnectionPool;
import com.example.dbconnection.DBUtil;
import com.example.model.Posiljka;
import com.example.model.Telefon;
import com.example.model.Ugovor_KS;
import com.example.model.Zaposleni;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UgovorKSWrapper {

    private static final String SELECT_ALL="select * from Pogled_Ugovor_i_UgovorKlijent";
    private static final String ADD_NEW_UGOVORKS="{call InsertIntoUGOVOR_KLIJENT_SPEDICIJA(?, ?, ?, ?, ?, ?)}";

    public static List<Ugovor_KS> selectAllUgovoriKS()
    {
        List<Ugovor_KS> ugovoriKS =new ArrayList<>();
        Connection c=null;
        Statement s=null;
        ResultSet rs=null;
        try {
            c = ConnectionPool.getInstance().checkOut();
            s = c.createStatement();
            rs = s.executeQuery(SELECT_ALL);

            while (rs.next())
            {
                ugovoriKS.add(new Ugovor_KS(rs.getInt(1),rs.getDate(2), rs.getDate(3),
                        rs.getBigDecimal(4),rs.getString(5), rs.getInt(6),
                        rs.getInt(7)));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            DBUtil.close(rs);
            DBUtil.close(s);
            ConnectionPool.getInstance().checkIn(c);
        }

        return ugovoriKS;
    }
    public static void dodajNoviUgovorKS(Ugovor_KS ugovorKS)
    {
        Connection c = null;
        CallableStatement cs = null;

        try {
            c = ConnectionPool.getInstance().checkOut();
            cs = c.prepareCall(ADD_NEW_UGOVORKS);
            cs.setDate(1, ugovorKS.getDatumPotpisivanja());
            cs.setDate(2, ugovorKS.getDatumIsteka());
            cs.setBigDecimal(3, ugovorKS.getCijena());
            cs.setString(4, ugovorKS.getDispecer_zaposleni_jmb());
            cs.setInt(5, ugovorKS.getKlijent_idKlijenta());
            cs.setInt(6, ugovorKS.getPosiljka_idPosiljke());
            cs.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(cs);
            ConnectionPool.getInstance().checkIn(c);
        }
    }

}
