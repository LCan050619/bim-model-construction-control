package com.twh.liandong.util;

public class Changliang
{

    public static final String APP_NAME = "BIM模型驱动施工全过程联动管控软件";
     public static final String APP_VER = "V2.0";

    private static String jichuMulu()
    {
        try
        {
            java.io.File f = new java.io.File(Changliang.class.getProtectionDomain().getCodeSource().getLocation().toURI());
             java.io.File p = f.getParentFile();
            if (p != null) return p.getAbsolutePath();
        } catch (Exception e) {}
        return ".";
    }
    public static final String APP_BASE = jichuMulu();
     public static final String DB_PATH = APP_BASE + java.io.File.separator + "data" + java.io.File.separator + "liandong.db";
    public static final String DB_URL = "jdbc:sqlite:" + DB_PATH;

    public static final int GJ_SHEJI = 0;
     public static final int GJ_SHENHUA = 1;
     public static final int GJ_JIAGONG = 2;
     public static final int GJ_ANZHUANG = 3;
    public static final int GJ_WANCHENG = 4;

    public static final int RW_DAIQIDONG = 0;
     public static final int RW_JINXINGZHONG = 1;
     public static final int RW_YIWANGCHENG = 2;
     public static final int RW_YUJING = 3;

    public static final int YJ_WCL = 0;
     public static final int YJ_YCL = 1;

    public static final int YH_QIYONG = 1;
     public static final int YH_JINYONG = 0;

    public static final String DEFAULT_ADMIN = "admin";
     public static final String DEFAULT_PWD = "123456";

    public static String DANGQIAN_YONGHU = DEFAULT_ADMIN;
}