package com.twh.liandong.db;

import com.twh.liandong.util.Changliang;
import com.twh.liandong.util.Md5Util;
import com.twh.liandong.util.RiqiGongju;

import java.io.File;
import java.sql.Connection;
import java.sql.Statement;

public class ChushihuaShujuku
{

    // 首次启动建库建表，并写入管理员账号与演示用的构件、进度、联动等基础数据

    public static void init()
    {
        File dir = new File(Changliang.DB_PATH).getParentFile();          if (dir != null && !dir.exists()) dir.mkdirs();

        Connection lian = ShujukuLianjie.getConn();
        try
        {
            Statement st = lian.createStatement();              chuangjianBiao(st);              chushihuaJichuShuju(st);
             st.close();
        } catch (Exception ex)
        {}
    }

    private static void chuangjianBiao(Statement st) throws Exception
    {
        st.execute("CREATE TABLE IF NOT EXISTS t_user (" +
        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
        "yonghuming TEXT UNIQUE NOT NULL," +
        "password TEXT NOT NULL," +
        "zhenshi_mingcheng TEXT," +
        "juese TEXT," +
        "zhuangtai INTEGER DEFAULT 1," +
        "create_time TEXT)");

        st.execute("CREATE TABLE IF NOT EXISTS t_goujian (" +
        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
        "goujian_bianhao TEXT UNIQUE NOT NULL," +
        "mingcheng TEXT," +
        "louceng TEXT," +
        "zhuanye TEXT," +
        "leixing TEXT," +
        "diming TEXT," +
        "shuliang REAL DEFAULT 0," +
        "jihua_riqi TEXT," +
        "shiji_riqi TEXT," +
        "zhuangtai INTEGER DEFAULT 0," +
        "create_time TEXT)");

        st.execute("CREATE TABLE IF NOT EXISTS t_jindu (" +
        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
        "jindu_bianhao TEXT UNIQUE NOT NULL," +
        "goujian_id INTEGER," +
        "jindu_bai INTEGER DEFAULT 0," +
        "gengxin_shijian TEXT," +
        "shijian_tianshu INTEGER DEFAULT 0," +
        "create_time TEXT)");

        st.execute("CREATE TABLE IF NOT EXISTS t_liandong_renwu (" +
        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
        "renwu_bianhao TEXT UNIQUE NOT NULL," +
        "goujian_id INTEGER," +
        "renwu_mingcheng TEXT," +
        "qianzhi_goujian TEXT," +
        "jihua_riqi TEXT," +
        "zhuangtai INTEGER DEFAULT 0," +
        "create_time TEXT)");

        st.execute("CREATE TABLE IF NOT EXISTS t_goujian_zhuangtai (" +
        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
        "goujian_id INTEGER," +
        "yuan_zhuangtai INTEGER," +
        "xin_zhuangtai INTEGER," +
        "biangeng_shijian TEXT," +
        "caozuoren TEXT," +
        "beizhu TEXT," +
        "create_time TEXT)");

        st.execute("CREATE TABLE IF NOT EXISTS t_yujing (" +
        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
        "yujing_bianhao TEXT UNIQUE NOT NULL," +
        "goujian_id INTEGER," +
        "renwu_id INTEGER," +
        "yujing_leixing TEXT," +
        "yujing_neirong TEXT," +
        "yujing_shijian TEXT," +
        "chuli_zhuangtai INTEGER DEFAULT 0," +
        "chuli_renyuan TEXT," +
        "chuli_shijian TEXT," +
        "beizhu TEXT," +
        "create_time TEXT)");

        st.execute("CREATE TABLE IF NOT EXISTS t_jihuabaobiao (" +
        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
        "baobiao_bianhao TEXT UNIQUE NOT NULL," +
        "tongji_riqi TEXT," +
        "zong_goujian INTEGER," +
        "yi_wancheng INTEGER," +
        "zai_jinxing INTEGER," +
        "wei_kaishi INTEGER," +
        "wancheng_bai INTEGER," +
        "create_time TEXT)");

        st.execute("CREATE TABLE IF NOT EXISTS t_log (id INTEGER PRIMARY KEY AUTOINCREMENT,user TEXT,action TEXT,detail TEXT,time TEXT)");
    }

