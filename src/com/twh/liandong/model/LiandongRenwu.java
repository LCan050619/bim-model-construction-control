package com.twh.liandong.model;

public class LiandongRenwu
{
    private int id;      private String renwuBianhao;      private int goujianId;
     private String renwuMingcheng;      private String qianzhiGoujian;      private String jihuaRiqi;
    private int zhuangtai;      private String chuangjianShijian;

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getRenwuBianhao(){return renwuBianhao;} public void setRenwuBianhao(String s){this.renwuBianhao=s;}
    public int getGoujianId(){return goujianId;} public void setGoujianId(int v){this.goujianId=v;}
    public String getRenwuMingcheng(){return renwuMingcheng;} public void setRenwuMingcheng(String s){this.renwuMingcheng=s;}
    public String getQianzhiGoujian(){return qianzhiGoujian;} public void setQianzhiGoujian(String s){this.qianzhiGoujian=s;}
    public String getJihuaRiqi(){return jihuaRiqi;} public void setJihuaRiqi(String s){this.jihuaRiqi=s;}
    public int getZhuangtai(){return zhuangtai;} public void setZhuangtai(int zt){this.zhuangtai=zt;}
    public String getChuangjianShijian(){return chuangjianShijian;} public void setChuangjianShijian(String s){this.chuangjianShijian=s;}
}