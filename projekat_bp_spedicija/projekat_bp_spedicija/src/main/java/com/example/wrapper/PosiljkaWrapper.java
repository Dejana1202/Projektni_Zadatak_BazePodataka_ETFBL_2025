package com.example.wrapper;

import com.example.dbconnection.ConnectionPool;
import com.example.dbconnection.DBUtil;
import com.example.model.Klijent;
import com.example.model.Posiljka;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PosiljkaWrapper {
    private static final String SELECT_ALL="select * from posiljka";
    private static final String ADD_NEW_POSILJKU="insert into posiljka values (null, ?,?,?,?,?,?,?,?,?,?)";
    // (IdPosiljke, SifraPosiljke, Tezina(kg), Zapremina(m^3), DatumSlanja, DatumIsporuke, VrstaRobe, UsloviTransporta, Stanje, Odrediste,SKLADISTE_IdSkladista)
    public static List<Posiljka> selectAllPosiljke()
    {
        List<Posiljka> posiljke =new ArrayList<>();
        Connection c=null;
        Statement s=null;
        ResultSet rs=null;
        try {
            c = ConnectionPool.getInstance().checkOut();
            s = c.createStatement();
            rs = s.executeQuery(SELECT_ALL);

            while (rs.next())
            {
                posiljke.add(new Posiljka(rs.getInt(1),rs.getString(2), rs.getBigDecimal(3),
                        rs.getBigDecimal(4),rs.getDate(5), rs.getDate(6), rs.getString(7),
                        rs.getString(8),rs.getString(9),rs.getString(10), rs.getInt(11)));
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            DBUtil.close(rs);
            DBUtil.close(s);
            ConnectionPool.getInstance().checkIn(c);
        }

        return posiljke;
    }
    public static void dodajNovuPosiljku(Posiljka posiljka) {
        Connection c = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int rez= 0;

        try {
            c=ConnectionPool.getInstance().checkOut();
            ps=c.prepareStatement(ADD_NEW_POSILJKU,Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, posiljka.getSifraPosiljke());
            ps.setBigDecimal(2,posiljka.getTezina());
            ps.setBigDecimal(3,posiljka.getZapremina());
           // ps.setDate(4, (Date) posiljka.getDatumSlanja());
            ps.setDate(4,(Date) posiljka.getDatumSlanja());
            ps.setDate(5, (Date) posiljka.getDatumIsporuke());
            ps.setString(6,posiljka.getVrstaRobe());
            ps.setString(7,posiljka.getUsloviTransporta());
            ps.setString(8, posiljka.getStanje());
            ps.setString(9,posiljka.getOdrediste());
            ps.setInt(10, posiljka.getSkladiste_idSkladista());
            rez=ps.executeUpdate();
            if(rez!=0)
            {
                rs=ps.getGeneratedKeys();
                if(rs.next())
                    posiljka.setIdPosiljke(rs.getInt(1));
            }
        } catch (SQLException e)
        {
            e.printStackTrace();
        }
        finally {
            DBUtil.close(ps);
            ConnectionPool.getInstance().checkIn(c);
        }
    }

}
