package com.example.wrapper;

import com.example.dbconnection.ConnectionPool;
import com.example.dbconnection.DBUtil;
import com.example.model.Klijent;
import com.example.projekat_bp_spedicija.ControllerKlijent;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class KlijentWrapper {
private static final String SELECT_ALL="select * from klijent";
private static final String ADD_NEW_CLIENT="insert into klijent (IdKlijenta, Adresa, BrojTelefona, NazivFirmeKlijenta, DISPECER_ZAPOSLENI_JMB) values (null, ?,?,?,?)";
private static final String UPDATE_CLIENT="update klijent set Adresa = ?, BrojTelefona = ?, NazivFirmeKlijenta = ? where IdKlijenta = ?";
public static List<Klijent> selectAllKlijenti()
{
    List<Klijent> klijenti =new ArrayList<>();
    Connection c=null;
    Statement s=null;
    ResultSet rs=null;
    try {
        c = ConnectionPool.getInstance().checkOut();
        s = c.createStatement();
        rs = s.executeQuery(SELECT_ALL);

        while (rs.next())
        {
            klijenti.add(new Klijent(rs.getInt(1),rs.getString(2), rs.getString(3),rs.getString(4),rs.getString(5)));
        }

    }catch (SQLException e){
        e.printStackTrace();
    }
    finally {
        DBUtil.close(rs);
        DBUtil.close(s);
        ConnectionPool.getInstance().checkIn(c);
    }

    return klijenti;
}
public static void dodajNovogKlijenta(Klijent klijent) {
    Connection c = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    int rez= 0;

    try {
        c=ConnectionPool.getInstance().checkOut();
        ps=c.prepareStatement(ADD_NEW_CLIENT,Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, klijent.getAdresa());
        ps.setString(2,klijent.getBrojTelefona());
        ps.setString(3,klijent.getNazivFirme());
        ps.setString(4, klijent.getDispecer_zaposleni_jmb());
        rez=ps.executeUpdate();
        if(rez!=0)
        {
            rs=ps.getGeneratedKeys();
            if(rs.next())
                klijent.setIdKlijenta(rs.getInt(1));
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

    public static void azurirajZadatogKlijenta(Klijent klijent){
        Connection c = null;
        PreparedStatement ps = null;
        int rez = 0;
        try {
            c = ConnectionPool.getInstance().checkOut();
            ps = c.prepareStatement(UPDATE_CLIENT);

            ps.setString(1, klijent.getAdresa());
            ps.setString(2, klijent.getBrojTelefona());
            ps.setString(3, klijent.getNazivFirme());
            ps.setInt(4,klijent.getIdKlijenta());
            rez = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(ps);
            ConnectionPool.getInstance().checkIn(c);
        }
    }

}
