package com.twh.liandong.model;

public class Yonghu
{
    private int id;      private String yonghuming;      private String password;
     private String zhenshiMingcheng;      private String juese;      private int zhuangtai;
    private String chuangjianShijian;

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getYonghuming(){return yonghuming;} public void setYonghuming(String yonghuming){this.yonghuming=yonghuming;}
    public String getPassword(){return password;} public void setPassword(String password){this.password=password;}
    public String getZhenshiMingcheng(){
    return zhenshiMingcheng;
    }
    public void setZhenshiMingcheng(String zhenshiMingcheng){
    this.zhenshiMingcheng=zhenshiMingcheng;
    }
    public String getJuese(){return juese;} public void setJuese(String juese){this.juese=juese;}
    public int getZhuangtai(){return zhuangtai;} public void setZhuangtai(int zhuangtai){this.zhuangtai=zhuangtai;}
    public String getChuangjianShijian(){
    return chuangjianShijian;
    }
    public void setChuangjianShijian(String chuangjianShijian){
    this.chuangjianShijian=chuangjianShijian;
    }
}