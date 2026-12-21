package com.twh.liandong.ui;

import com.twh.liandong.dao.*;
import com.twh.liandong.model.*;
 import com.twh.liandong.util.Changliang;
 import com.twh.liandong.util.GuanjianXianlu;
 import com.twh.liandong.util.JinduYuce;
 import com.twh.liandong.util.LiandongFenxi;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
 import java.util.List;

public class TongjiPanel extends JPanel
{

    private TongjiDao dao = new TongjiDao();      private JPanel tubiaoMianban;      private JPanel fxMianban;

    public TongjiPanel()
    {
        setLayout(new BorderLayout(0, 12));          setBackground(Zhuti.BG);

        JPanel ding = new JPanel(new GridLayout(1, 4, 16, 0));
        ding.setBackground(Zhuti.BG);
        ding.add(Zhuti.kpi("构件总数", new JLabel(String.valueOf(dao.goujianCount())), Zhuti.PRIMARY, "◆"));
        ding.add(Zhuti.kpi("已完成构件", new JLabel(String.valueOf(dao.yiWanchengGoujian())), Zhuti.ACCENT, "√"));
        ding.add(Zhuti.kpi("联动任务", new JLabel(String.valueOf(dao.renwuCount())), Zhuti.ORANGE, "→"));
        ding.add(Zhuti.kpi("未处理预警", new JLabel(String.valueOf(dao.weichuliYujing())), Zhuti.DANGER, "▲"));
        JPanel tou = new JPanel(new BorderLayout(0, 2)); tou.setBackground(Zhuti.BG); tou.add(ding, BorderLayout.CENTER);
        JPanel gongju = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4)); gongju.setBackground(Zhuti.BG);
        String[][] bb = {{"导出构件", "模型构件清单"}, {"导出进度", "施工进度清单"}, {"导出任务", "联动任务清单"}, {"导出预警", "预警记录清单"}, {"导出报表", "计划统计报表"}};
        for (String[] b : bb) { JButton an = Zhuti.ghostBtn(b[0]); an.addActionListener(e -> dc(b[1])); gongju.add(an); }
        tou.add(gongju, BorderLayout.SOUTH); add(tou, BorderLayout.NORTH);

        tubiaoMianban = new JPanel(new GridLayout(1, 2, 16, 0));
        tubiaoMianban.setBackground(Zhuti.BG);
        add(tubiaoMianban, BorderLayout.CENTER);

        fxMianban = new JPanel(new GridLayout(1, 3, 16, 0));          fxMianban.setBackground(Zhuti.BG);          add(fxMianban, BorderLayout.SOUTH);

        shuaxin();
    }

    // 报表导出：5 类业务清单生成 UTF-8 CSV
    private void dc(String ming)
    {
        try
        {
            File dir = new File("reports"); if (!dir.exists()) dir.mkdirs();
            File f = new File(dir, ming + "_" + com.twh.liandong.util.RiqiGongju.today().replace("-", "") + ".csv");
            OutputStreamWriter w = new OutputStreamWriter(new FileOutputStream(f), "UTF-8"); w.write('\ufeff');
            GoujianDao gd = new GoujianDao();
            if ("模型构件清单".equals(ming))
            {
                w.write("构件编号,名称,楼层,专业,类型,底模,数量,计划日期,实际日期,状态,创建时间\n");
                for (Goujian o : gd.listAll()) w.write(o.getGoujianBianhao() + "," + o.getMingcheng() + "," + o.getLouceng() + "," + o.getZhuanye() + "," + o.getLeixing() + "," + o.getDiming() + "," + o.getShuliang() + "," + o.getJihuaRiqi() + "," + (o.getShijiRiqi() == null ? "" : o.getShijiRiqi()) + "," + UiUtil.goujianZhuangtai(o.getZhuangtai()) + "," + o.getChuangjianShijian() + "\n");
            } else if ("施工进度清单".equals(ming))
            {
                w.write("进度编号,构件编号,构件名称,进度百分比,更新时间,实际天数,创建时间\n");
                for (Jindu o : new JinduDao().listAll()) { Goujian gj = gd.getById(o.getGoujianId());
                    w.write(o.getJinduBianhao() + "," + (gj == null ? "" : gj.getGoujianBianhao()) + "," + (gj == null ? "" : gj.getMingcheng()) + "," + o.getJinduBai() + "," + o.getGengxinShijian() + "," + o.getShijianTianshu() + "," + o.getChuangjianShijian() + "\n"); }
            } else if ("联动任务清单".equals(ming))
            {
                w.write("任务编号,构件编号,任务名称,前置构件,计划日期,状态,创建时间\n");
                for (LiandongRenwu o : new LiandongRenwuDao().listAll()) { Goujian gj = gd.getById(o.getGoujianId());
                    w.write(o.getRenwuBianhao() + "," + (gj == null ? "" : gj.getGoujianBianhao()) + "," + o.getRenwuMingcheng() + "," + (o.getQianzhiGoujian() == null ? "" : o.getQianzhiGoujian()) + "," + o.getJihuaRiqi() + "," + UiUtil.renwuZhuangtai(o.getZhuangtai()) + "," + o.getChuangjianShijian() + "\n"); }
            } else if ("预警记录清单".equals(ming))
            {
                w.write("预警编号,构件编号,任务编号,预警类型,预警内容,预警时间,处理状态,处理人,处理时间,备注\n");
                LiandongRenwuDao rd = new LiandongRenwuDao();
                for (Yujing o : new YujingDao().listAll()) { Goujian gj = gd.getById(o.getGoujianId()); LiandongRenwu rw = o.getRenwuId() > 0 ? rd.getById(o.getRenwuId()) : null;
                    w.write(o.getYujingBianhao() + "," + (gj == null ? "" : gj.getGoujianBianhao()) + "," + (rw == null ? "" : rw.getRenwuBianhao()) + "," + o.getYujingLeixing() + "," + o.getYujingNeirong() + "," + o.getYujingShijian() + "," + UiUtil.chuliZhuangtai(o.getChuliZhuangtai()) + "," + (o.getChuliRenyuan() == null ? "" : o.getChuliRenyuan()) + "," + (o.getChuliShijian() == null ? "" : o.getChuliShijian()) + "," + (o.getBeizhu() == null ? "" : o.getBeizhu()) + "\n"); }
            } else if ("计划统计报表".equals(ming))
            {
                w.write("报表编号,统计日期,构件总数,已完成,进行中,未开始,完成百分比,创建时间\n");
                for (Jihuabaobiao o : new JihuabaobiaoDao().listAll()) w.write(o.getBaobiaoBianhao() + "," + o.getTongjiRiqi() + "," + o.getZongGoujian() + "," + o.getYiWancheng() + "," + o.getZaiJinxing() + "," + o.getWeiKaishi() + "," + o.getWanchengBai() + "%," + o.getChuangjianShijian() + "\n");
            }
            w.close(); LogDao.ji("报表导出", "导出报表 " + ming);
            UiUtil.msg(this, "导出成功：" + f.getAbsolutePath());
        } catch (Exception e) { UiUtil.msg(this, "导出失败：" + e.getMessage()); }
    }

    public void shuaxin()
    {
        tubiaoMianban.removeAll();          tubiaoMianban.add(zhuTu("构件状态分布", dao.zhuangtaiFenbu(), Zhuti.PRIMARY));
        tubiaoMianban.add(zhuTu("预警类型分布", dao.yujingLeixingFenbu(), Zhuti.DANGER));          tubiaoMianban.revalidate();
         tubiaoMianban.repaint();
         sx();
    }

    private void sx()
    {
        fxMianban.removeAll();
         fxMianban.add(liandongKapian());
         fxMianban.add(guanjianKapian());
         fxMianban.add(yuceKapian());
         fxMianban.revalidate();
        fxMianban.repaint();
    }

    private JPanel liandongKapian()
    {
        JPanel card = Zhuti.card();
         card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
         JLabel biaoti = new JLabel("联动关系分析");
         biaoti.setFont(Zhuti.FONT_H2);
        biaoti.setForeground(Zhuti.TEXT);
         biaoti.setAlignmentX(Component.LEFT_ALIGNMENT);
         card.add(biaoti);
         card.add(Box.createVerticalStrut(8));
        card.add(new JLabel("汇总：" + LiandongFenxi.zhaiyao()));
         card.add(new JLabel("可启动任务 " + LiandongFenxi.keQidongRenwu().size() + " 项（前置构件均已完成）"));
        card.add(new JLabel("阻塞任务 " + LiandongFenxi.zuSeRenwu().size() + " 项（存在未完成前置）"));
         card.add(new JLabel("预警任务 " + LiandongFenxi.yujingRenwu().size() + " 项（计划日期已过未完成）"));
        List<com.twh.liandong.model.LiandongRenwu> ke = LiandongFenxi.keQidongRenwu();
        for (int i = 0;
 i < Math.min(ke.size(), 3);
i++)
        {
            card.add(new JLabel("  · " + ke.get(i).getRenwuBianhao() + " " + ke.get(i).getRenwuMingcheng()));
        }
        return card;
    }

    private JPanel guanjianKapian()
    {
        JPanel card = Zhuti.card();
         card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
         JLabel biaoti = new JLabel("关键线路分析");
         biaoti.setFont(Zhuti.FONT_H2);
        biaoti.setForeground(Zhuti.TEXT);
         biaoti.setAlignmentX(Component.LEFT_ALIGNMENT);
         card.add(biaoti);
         card.add(Box.createVerticalStrut(8));
        card.add(new JLabel("总工期：约 " + GuanjianXianlu.zongGongqi() + " 天"));
         String lx = GuanjianXianlu.luxianMingcheng();
        if (lx.length() > 28) lx = lx.substring(0, 28) + "...";
         card.add(new JLabel("关键线路：" + lx));
         List<Goujian> gj = GuanjianXianlu.guanjianGoujian();
        card.add(new JLabel("关键构件 " + gj.size() + " 项："));
        for (int i = 0;
 i < Math.min(gj.size(), 4);
i++)
        {
            Goujian g = gj.get(i);
             card.add(new JLabel("  · " + g.getGoujianBianhao() + " " + g.getMingcheng() + "（" + UiUtil.goujianZhuangtai(g.getZhuangtai()) + "）"));
        }
        return card;
    }

    private JPanel yuceKapian()
    {
        JPanel card = Zhuti.card();
         card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
         JLabel biaoti = new JLabel("进度预测分析");
         biaoti.setFont(Zhuti.FONT_H2);
        biaoti.setForeground(Zhuti.TEXT);
         biaoti.setAlignmentX(Component.LEFT_ALIGNMENT);
         card.add(biaoti);
         card.add(Box.createVerticalStrut(8));
        for (String s : JinduYuce.mokuaiZhaiyao()) card.add(new JLabel(s));
         card.add(new JLabel("平均偏差：" + JinduYuce.pingjunTiqianHihou() + " 天（正滞后/负提前）"));
        List<Goujian> quanbu = new GoujianDao().listAll();
         int show = 0;
        for (int i = 0;
 i < quanbu.size() && show < 3;
i++)
        {
            Goujian g = quanbu.get(i);
             if (g.getZhuangtai() == Changliang.GJ_WANCHENG) continue;
             int d = JinduYuce.tiqianHihou(g.getId());
            String jieguo = d > 0 ? ("滞后 " + d + " 天") : (d < 0 ? ("提前 " + (-d) + " 天") : "按计划");
            card.add(new JLabel("  · " + g.getGoujianBianhao() + " 预测：" + JinduYuce.yuCeWanGong(g.getId()) + "（" + jieguo + "）"));
             show++;
        }
        return card;
    }

    private JPanel zhuTu(String ming, List<Object[]> ju, Color color)
    {
        JPanel ban = Zhuti.card();
         ban.setLayout(new BorderLayout());
         JLabel biaoti = new JLabel(ming);
         biaoti.setFont(Zhuti.FONT_H2);
        biaoti.setForeground(Zhuti.TEXT);
         biaoti.setBorder(new EmptyBorder(0, 0, 10, 0));
         ban.add(biaoti, BorderLayout.NORTH);

        double max = 1;
        for (Object[] o : ju)
        {
            double zhi = ((Number) o[1]).doubleValue();
             if (zhi > max) max = zhi;
        }

        final double maxVal = max;
         final List<Object[]> d = ju;
         final Color yanse = color;

        JPanel tu = new JPanel()
        {
            @Override
            protected void paintComponent(Graphics bi)
            {
                super.paintComponent(bi);
                 Graphics2D huabi = (Graphics2D) bi;
                huabi.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                 int w = getWidth();
                 int gao = getHeight();
                int zuoBian = 50, padR = 20, padT = 20, xiaBian = 50;
                 int chartW = w - zuoBian - padR;
                 int chartH = gao - padT - xiaBian;

                huabi.setColor(Zhuti.BORDER);
                 huabi.drawLine(zuoBian, padT, zuoBian, gao - xiaBian);
                huabi.drawLine(zuoBian, gao - xiaBian, w - padR, gao - xiaBian);

                if (d.isEmpty()) return;
                 int zhuKuan = chartW / d.size() / 2;
                 int gap = chartW / d.size();
                for (int i = 0;
 i < d.size();
i++)
                {
                    String label = String.valueOf(d.get(i)[0]);
                     double shu = ((Number) d.get(i)[1]).doubleValue();
                    int barH = (int) (shu / maxVal * chartH);
                     int hengZuo = zuoBian + i * gap + (gap - zhuKuan) / 2;
                     int y = gao - xiaBian - barH;

                    huabi.setColor(yanse);
                     huabi.fillRoundRect(hengZuo, y, zhuKuan, barH, 6, 6);

                    huabi.setColor(Zhuti.TEXT);
                     huabi.setFont(Zhuti.FONT_SMALL);
                     String vstr = String.valueOf((int) shu);
                    int vw = huabi.getFontMetrics().stringWidth(vstr);
                     huabi.drawString(vstr, hengZuo + zhuKuan / 2 - vw / 2, y - 4);

                    huabi.setColor(Zhuti.MUTED);
                     if (label.length() > 6) label = label.substring(label.length() - 6);
                    int lw = huabi.getFontMetrics().stringWidth(label);
                     huabi.drawString(label, hengZuo + zhuKuan / 2 - lw / 2, gao - xiaBian + 16);
                }
            }
        };
        tu.setBackground(Color.WHITE);
         ban.add(tu, BorderLayout.CENTER);
        return ban;
    }
}