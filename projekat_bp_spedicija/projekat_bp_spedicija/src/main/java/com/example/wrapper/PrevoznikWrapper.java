package com.example.wrapper;

import com.example.dbconnection.ConnectionPool;
import com.example.dbconnection.DBUtil;
import com.example.model.Klijent;
import com.example.model.Prevoznik;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrevoznikWrapper {
    private static final String SELECT_ALL="select * from prevoznik";
    private static final String ADD_NEW_DRIVER="insert into prevoznik (IdPrevoznika, NazivPrevoznika, BrojTelefona, AdresaPrevoznika, DISPECER_ZAPOSLENI_JMB) values (null, ?,?,?,?)";
    private static final String UPDATE_DRIVER="update prevoznik set NazivPrevoznika = ?, BrojTelefona = ?, AdresaPrevoznika = ? where IdPrevoznika = ?";
    public static List<Prevoznik> selectAllPrevoznici()
    {
        List<Prevoznik> prevoznici =new ArrayList<>();
        Connection c=null;
        Statement s=null;
        ResultSet rs=null;
        try {
            c = ConnectionPool.getInstance().checkOut();
            s = c.createStatement();
            rs = s.executeQuery(SELECT_ALL);

            while (rs.next())
            {
                prevoznici.add(new Prevoznik(rs.getInt(1),rs.getString(2), rs.getString(3),rs.getString(4),rs.getString(5)));
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            DBUtil.close(rs);
            DBUtil.close(s);
            ConnectionPool.getInstance().checkIn(c);
        }

        return prevoznici;
    }
    public static void dodajNovogPrevoznika(Prevoznik prevoznik) {
        Connection c = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int rez= 0;

        try {
            c=ConnectionPool.getInstance().checkOut();
            ps=c.prepareStatement(ADD_NEW_DRIVER,Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, prevoznik.getNazivPrevoznika());
            ps.setString(2,prevoznik.getBrojTelefona());
            ps.setString(3,prevoznik.getAdresaPrevoznika());
            ps.setString(4, prevoznik.getDispecer_zaposleni_jmb());
            rez=ps.executeUpdate();
            if(rez!=0)
            {
                rs=ps.getGeneratedKeys();
                if(rs.next())
                    prevoznik.setIdPrevoznika(rs.getInt(1));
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
    public static void azurirajZadatogPrevoznika(Prevoznik prevoznik){
        Connection c = null;
        PreparedStatement ps = null;
        int rez = 0;
        try {
            c = ConnectionPool.getInstance().checkOut();
            ps = c.prepareStatement(UPDATE_DRIVER);

            ps.setString(1, prevoznik.getNazivPrevoznika());
            ps.setString(2, prevoznik.getBrojTelefona());
            ps.setString(3, prevoznik.getAdresaPrevoznika());
            // ps.setString(5,klijent.getDispecer_zaposleni_jmb());
            ps.setInt(4,prevoznik.getIdPrevoznika());
            rez = ps.executeUpdate();
           // System.out.println("Broj redova, na koje je uticala promjena : "+rez);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(ps);
            ConnectionPool.getInstance().checkIn(c);
        }
    }
}
