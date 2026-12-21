package com.twh.liandong.util;

import com.twh.liandong.dao.GoujianDao;
 import com.twh.liandong.dao.JinduDao;
 import com.twh.liandong.dao.LiandongRenwuDao;
 import com.twh.liandong.model.Goujian;
import com.twh.liandong.model.LiandongRenwu;

import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;

public class GuanjianXianlu
{

    // 关键线路：把构件按前置依赖串成图，找累计工期最长的那条路
    public static List<Goujian> guanjianGoujian()
    {
        List<Goujian> quanbu = new GoujianDao().listAll();
         Map<String, Goujian> biao = new HashMap<>();
         for (Goujian gj : quanbu) biao.put(gj.getGoujianBianhao(), gj);

        Map<String, List<String>> houji = new HashMap<>();
         Map<String, Integer> ruduer = new HashMap<>();
        for (Goujian gj : quanbu)
        {
            houji.put(gj.getGoujianBianhao(), new ArrayList<String>());
             ruduer.put(gj.getGoujianBianhao(), 0);
        }
        List<LiandongRenwu> renwu = new LiandongRenwuDao().listAll();
        for (LiandongRenwu rw : renwu)
        {
            Goujian gj = biao.get(bianhaoOf(rw.getGoujianId()));
             if (gj == null) continue;
             String qz = rw.getQianzhiGoujian();
             if (qz == null) continue;
            String[] arr = qz.split("[,，、;；]");
            for (String bh : arr)
            {
                String q = bh.trim();
                 if (q.length() == 0 || !biao.containsKey(q)) continue;
                 houji.get(q).add(gj.getGoujianBianhao());
                ruduer.put(gj.getGoujianBianhao(), ruduer.get(gj.getGoujianBianhao()) + 1);
            }
        }

        Map<String, Double> zuiYuan = new HashMap<>();
         Map<String, String> qianyi = new HashMap<>();
        for (Goujian gj : quanbu) zuiYuan.put(gj.getGoujianBianhao(), gongqi(gj));

        List<String> duilie = new ArrayList<>();
         for (Goujian gj : quanbu) if (ruduer.get(gj.getGoujianBianhao()) == 0) duilie.add(gj.getGoujianBianhao());
         int head = 0;
        while (head < duilie.size())
        {
            String cur = duilie.get(head++);
            for (String nx : houji.get(cur))
            {
                double xin = zuiYuan.get(cur) + gongqi(biao.get(nx));
                if (xin > zuiYuan.get(nx))
                {
                    zuiYuan.put(nx, xin);
                     qianyi.put(nx, cur);
                }
                ruduer.put(nx, ruduer.get(nx) - 1);
                 if (ruduer.get(nx) == 0) duilie.add(nx);
            }
        }

        String zhong = null;
         double max = -1;
        for (Goujian gj : quanbu)
        {
            if (zuiYuan.get(gj.getGoujianBianhao()) > max)
            {
                max = zuiYuan.get(gj.getGoujianBianhao());
                 zhong = gj.getGoujianBianhao();
            }
        }
        List<String> luxian = new ArrayList<>();
         String cur = zhong;
        while (cur != null)
        {
            luxian.add(0, cur);
             cur = qianyi.get(cur);
        }
        List<Goujian> jieguo = new ArrayList<>();
         for (String bh : luxian) if (biao.containsKey(bh)) jieguo.add(biao.get(bh));
        return jieguo;
    }

    public static int zongGongqi()
    {
        double he = 0;
         for (Goujian gj : guanjianGoujian()) he += gongqi(gj);
        return (int) Math.round(he);
    }

    public static String luxianMingcheng()
    {
        List<Goujian> lie = guanjianGoujian();
         if (lie.isEmpty()) return "无";
         StringBuilder sb = new StringBuilder();
        for (int i = 0;
 i < lie.size();
i++)
        {
            sb.append(lie.get(i).getGoujianBianhao());
             if (i < lie.size() - 1) sb.append(" → ");
        }
        return sb.toString();
    }

    private static double gongqi(Goujian gj)
    {
        if (gj == null) return 0;
         com.twh.liandong.model.Jindu jd = new JinduDao().getZuiXinByGoujian(gj.getId());
        if (jd != null && jd.getShijianTianshu() > 0) return jd.getShijianTianshu();
        return 7;
    }

    private static String bianhaoOf(int id)
    {
        Goujian gj = new GoujianDao().getById(id);
        return gj == null ? "" : gj.getGoujianBianhao();
    }
}