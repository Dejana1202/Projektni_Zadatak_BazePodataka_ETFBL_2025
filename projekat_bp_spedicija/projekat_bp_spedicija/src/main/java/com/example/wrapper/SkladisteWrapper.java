package com.example.wrapper;

import com.example.dbconnection.ConnectionPool;
import com.example.dbconnection.DBUtil;
import com.example.model.Klijent;
import com.example.model.Skladiste;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SkladisteWrapper {
    private static final String SELECT_ALL="select * from skladiste";
    private static final String ADD_NEW_SKLADISTE="insert into skladiste (IdSkladista, KontaktTelefonSkladista, AdresaSkladista, KLIJENT_IdKlijenta) values (null, ?,?,?)";
    private static final String UPDATE_SKLADISTE="update skladiste set KontaktTelefonSkladista = ?, AdresaSkladista = ? where IdSkladista = ?";


    public static List<Skladiste> selectAllSkladista()
    {
        List<Skladiste> skladista =new ArrayList<>();
        Connection c=null;
        Statement s=null;
        ResultSet rs=null;
        try {
            c = ConnectionPool.getInstance().checkOut();
            s = c.createStatement();
            rs = s.executeQuery(SELECT_ALL);

            while (rs.next())
            {
                skladista.add(new Skladiste(rs.getInt(1),rs.getString(2), rs.getString(3),rs.getInt(4)));
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        finally {
            DBUtil.close(rs);
            DBUtil.close(s);
            ConnectionPool.getInstance().checkIn(c);
        }

        return skladista;
    }
    public static void dodajNovoSkladiste(Skladiste skladiste) {
        Connection c = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int rez= 0;

        try {
            c=ConnectionPool.getInstance().checkOut();
            ps=c.prepareStatement(ADD_NEW_SKLADISTE,Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, skladiste.getKontaktTelefonSkladista());
            ps.setString(2,skladiste.getAdresaSkladista());
            ps.setInt(3,skladiste.getKlijent_idKlijenta());

            rez=ps.executeUpdate();
            if(rez!=0)
            {
                rs=ps.getGeneratedKeys();
                if(rs.next())
                    skladiste.setIdSkladista(rs.getInt(1));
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
    public static void azurirajZadatoSkladiste(Skladiste skladiste){
        Connection c = null;
        PreparedStatement ps = null;
        int rez = 0;
        try {
            c = ConnectionPool.getInstance().checkOut();
            ps = c.prepareStatement(UPDATE_SKLADISTE);

            // UPDATE - u SQL iskazu imamo 4 parametra - moramo i ispod u set komandama
            // prva tri parametra su 'input' , a poslednji 'output' tj. uslov

            //ps.setInt(1, klijent.getIdKlijenta());
            ps.setString(1, skladiste.getKontaktTelefonSkladista());
            ps.setString(2, skladiste.getAdresaSkladista());

            ps.setInt(3,skladiste.getIdSkladista());
            rez = ps.executeUpdate();
            //System.out.println("Broj redova, na koje je uticala promjena : "+rez);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(ps);
            ConnectionPool.getInstance().checkIn(c);
        }
    }

}
