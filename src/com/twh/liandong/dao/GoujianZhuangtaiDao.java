package com.twh.liandong.dao;

import com.twh.liandong.db.ShujukuLianjie;
import com.twh.liandong.model.GoujianZhuangtai;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
 import java.util.List;

public class GoujianZhuangtaiDao
{

    public List<GoujianZhuangtai> listAll()
    {
        List<GoujianZhuangtai> liebiao = new ArrayList<>();
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery(
            "select * from t_goujian_zhuangtai order by id desc");              while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public List<GoujianZhuangtai> listByGoujianId(int gid)
    {
        List<GoujianZhuangtai> liebiao = new ArrayList<>();
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "select * from t_goujian_zhuangtai where goujian_id=? order by id desc");
            stmt.setInt(1, gid);
            ResultSet res = stmt.executeQuery();
            while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public boolean add(GoujianZhuangtai o)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "insert into t_goujian_zhuangtai(goujian_id,yuan_zhuangtai,xin_zhuangtai,biangeng_shijian,caozuoren,beizhu,create_time) values(?,?,?,?,?,?,?)");
            stmt.setInt(1, o.getGoujianId());              stmt.setInt(2, o.getYuanZhuangtai());              stmt.setInt(3, o.getXinZhuangtai());
            stmt.setString(4, o.getBiangengShijian());              stmt.setString(5, o.getCaozuoren());              stmt.setString(6, o.getBeizhu());
            stmt.setString(7, o.getChuangjianShijian());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public int countAll()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select count(*) from t_goujian_zhuangtai");
            if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    private GoujianZhuangtai hangZhuan(ResultSet res) throws Exception
    {
        GoujianZhuangtai o = new GoujianZhuangtai();          o.setId(res.getInt("id"));          o.setGoujianId(res.getInt("goujian_id"));
        o.setYuanZhuangtai(res.getInt("yuan_zhuangtai"));
        o.setXinZhuangtai(res.getInt("xin_zhuangtai"));
        o.setBiangengShijian(res.getString("biangeng_shijian"));
        o.setCaozuoren(res.getString("caozuoren"));
        o.setBeizhu(res.getString("beizhu"));
        o.setChuangjianShijian(res.getString("create_time"));
        return o;
    }
}