package com.twh.liandong.dao;

import com.twh.liandong.db.ShujukuLianjie;
import com.twh.liandong.model.Log;
import com.twh.liandong.util.Changliang;
import com.twh.liandong.util.RiqiGongju;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LogDao
{
    // 以当前登录用户写入一条操作日志
    public static void ji(String dongzuo, String xiangqing) { new LogDao().add(Changliang.DANGQIAN_YONGHU, dongzuo, xiangqing); }

    public boolean add(String yonghu, String dongzuo, String xiangqing)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("insert into t_log(user,action,detail,time) values(?,?,?,?)");
            stmt.setString(1, yonghu == null || yonghu.length() == 0 ? Changliang.DEFAULT_ADMIN : yonghu);
            stmt.setString(2, dongzuo); stmt.setString(3, xiangqing); stmt.setString(4, RiqiGongju.now());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public List<Log> listAll() { return chaxun(null); }
    public List<Log> chaxun(String guanjianzi)
    {
        List<Log> liebiao = new ArrayList<>();
        try
        {
            boolean you = guanjianzi != null && guanjianzi.trim().length() > 0;
            String sql = "select * from t_log" + (you ? " where user like ? or action like ? or detail like ?" : "") + " order by id desc";
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(sql);
            if (you) { String kw = "%" + guanjianzi.trim() + "%"; stmt.setString(1, kw); stmt.setString(2, kw); stmt.setString(3, kw); }
            ResultSet res = stmt.executeQuery();
            while (res.next())
            {
                Log o = new Log();
                o.setId(res.getInt("id")); o.setUser(res.getString("user")); o.setAction(res.getString("action"));
                o.setDetail(res.getString("detail")); o.setTime(res.getString("time")); liebiao.add(o);
            }
        } catch (Exception e) {}
        return liebiao;
    }

    public boolean clear()
    {
        try { return ShujukuLianjie.getConn().createStatement().executeUpdate("delete from t_log") >= 0; }
        catch (Exception e) {}
        return false;
    }
}
