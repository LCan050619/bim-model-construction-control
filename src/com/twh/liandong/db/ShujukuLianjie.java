package com.twh.liandong.db;

import com.twh.liandong.util.Changliang;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ShujukuLianjie
{

    private static Connection quanjuLian = null;

    public static Connection getConn()
    {
        if (quanjuLian == null || yiGuanbi(quanjuLian))
        {
            try
            {
                Class.forName("org.sqlite.JDBC");                  quanjuLian = DriverManager.getConnection(Changliang.DB_URL);
                quanjuLian.createStatement().execute("PRAGMA foreign_keys = ON;");
            } catch (Exception ex)
            {}
        }
        return quanjuLian;
    }

    public static void close()
    {
        if (quanjuLian != null)
        {
            try { quanjuLian.close(); } catch (SQLException ex) {}
            quanjuLian = null;
        }
    }

    private static boolean yiGuanbi(Connection lian)
    {
        try { return lian == null || lian.isClosed(); } catch (Exception e) { return true; }
    }
}