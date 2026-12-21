package com.twh.liandong.dao;

import com.twh.liandong.db.ShujukuLianjie;
import com.twh.liandong.model.Yujing;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
 import java.util.List;

public class YujingDao
{

    public List<Yujing> listAll()
    {
        List<Yujing> liebiao = new ArrayList<>();
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery(
            "select * from t_yujing order by id desc");              while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public List<Yujing> listByChuliZhuangtai(int zt)
    {
        List<Yujing> liebiao = new ArrayList<>();
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "select * from t_yujing where chuli_zhuangtai=? order by id desc");
            stmt.setInt(1, zt);
            ResultSet res = stmt.executeQuery();
            while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public boolean add(Yujing o)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "insert into t_yujing(yujing_bianhao,goujian_id,renwu_id,yujing_leixing,yujing_neirong,yujing_shijian,chuli_zhuangtai,chuli_renyuan,chuli_shijian,beizhu,create_time) values(?,?,?,?,?,?,?,?,?,?,?)");
            stmt.setString(1, o.getYujingBianhao());              stmt.setInt(2, o.getGoujianId());              stmt.setInt(3, o.getRenwuId());
            stmt.setString(4, o.getYujingLeixing());              stmt.setString(5, o.getYujingNeirong());              stmt.setString(6, o.getYujingShijian());
            stmt.setInt(7, o.getChuliZhuangtai());              stmt.setString(8, o.getChuliRenyuan());              stmt.setString(9, o.getChuliShijian());
            stmt.setString(10, o.getBeizhu());              stmt.setString(11, o.getChuangjianShijian());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean chuli(int id, String renyuan, String shijian, String beizhu)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "update t_yujing set chuli_zhuangtai=1,chuli_renyuan=?,chuli_shijian=?,beizhu=? where id=?");
            stmt.setString(1, renyuan);
            stmt.setString(2, shijian);
            stmt.setString(3, beizhu);              stmt.setInt(4, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean delete(int id)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("delete from t_yujing where id=?");              stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public Yujing getById(int id)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select * from t_yujing where id=?");              stmt.setInt(1, id);
            ResultSet res = stmt.executeQuery();              if (res.next()) return hangZhuan(res);
        } catch (Exception e) {}
        return null;
    }

    public int countByChuli(int zt)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select count(*) from t_yujing where chuli_zhuangtai=?");
            stmt.setInt(1, zt);
            ResultSet res = stmt.executeQuery();              if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public int countAll()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select count(*) from t_yujing");
            if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    private Yujing hangZhuan(ResultSet res) throws Exception
    {
        Yujing o = new Yujing();          o.setId(res.getInt("id"));          o.setYujingBianhao(res.getString("yujing_bianhao"));
         o.setGoujianId(res.getInt("goujian_id"));         o.setRenwuId(res.getInt("renwu_id"));          o.setYujingLeixing(res.getString("yujing_leixing"));
         o.setYujingNeirong(res.getString("yujing_neirong"));
         o.setYujingShijian(res.getString("yujing_shijian"));
         o.setChuliZhuangtai(res.getInt("chuli_zhuangtai"));
         o.setChuliRenyuan(res.getString("chuli_renyuan"));
         o.setChuliShijian(res.getString("chuli_shijian"));
         o.setBeizhu(res.getString("beizhu"));
         o.setChuangjianShijian(res.getString("create_time"));
        return o;
    }
}