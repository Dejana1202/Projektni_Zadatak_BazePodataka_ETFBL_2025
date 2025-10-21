package com.example.wrapper;

import com.example.dbconnection.ConnectionPool;
import com.example.dbconnection.DBUtil;
import com.example.model.Ugovor_SP;
import com.example.model.UgovoriPodaci;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UgovoriWrapper {
    private static final String SELECT_ALL="select * from Pogled_Posiljka_i_Ugovori_SaCijenama";
    private static final String GET_ZARADA_ZA_IDPOSILJKE="{call ZaradaZaDatuPosiljku(?, ?)}";
    public static List<UgovoriPodaci> selectAllUgovoriPosiljke()
    {
        List<UgovoriPodaci> ugovori =new ArrayList<>();
        Connection c=null;
        Statement s=null;
        ResultSet rs=null;
        try {
            c = ConnectionPool.getInstance().checkOut();
            s = c.createStatement();
            rs = s.executeQuery(SELECT_ALL);

            while (rs.next())
            {
                ugovori.add(new UgovoriPodaci(rs.getInt(1),rs.getString(2), rs.getInt(3),
                        rs.getString(4),rs.getInt(5), rs.getBigDecimal(6),
                        rs.getInt(7), rs.getString(8), rs.getInt(9), rs.getBigDecimal(10)));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            DBUtil.close(rs);
            DBUtil.close(s);
            ConnectionPool.getInstance().checkIn(c);
        }

        return ugovori;
    }
    public static BigDecimal getZaradaZaIzabraniIdPosiljke(Integer idPosiljke)
    {
        Connection c = null;
        CallableStatement cs = null;
        BigDecimal rez = null;

        try {
            c = ConnectionPool.getInstance().checkOut();
            cs = c.prepareCall(GET_ZARADA_ZA_IDPOSILJKE);
            cs.setInt(1, idPosiljke);
            cs.registerOutParameter(2, Types.REAL);

            // ili INTEGER umjesto DOUBLE
            cs.executeUpdate();
            rez = cs.getBigDecimal(2);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(cs);
            ConnectionPool.getInstance().checkIn(c);
        }

        return rez;
    }
}
