package com.twh.liandong.dao;

import com.twh.liandong.db.ShujukuLianjie;
import com.twh.liandong.model.Jindu;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
 import java.util.List;

public class JinduDao
{

    public List<Jindu> listAll()
    {
        List<Jindu> liebiao = new ArrayList<>();
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery(
            "select * from t_jindu order by id desc");              while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public List<Jindu> listByGoujianId(int gid)
    {
        List<Jindu> liebiao = new ArrayList<>();
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "select * from t_jindu where goujian_id=? order by id desc");              stmt.setInt(1, gid);              ResultSet res = stmt.executeQuery();
            while (res.next()) liebiao.add(hangZhuan(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public Jindu getZuiXinByGoujian(int gid)
    {
        List<Jindu> lie = listByGoujianId(gid);
        return lie.isEmpty() ? null : lie.get(0);
    }

    public boolean add(Jindu o)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "insert into t_jindu(jindu_bianhao,goujian_id,jindu_bai,gengxin_shijian,shijian_tianshu,create_time) values(?,?,?,?,?,?)");
            stmt.setString(1, o.getJinduBianhao());
            stmt.setInt(2, o.getGoujianId());              stmt.setInt(3, o.getJinduBai());              stmt.setString(4, o.getGengxinShijian());
            stmt.setInt(5, o.getShijianTianshu());              stmt.setString(6, o.getChuangjianShijian());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean update(Jindu o)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "update t_jindu set goujian_id=?,jindu_bai=?,gengxin_shijian=?,shijian_tianshu=? where id=?");              stmt.setInt(1, o.getGoujianId());
            stmt.setInt(2, o.getJinduBai());              stmt.setString(3, o.getGengxinShijian());              stmt.setInt(4, o.getShijianTianshu());
             stmt.setInt(5, o.getId());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean delete(int id)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("delete from t_jindu where id=?");              stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public Jindu getById(int id)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select * from t_jindu where id=?");              stmt.setInt(1, id);
            ResultSet res = stmt.executeQuery();              if (res.next()) return hangZhuan(res);
        } catch (Exception e) {}
        return null;
    }

    public int countAll()
    {
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select count(*) from t_jindu");
            if (res.next()) return res.getInt(1);
        } catch (Exception e) {}
        return 0;
    }

    private Jindu hangZhuan(ResultSet res) throws Exception
    {
        Jindu o = new Jindu();          o.setId(res.getInt("id"));          o.setJinduBianhao(res.getString("jindu_bianhao"));
         o.setGoujianId(res.getInt("goujian_id"));
         o.setJinduBai(res.getInt("jindu_bai"));
         o.setGengxinShijian(res.getString("gengxin_shijian"));
         o.setShijianTianshu(res.getInt("shijian_tianshu"));         o.setChuangjianShijian(res.getString("create_time"));
        return o;
    }
}