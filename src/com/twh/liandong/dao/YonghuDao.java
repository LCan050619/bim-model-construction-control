package com.twh.liandong.dao;

import com.twh.liandong.db.ShujukuLianjie;
import com.twh.liandong.model.Yonghu;
import com.twh.liandong.util.Md5Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.List;

public class YonghuDao
{

    public Yonghu login(String usr, String pwd)
    {
        try
        {
            Connection conn = ShujukuLianjie.getConn();
            PreparedStatement stmt = conn.prepareStatement(
            "select * from t_user where yonghuming=? and password=? and zhuangtai=1");
            stmt.setString(1, usr);
            stmt.setString(2, Md5Util.md5(pwd));
            ResultSet res = stmt.executeQuery();
            if (res.next())
            {
                Yonghu u = hangZhuanYonghu(res);                  res.close();  stmt.close();
                return u;
            }
        } catch (Exception e) {}
        return null;
    }

    public List<Yonghu> listAll()
    {
        List<Yonghu> liebiao = new ArrayList<>();
        try
        {
            ResultSet res = ShujukuLianjie.getConn().createStatement().executeQuery("select * from t_user order by id");
            while (res.next()) liebiao.add(hangZhuanYonghu(res));
        } catch (Exception e) {}
        return liebiao;
    }

    public boolean add(Yonghu u)
    {
        try (Connection conn = ShujukuLianjie.getConn();
        PreparedStatement stmt = conn.prepareStatement(
        "insert into t_user(yonghuming,password,zhenshi_mingcheng,juese,zhuangtai,create_time) values(?,?,?,?,?,?)"))
        {
            stmt.setString(1, u.getYonghuming());
            stmt.setString(2, Md5Util.md5(u.getPassword()));
            stmt.setString(3, u.getZhenshiMingcheng());
            stmt.setString(4, u.getJuese());              stmt.setInt(5, u.getZhuangtai());              stmt.setString(6, u.getChuangjianShijian());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean update(Yonghu u)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement(
            "update t_user set zhenshi_mingcheng=?,juese=?,zhuangtai=? where id=?");
            stmt.setString(1, u.getZhenshiMingcheng());
            stmt.setString(2, u.getJuese());
            stmt.setInt(3, u.getZhuangtai());              stmt.setInt(4, u.getId());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean delete(int id)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("delete from t_user where id=?");              stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean changePwd(int id, String newPwd)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("update t_user set password=? where id=?");
            stmt.setString(1, Md5Util.md5(newPwd));
            stmt.setInt(2, id);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {}
        return false;
    }

    public boolean resetPwd(int id) { return changePwd(id, "123456"); }

    public Yonghu getById(int id)
    {
        try
        {
            PreparedStatement stmt = ShujukuLianjie.getConn().prepareStatement("select * from t_user where id=?");              stmt.setInt(1, id);
            ResultSet res = stmt.executeQuery();              if (res.next()) return hangZhuanYonghu(res);
        } catch (Exception e) {}
        return null;
    }

    private Yonghu hangZhuanYonghu(ResultSet res) throws Exception
    {
        Yonghu u = new Yonghu();          u.setId(res.getInt("id"));          u.setYonghuming(res.getString("yonghuming"));
         u.setPassword(res.getString("password"));
         u.setZhenshiMingcheng(res.getString("zhenshi_mingcheng"));
         u.setJuese(res.getString("juese"));
         u.setZhuangtai(res.getInt("zhuangtai"));         u.setChuangjianShijian(res.getString("create_time"));
        return u;
    }
}