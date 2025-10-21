package com.example.dbconnection;

import java.sql.*;

public class DBUtil {

    public static void close(Connection c) {
        if (c != null)
            try {
                c.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
    }

    public static void close(Statement s) {
        if (s != null)
            try {
                s.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
    }

    public static void close(ResultSet rs) {
        if (rs != null)
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
    }

    public static void close(ResultSet rs, Statement s, Connection c) {
        close(rs);
        close(s);
        close(c);
    }

    public static void close(Statement s, Connection c) {
        close(s);
        close(c);
    }
//    public static PreparedStatement preparedStatement(Connection c,String sql, boolean retGenKey, Object... values) throws  SQLException{
//        PreparedStatement ps=c.prepareStatement(sql, retGenKey?Statement.RETURN_GENERATED_KEYS:Statement.NO_GENERATED_KEYS);
//        for (int i=0;i<values.length;i++)
//            ps.setObject(i+1,values[i]);
//        return ps;
//    }
}
