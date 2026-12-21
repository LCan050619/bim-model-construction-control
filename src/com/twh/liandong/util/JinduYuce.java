package com.twh.liandong.util;

import com.twh.liandong.dao.GoujianDao;
 import com.twh.liandong.dao.JinduDao;
 import com.twh.liandong.model.Goujian;
 import com.twh.liandong.model.Jindu;

import java.util.ArrayList;
 import java.util.List;

public class JinduYuce
{

    // 进度预测：按已用天数和当前完成百分比，线性外推剩余工期，再跟计划日期比提前还是滞后
    public static String yuCeWanGong(int goujianId)
    {
        Jindu jd = new JinduDao().getZuiXinByGoujian(goujianId);
         int bai = jd == null ? 0 : jd.getJinduBai();
         int tian = jd == null ? 0 : jd.getShijianTianshu();
        if (bai <= 0 || tian <= 0) return "数据不足";
         double shengyu = (100.0 - bai) * tian / bai;
        return RiqiGongju.addDays(RiqiGongju.today(), (int) Math.round(shengyu));
    }

    public static int tiqianHihou(int goujianId)
    {
        Goujian gj = new GoujianDao().getById(goujianId);
         if (gj == null || gj.getJihuaRiqi() == null) return 0;
         String yuce = yuCeWanGong(goujianId);
        if ("数据不足".equals(yuce)) return 0;
        return RiqiGongju.diffDays(gj.getJihuaRiqi(), yuce);
    }

    public static List<String> mokuaiZhaiyao()
    {
        List<String> jieguo = new ArrayList<>();
         List<Goujian> quanbu = new GoujianDao().listAll();
         int tiqian = 0, zhihou = 0, zhengchang = 0;
        for (Goujian gj : quanbu)
        {
            int d = tiqianHihou(gj.getId());
            if (gj.getZhuangtai() == Changliang.GJ_WANCHENG) { zhengchang++; continue; }
            if (d < 0) tiqian++;
             else if (d > 0) zhihou++;
             else zhengchang++;
        }
        jieguo.add("构件总数：" + quanbu.size());
         jieguo.add("预测提前：" + tiqian + " 项");
         jieguo.add("预测滞后：" + zhihou + " 项");
         jieguo.add("预测正常：" + zhengchang + " 项");
        return jieguo;
    }

    public static String pingjunTiqianHihou()
    {
        List<Goujian> quanbu = new GoujianDao().listAll();
         if (quanbu.isEmpty()) return "0";
         double he = 0;
         int cnt = 0;
        for (Goujian gj : quanbu)
        {
            if (gj.getZhuangtai() == Changliang.GJ_WANCHENG) continue;
             he += tiqianHihou(gj.getId());
             cnt++;
        }
        if (cnt == 0) return "0";
        return String.format("%.1f", he / cnt);
    }
}