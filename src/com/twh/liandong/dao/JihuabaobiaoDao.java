package com.twh.liandong.dao;

import com.twh.liandong.db.ShujukuLianjie;
import com.twh.liandong.model.Jihuabaobiao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
 import java.util.List;

public class JihuabaobiaoDao
{

    public List<Jihuabaobiao> listAll()
    {
        List<Jihuabaobiao> liebiao = new ArrayList<>();
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery(
            "select * from t_jihuabaobiao order by id desc");              while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public boolean add(Jihuabaobiao o)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "insert into t_jihuabaobiao(baobiao_bianhao,tongji_riqi,zong_goujian,yi_wancheng,zai_jinxing,wei_kaishi,wancheng_bai,create_time) values(?,?,?,?,?,?,?,?)");
            stmt.setString(1, o.getBaobiaoBianhao());              stmt.setString(2, o.getTongjiRiqi());              stmt.setInt(3, o.getZongGoujian());
            stmt.setInt(4, o.getYiWancheng());              stmt.setInt(5, o.getZaiJinxing());              stmt.setInt(6, o.getWeiKaishi());
             stmt.setInt(7, o.getWanchengBai());             stmt.setString(8, o.getChuangjianShijian());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public Jihuabaobiao getZuiXin()
    {
        List<Jihuabaobiao> lie = listAll();
        return lie.isEmpty() ? null : lie.get(0);
    }

    public int countAll()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select count(*) from t_jihuabaobiao");
            if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    private Jihuabaobiao hangZhuan(ResultSet res) throws Exception
    {
        Jihuabaobiao o = new Jihuabaobiao();          o.setId(res.getInt("id"));          o.setBaobiaoBianhao(res.getString("baobiao_bianhao"));
        o.setTongjiRiqi(res.getString("tongji_riqi"));
        o.setZongGoujian(res.getInt("zong_goujian"));
        o.setYiWancheng(res.getInt("yi_wancheng"));
        o.setZaiJinxing(res.getInt("zai_jinxing"));          o.setWeiKaishi(res.getInt("wei_kaishi"));          o.setWanchengBai(res.getInt("wancheng_bai"));
        o.setChuangjianShijian(res.getString("create_time"));
        return o;
    }
}