package com.twh.liandong.dao;

import com.twh.liandong.db.ShujukuLianjie;
import com.twh.liandong.util.Changliang;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
 import java.util.List;

public class TongjiDao
{

    public List<Object[]> zhuangtaiFenbu()
    {
        List<Object[]> liebiao = new ArrayList<>();
        String[] ming = {"设计", "深化", "加工", "安装", "完成"};
        for (int i = 0;  i < ming.length;
i++)
        {
            liebiao.add(new Object[]{ming[i], countGoujianByZt(i)});
        }
        return liebiao;
    }

    public List<Object[]> loucengFenbu()
    {
        List<Object[]> liebiao = new ArrayList<>();          String sql = "select louceng, count(*) as c from t_goujian group by louceng order by c desc";
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery(sql);
            while (res.next())
            liebiao.add(new Object[]{res.getString("louceng"), res.getInt("c")});
        } catch (Exception e) {}
        return liebiao;
    }

    public List<Object[]> yujingLeixingFenbu()
    {
        List<Object[]> liebiao = new ArrayList<>();
        String[] leixing = {"进度滞后", "状态阻塞", "联动异常"};
        for (String lx : leixing)
        {
            liebiao.add(new Object[]{lx, countYujingByLeixing(lx)});
        }
        return liebiao;
    }

    public List<Object[]> renwuZhuangtaiFenbu()
    {
        List<Object[]> liebiao = new ArrayList<>();
        String[] ming = {"待启动", "进行中", "已完成", "预警"};
        for (int i = 0;  i < ming.length;
i++)
        {
            liebiao.add(new Object[]{ming[i], countRenwuByZt(i)});
        }
        return liebiao;
    }

    public int countGoujianByZt(int zt)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select count(*) from t_goujian where zhuangtai=?");
            stmt.setInt(1, zt);
            ResultSet res = stmt.executeQuery();              if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public int countRenwuByZt(int zt)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select count(*) from t_liandong_renwu where zhuangtai=?");
            stmt.setInt(1, zt);
            ResultSet res = stmt.executeQuery();              if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public int countYujingByLeixing(String lx)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select count(*) from t_yujing where yujing_leixing=?");
            stmt.setString(1, lx);
            ResultSet res = stmt.executeQuery();              if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public int goujianCount()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select count(*) from t_goujian");
            if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public int renwuCount()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select count(*) from t_liandong_renwu");
            if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public int yujingCount()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select count(*) from t_yujing");
            if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public int weichuliYujing()
    {
        return countYujingByChuli(Changliang.YJ_WCL);
    }

    public int countYujingByChuli(int zt)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select count(*) from t_yujing where chuli_zhuangtai=?");
            stmt.setInt(1, zt);
            ResultSet res = stmt.executeQuery();              if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public double pingJunJindu()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select coalesce(avg(jindu_bai),0) from t_jindu");
            if (res.next()) return res.getDouble(1);
        } catch (Exception e) {}
        return 0;
    }

    public int yiWanchengGoujian()
    {
        return countGoujianByZt(Changliang.GJ_WANCHENG);
    }
}