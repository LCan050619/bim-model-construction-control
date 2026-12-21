package com.twh.liandong.util;

import com.twh.liandong.dao.GoujianDao;
 import com.twh.liandong.dao.LiandongRenwuDao;
 import com.twh.liandong.model.Goujian;
 import com.twh.liandong.model.LiandongRenwu;

import java.util.ArrayList;
 import java.util.List;

public class LiandongFenxi
{

    // 联动分析：构件状态一变，就看看哪些后续任务能启动、哪些被前置卡住
    public static List<LiandongRenwu> keQidongRenwu()
    {
        List<LiandongRenwu> jieguo = new ArrayList<>();
         List<LiandongRenwu> quanbu = new LiandongRenwuDao().listAll();
        for (LiandongRenwu rw : quanbu)
        {
            if (rw.getZhuangtai() != Changliang.RW_DAIQIDONG) continue;
             if (qianzhiDouWanCheng(rw)) jieguo.add(rw);
        }
        return jieguo;
    }

    // 前置构件里只要有一个没做到完成状态，这个任务就归到阻塞列表
    public static List<LiandongRenwu> zuSeRenwu()
    {
        List<LiandongRenwu> jieguo = new ArrayList<>();
         List<LiandongRenwu> quanbu = new LiandongRenwuDao().listAll();
        for (LiandongRenwu rw : quanbu)
        {
            if (rw.getZhuangtai() != Changliang.RW_DAIQIDONG) continue;
             if (!qianzhiDouWanCheng(rw)) jieguo.add(rw);
        }
        return jieguo;
    }

    // 计划日期已经过了任务还没做完，就算预警，提前抛给预警面板
    public static List<LiandongRenwu> yujingRenwu()
    {
        List<LiandongRenwu> jieguo = new ArrayList<>();
         String jinTian = RiqiGongju.today();
         List<LiandongRenwu> quanbu = new LiandongRenwuDao().listAll();
        for (LiandongRenwu rw : quanbu)
        {
            if (rw.getZhuangtai() == Changliang.RW_YIWANGCHENG) continue;
             if (rw.getJihuaRiqi() == null || rw.getJihuaRiqi().length() == 0) continue;
            if (RiqiGongju.diffDays(rw.getJihuaRiqi(), jinTian) > 0) jieguo.add(rw);
        }
        return jieguo;
    }

    private static boolean qianzhiDouWanCheng(LiandongRenwu rw)
    {
        String qz = rw.getQianzhiGoujian();
         if (qz == null || qz.trim().length() == 0) return true;
         String[] arr = qz.split("[,，、;；]");
        GoujianDao dao = new GoujianDao();
        for (String bh : arr)
        {
            String bianhao = bh.trim();
             if (bianhao.length() == 0) continue;
             Goujian gj = dao.getByBianhao(bianhao);
             if (gj == null) return false;
            if (gj.getZhuangtai() != Changliang.GJ_WANCHENG) return false;
        }
        return true;
    }

    public static String zhaiyao()
    {
        int ke = keQidongRenwu().size();
         int zu = zuSeRenwu().size();
         int yj = yujingRenwu().size();
        return "可启动 " + ke + " 项，阻塞 " + zu + " 项，预警 " + yj + " 项";
    }
}