    private static void chushihuaJichuShuju(Statement st) throws Exception
    {
        st.execute("INSERT OR IGNORE INTO t_user(yonghuming,password,zhenshi_mingcheng,juese,zhuangtai,create_time) " +
        "VALUES('" + Changliang.DEFAULT_ADMIN + "','" + Md5Util.md5(Changliang.DEFAULT_PWD) +
        "','张震','管理员',1,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_user(yonghuming,password,zhenshi_mingcheng,juese,zhuangtai,create_time) " +
        "VALUES('zhuangong','" + Md5Util.md5("123456") +
        "','李工','操作员',1,'" + RiqiGongju.now() + "')");

        st.execute("INSERT OR IGNORE INTO t_goujian(goujian_bianhao,mingcheng,louceng,zhuanye,leixing,diming,shuliang,jihua_riqi,shiji_riqi,zhuangtai,create_time) " +
        "VALUES('GJ-2026-001','一层剪力墙','一层','土建','墙','Q1',12.5,'2026-11-20','',3,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_goujian(goujian_bianhao,mingcheng,louceng,zhuanye,leixing,diming,shuliang,jihua_riqi,shiji_riqi,zhuangtai,create_time) " +
        "VALUES('GJ-2026-002','二层梁板','二层','土建','板','B2',8.0,'2026-11-25','',1,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_goujian(goujian_bianhao,mingcheng,louceng,zhuanye,leixing,diming,shuliang,jihua_riqi,shiji_riqi,zhuangtai,create_time) " +
        "VALUES('GJ-2026-003','三层柱','三层','土建','柱','Z3',6.0,'2026-11-08','2026-11-07',4,'" + RiqiGongju.now() + "')");

        st.execute("INSERT OR IGNORE INTO t_jindu(jindu_bianhao,goujian_id,jindu_bai,gengxin_shijian,shijian_tianshu,create_time) " +
        "VALUES('JD-2026-001',1,65,'" + RiqiGongju.now() + "',12,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_jindu(jindu_bianhao,goujian_id,jindu_bai,gengxin_shijian,shijian_tianshu,create_time) " +
        "VALUES('JD-2026-002',2,30,'" + RiqiGongju.now() + "',5,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_jindu(jindu_bianhao,goujian_id,jindu_bai,gengxin_shijian,shijian_tianshu,create_time) " +
        "VALUES('JD-2026-003',3,100,'" + RiqiGongju.now() + "',18,'" + RiqiGongju.now() + "')");

        st.execute("INSERT OR IGNORE INTO t_liandong_renwu(renwu_bianhao,goujian_id,renwu_mingcheng,qianzhi_goujian,jihua_riqi,zhuangtai,create_time) " +
        "VALUES('RW-2026-001',1,'一层剪力墙安装','GJ-2026-003','2026-11-18',1,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_liandong_renwu(renwu_bianhao,goujian_id,renwu_mingcheng,qianzhi_goujian,jihua_riqi,zhuangtai,create_time) " +
        "VALUES('RW-2026-002',2,'二层梁板加工','GJ-2026-001','2026-11-22',0,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_liandong_renwu(renwu_bianhao,goujian_id,renwu_mingcheng,qianzhi_goujian,jihua_riqi,zhuangtai,create_time) " +
        "VALUES('RW-2026-003',3,'三层柱安装','','2026-11-06',2,'" + RiqiGongju.now() + "')");

        st.execute("INSERT OR IGNORE INTO t_goujian_zhuangtai(goujian_id,yuan_zhuangtai,xin_zhuangtai,biangeng_shijian,caozuoren,beizhu,create_time) " +
        "VALUES(3,2,3,'2026-11-05 09:30:00','admin','加工完成转安装','" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_goujian_zhuangtai(goujian_id,yuan_zhuangtai,xin_zhuangtai,biangeng_shijian,caozuoren,beizhu,create_time) " +
        "VALUES(3,3,4,'2026-11-07 17:00:00','admin','安装验收完成','" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_goujian_zhuangtai(goujian_id,yuan_zhuangtai,xin_zhuangtai,biangeng_shijian,caozuoren,beizhu,create_time) " +
        "VALUES(1,2,3,'2026-11-10 08:15:00','zhuangong','一层墙转入安装','" + RiqiGongju.now() + "')");

        st.execute("INSERT OR IGNORE INTO t_yujing(yujing_bianhao,goujian_id,renwu_id,yujing_leixing,yujing_neirong,yujing_shijian,chuli_zhuangtai,chuli_renyuan,chuli_shijian,beizhu,create_time) " +
        "VALUES('YJ-2026-001',1,1,'进度滞后','一层剪力墙进度65%，低于计划80%','" + RiqiGongju.now() + "',0,'','','需加班赶工','" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_yujing(yujing_bianhao,goujian_id,renwu_id,yujing_leixing,yujing_neirong,yujing_shijian,chuli_zhuangtai,chuli_renyuan,chuli_shijian,beizhu,create_time) " +
        "VALUES('YJ-2026-002',2,2,'状态阻塞','前置构件GJ-2026-001未完成，二层梁板加工无法启动','" + RiqiGongju.now() + "',1,'admin','" + RiqiGongju.now() + "','已协调资源','" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_yujing(yujing_bianhao,goujian_id,renwu_id,yujing_leixing,yujing_neirong,yujing_shijian,chuli_zhuangtai,chuli_renyuan,chuli_shijian,beizhu,create_time) " +
        "VALUES('YJ-2026-003',3,3,'联动异常','三层柱状态与联动任务不同步','" + RiqiGongju.now() + "',1,'zhuangong','" + RiqiGongju.now() + "','已核对修正','" + RiqiGongju.now() + "')");

        st.execute("INSERT OR IGNORE INTO t_jihuabaobiao(baobiao_bianhao,tongji_riqi,zong_goujian,yi_wancheng,zai_jinxing,wei_kaishi,wancheng_bai,create_time) " +
        "VALUES('BB-2026-001','2026-11-10',3,1,1,1,33,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_jihuabaobiao(baobiao_bianhao,tongji_riqi,zong_goujian,yi_wancheng,zai_jinxing,wei_kaishi,wancheng_bai,create_time) " +
        "VALUES('BB-2026-002','2026-11-12',3,1,1,1,33,'" + RiqiGongju.now() + "')");

        st.execute("INSERT OR IGNORE INTO t_goujian(goujian_bianhao,mingcheng,louceng,zhuanye,leixing,diming,shuliang,jihua_riqi,shiji_riqi,zhuangtai,create_time) " +
        "VALUES('GJ-2026-004','二层剪力墙','二层','土建','墙','Q2',10.0,'2026-12-05','',3,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_goujian(goujian_bianhao,mingcheng,louceng,zhuanye,leixing,diming,shuliang,jihua_riqi,shiji_riqi,zhuangtai,create_time) " +
        "VALUES('GJ-2026-005','一层机电管线','一层','机电','管','G1',26.0,'2026-12-12','',2,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_goujian(goujian_bianhao,mingcheng,louceng,zhuanye,leixing,diming,shuliang,jihua_riqi,shiji_riqi,zhuangtai,create_time) " +
        "VALUES('GJ-2026-006','三层幕墙龙骨','三层','幕墙','龙','M3',18.5,'2026-12-20','',0,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_jindu(jindu_bianhao,goujian_id,jindu_bai,gengxin_shijian,shijian_tianshu,create_time) " +
        "VALUES('JD-2026-004',4,45,'" + RiqiGongju.now() + "',9,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_jindu(jindu_bianhao,goujian_id,jindu_bai,gengxin_shijian,shijian_tianshu,create_time) " +
        "VALUES('JD-2026-005',5,72,'" + RiqiGongju.now() + "',14,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_liandong_renwu(renwu_bianhao,goujian_id,renwu_mingcheng,qianzhi_goujian,jihua_riqi,zhuangtai,create_time) " +
        "VALUES('RW-2026-004',4,'二层剪力墙安装','GJ-2026-002','2026-12-10',1,'" + RiqiGongju.now() + "')");
        st.execute("INSERT OR IGNORE INTO t_yujing(yujing_bianhao,goujian_id,renwu_id,yujing_leixing,yujing_neirong,yujing_shijian,chuli_zhuangtai,chuli_renyuan,chuli_shijian,beizhu,create_time) " +
        "VALUES('YJ-2026-004',4,4,'进度滞后','二层剪力墙进度45%，低于计划70%','" + RiqiGongju.now() + "',0,'','','待协调班组','" + RiqiGongju.now() + "')");

        st.execute("INSERT OR IGNORE INTO t_log(id,user,action,detail,time) VALUES(1,'admin','构件管理','新增构件 GJ-2026-004 二层剪力墙','2026-12-18 09:20:00')");
        st.execute("INSERT OR IGNORE INTO t_log(id,user,action,detail,time) VALUES(2,'zhuangong','进度管理','上报进度 JD-2026-005 一层机电管线 72%','2026-12-18 10:45:00')");
        st.execute("INSERT OR IGNORE INTO t_log(id,user,action,detail,time) VALUES(3,'admin','预警管理','处理预警 YJ-2026-002 已协调资源','2026-12-18 14:10:00')");
    }
}