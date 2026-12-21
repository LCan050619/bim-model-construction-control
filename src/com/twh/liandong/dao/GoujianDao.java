package com.twh.liandong.dao;

import com.twh.liandong.db.ShujukuLianjie;
import com.twh.liandong.model.Goujian;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
 import java.util.List;

public class GoujianDao
{

    public List<Goujian> listAll()
    {
        List<Goujian> liebiao = new ArrayList<>();
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery(
            "select * from t_goujian order by id");              while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public List<Goujian> listByZhuangtai(int zt)
    {
        List<Goujian> liebiao = new ArrayList<>();
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "select * from t_goujian where zhuangtai=? order by id");              stmt.setInt(1, zt);              ResultSet res = stmt.executeQuery();
            while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public boolean add(Goujian o)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "insert into t_goujian(goujian_bianhao,mingcheng,louceng,zhuanye,leixing,diming,shuliang,jihua_riqi,shiji_riqi,zhuangtai,create_time) values(?,?,?,?,?,?,?,?,?,?,?)");
            stmt.setString(1, o.getGoujianBianhao());              stmt.setString(2, o.getMingcheng());              stmt.setString(3, o.getLouceng());
            stmt.setString(4, o.getZhuanye());              stmt.setString(5, o.getLeixing());              stmt.setString(6, o.getDiming());
             stmt.setDouble(7, o.getShuliang());             stmt.setString(8, o.getJihuaRiqi());              stmt.setString(9, o.getShijiRiqi());
             stmt.setInt(10, o.getZhuangtai());             stmt.setString(11, o.getChuangjianShijian());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean update(Goujian o)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "update t_goujian set mingcheng=?,louceng=?,zhuanye=?,leixing=?,diming=?,shuliang=?,jihua_riqi=?,shiji_riqi=?,zhuangtai=? where id=?");
            stmt.setString(1, o.getMingcheng());              stmt.setString(2, o.getLouceng());              stmt.setString(3, o.getZhuanye());
             stmt.setString(4, o.getLeixing());             stmt.setString(5, o.getDiming());              stmt.setDouble(6, o.getShuliang());
             stmt.setString(7, o.getJihuaRiqi());             stmt.setString(8, o.getShijiRiqi());              stmt.setInt(9, o.getZhuangtai());
             stmt.setInt(10, o.getId());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean updateZhuangtai(int id, int zt)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("update t_goujian set zhuangtai=? where id=?");
            stmt.setInt(1, zt);
            stmt.setInt(2, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean delete(int id)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("delete from t_goujian where id=?");              stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public Goujian getById(int id)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select * from t_goujian where id=?");              stmt.setInt(1, id);
            ResultSet res = stmt.executeQuery();              if (res.next()) return hangZhuan(res);
        } catch (Exception e) {}
        return null;
    }

    public Goujian getByBianhao(String bh)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select * from t_goujian where goujian_bianhao=?");
            stmt.setString(1, bh);
            ResultSet res = stmt.executeQuery();              if (res.next()) return hangZhuan(res);
        } catch (Exception e) {}
        return null;
    }

    public int countByZhuangtai(int zt)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select count(*) from t_goujian where zhuangtai=?");
            stmt.setInt(1, zt);
            ResultSet res = stmt.executeQuery();              if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public int countAll()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select count(*) from t_goujian");
            if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public double sumShuliang()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select coalesce(sum(shuliang),0) from t_goujian");
            if (res.next()) return res.getDouble(1);
        } catch (Exception e) {}
        return 0;
    }

    private Goujian hangZhuan(ResultSet res) throws Exception
    {
        Goujian o = new Goujian();          o.setId(res.getInt("id"));          o.setGoujianBianhao(res.getString("goujian_bianhao"));
         o.setMingcheng(res.getString("mingcheng"));         o.setLouceng(res.getString("louceng"));          o.setZhuanye(res.getString("zhuanye"));
         o.setLeixing(res.getString("leixing"));          o.setDiming(res.getString("diming"));         o.setShuliang(res.getDouble("shuliang"));
         o.setJihuaRiqi(res.getString("jihua_riqi"));          o.setShijiRiqi(res.getString("shiji_riqi"));         o.setZhuangtai(res.getInt("zhuangtai"));
         o.setChuangjianShijian(res.getString("create_time"));
        return o;
    }
}