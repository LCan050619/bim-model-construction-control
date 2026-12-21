package com.twh.liandong.model;

public class GoujianZhuangtai
{
    private int id;      private int goujianId;      private int yuanZhuangtai;
     private int xinZhuangtai;      private String biangengShijian;      private String caozuoren;
    private String beizhu;      private String chuangjianShijian;

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public int getGoujianId(){return goujianId;} public void setGoujianId(int v){this.goujianId=v;}
    public int getYuanZhuangtai(){return yuanZhuangtai;} public void setYuanZhuangtai(int v){this.yuanZhuangtai=v;}
    public int getXinZhuangtai(){return xinZhuangtai;} public void setXinZhuangtai(int v){this.xinZhuangtai=v;}
    public String getBiangengShijian(){return biangengShijian;} public void setBiangengShijian(String s){this.biangengShijian=s;}
    public String getCaozuoren(){return caozuoren;} public void setCaozuoren(String s){this.caozuoren=s;}
    public String getBeizhu(){return beizhu;} public void setBeizhu(String s){this.beizhu=s;}
    public String getChuangjianShijian(){return chuangjianShijian;} public void setChuangjianShijian(String s){this.chuangjianShijian=s;}
}