package com.twh.liandong.dao;

import com.twh.liandong.db.ShujukuLianjie;
import com.twh.liandong.model.LiandongRenwu;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
 import java.util.List;

public class LiandongRenwuDao
{

    public List<LiandongRenwu> listAll()
    {
        List<LiandongRenwu> liebiao = new ArrayList<>();
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery(
            "select * from t_liandong_renwu order by id");              while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public List<LiandongRenwu> listByZhuangtai(int zt)
    {
        List<LiandongRenwu> liebiao = new ArrayList<>();
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "select * from t_liandong_renwu where zhuangtai=? order by id");              stmt.setInt(1, zt);              ResultSet res = stmt.executeQuery();
            while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public boolean add(LiandongRenwu o)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "insert into t_liandong_renwu(renwu_bianhao,goujian_id,renwu_mingcheng,qianzhi_goujian,jihua_riqi,zhuangtai,create_time) values(?,?,?,?,?,?,?)");
            stmt.setString(1, o.getRenwuBianhao());              stmt.setInt(2, o.getGoujianId());              stmt.setString(3, o.getRenwuMingcheng());
            stmt.setString(4, o.getQianzhiGoujian());              stmt.setString(5, o.getJihuaRiqi());              stmt.setInt(6, o.getZhuangtai());
            stmt.setString(7, o.getChuangjianShijian());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean update(LiandongRenwu o)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "update t_liandong_renwu set goujian_id=?,renwu_mingcheng=?,qianzhi_goujian=?,jihua_riqi=?,zhuangtai=? where id=?");
            stmt.setInt(1, o.getGoujianId());
            stmt.setString(2, o.getRenwuMingcheng());              stmt.setString(3, o.getQianzhiGoujian());              stmt.setString(4, o.getJihuaRiqi());
            stmt.setInt(5, o.getZhuangtai());              stmt.setInt(6, o.getId());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean updateZhuangtai(int id, int zt)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("update t_liandong_renwu set zhuangtai=? where id=?");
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
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("delete from t_liandong_renwu where id=?");              stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public LiandongRenwu getById(int id)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select * from t_liandong_renwu where id=?");              stmt.setInt(1, id);
            ResultSet res = stmt.executeQuery();              if (res.next()) return hangZhuan(res);
        } catch (Exception e) {}
        return null;
    }

    public int countByZhuangtai(int zt)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select count(*) from t_liandong_renwu where zhuangtai=?");
            stmt.setInt(1, zt);
            ResultSet res = stmt.executeQuery();              if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    public int countAll()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select count(*) from t_liandong_renwu");
            if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    private LiandongRenwu hangZhuan(ResultSet res) throws Exception
    {
        LiandongRenwu o = new LiandongRenwu();          o.setId(res.getInt("id"));          o.setRenwuBianhao(res.getString("renwu_bianhao"));
        o.setGoujianId(res.getInt("goujian_id"));
        o.setRenwuMingcheng(res.getString("renwu_mingcheng"));
        o.setQianzhiGoujian(res.getString("qianzhi_goujian"));
        o.setJihuaRiqi(res.getString("jihua_riqi"));
        o.setZhuangtai(res.getInt("zhuangtai"));
        o.setChuangjianShijian(res.getString("create_time"));
        return o;
    }
}