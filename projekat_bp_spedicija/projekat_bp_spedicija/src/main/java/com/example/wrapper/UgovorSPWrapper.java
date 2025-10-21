package com.example.wrapper;

import com.example.dbconnection.ConnectionPool;
import com.example.dbconnection.DBUtil;
import com.example.model.Ugovor_SP;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UgovorSPWrapper {
    private static final String SELECT_ALL="select * from Pogled_Ugovor_i_UgovorPrevoznik ";
    private static final String ADD_NEW_UGOVORSP="{call InsertIntoUGOVOR_PREVOZNIK_SPEDICIJA(?, ?, ?, ?, ?, ?)}";

    public static List<Ugovor_SP> selectAllUgovoriSP()
    {
        List<Ugovor_SP> ugovoriSP =new ArrayList<>();
        Connection c=null;
        Statement s=null;
        ResultSet rs=null;
        try {
            c = ConnectionPool.getInstance().checkOut();
            s = c.createStatement();
            rs = s.executeQuery(SELECT_ALL);

            while (rs.next())
            {
                ugovoriSP.add(new Ugovor_SP(rs.getInt(1),rs.getDate(2), rs.getDate(3),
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

        return ugovoriSP;
    }
    public static void dodajNoviUgovorSP(Ugovor_SP ugovorSP)
    {
        Connection c = null;
        CallableStatement cs = null;

        try {
            c = ConnectionPool.getInstance().checkOut();
            cs = c.prepareCall(ADD_NEW_UGOVORSP);
            cs.setDate(1, ugovorSP.getDatumPotpisivanja());
            cs.setDate(2, ugovorSP.getDatumIsteka());
            cs.setBigDecimal(3, ugovorSP.getCijena());
            cs.setString(4, ugovorSP.getDispecer_zaposleni_jmb());
            cs.setInt(5, ugovorSP.getPrevoznik_idPrevoznika());
            cs.setInt(6, ugovorSP.getPosiljka_idPosiljke());
            cs.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(cs);
            ConnectionPool.getInstance().checkIn(c);
        }
    }
}
