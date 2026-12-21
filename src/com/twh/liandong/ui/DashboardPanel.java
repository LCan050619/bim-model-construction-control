package com.twh.liandong.ui;

import com.twh.liandong.dao.LiandongRenwuDao;
import com.twh.liandong.dao.LogDao;
import com.twh.liandong.dao.TongjiDao;
import com.twh.liandong.model.Log;
import com.twh.liandong.util.Changliang;
import com.twh.liandong.util.GuanjianXianlu;
import com.twh.liandong.util.LiandongFenxi;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardPanel extends JPanel
{
    private TongjiDao dao = new TongjiDao();
    private JLabel zhiZong = new JLabel("0"), zhiJindu = new JLabel("0%"), zhiRenwu = new JLabel("0"), zhiYujing = new JLabel("0"), zhaiyaoLbl = new JLabel(" ");
    private JPanel dongtaiLie;
    private ZhuZhuangTu zhuTu = new ZhuZhuangTu();
    private HuanXingTu huanTu = new HuanXingTu();

    public DashboardPanel()
    {
        setLayout(new BorderLayout(0, 14)); setBackground(Zhuti.BG);
        JPanel kpiLie = new JPanel(new GridLayout(1, 4, 16, 0)); kpiLie.setOpaque(false);
        kpiLie.add(Zhuti.kpi("模型构件总数", zhiZong, Zhuti.PRIMARY, "◆"));
        kpiLie.add(Zhuti.kpi("平均施工进度", zhiJindu, Zhuti.CYAN, "●"));
        kpiLie.add(Zhuti.kpi("待启动联动任务", zhiRenwu, Zhuti.ORANGE, "→"));
        kpiLie.add(Zhuti.kpi("未处理预警", zhiYujing, Zhuti.DANGER, "▲"));
        kpiLie.setPreferredSize(new Dimension(0, 108)); add(kpiLie, BorderLayout.NORTH);
        JPanel tuLie = new JPanel(new GridLayout(1, 2, 16, 0)); tuLie.setOpaque(false);
        JPanel zuo = Zhuti.card(); zuo.setLayout(new BorderLayout()); zuo.add(biaoti("构件状态分布"), BorderLayout.NORTH); zuo.add(zhuTu, BorderLayout.CENTER);
        JPanel you = Zhuti.card(); you.setLayout(new BorderLayout()); you.add(biaoti("预警类型分布"), BorderLayout.NORTH); you.add(huanTu, BorderLayout.CENTER);
        tuLie.add(zuo); tuLie.add(you); add(tuLie, BorderLayout.CENTER);
        JPanel dongtai = Zhuti.card(); dongtai.setLayout(new BorderLayout(0, 4)); dongtai.setPreferredSize(new Dimension(0, 180));
        JPanel tou = new JPanel(new BorderLayout()); tou.setOpaque(false); tou.add(biaoti("最近动态"), BorderLayout.WEST);
        zhaiyaoLbl.setFont(Zhuti.FONT_SMALL); zhaiyaoLbl.setForeground(Zhuti.MUTED); tou.add(zhaiyaoLbl, BorderLayout.EAST); dongtai.add(tou, BorderLayout.NORTH);
        dongtaiLie = new JPanel(); dongtaiLie.setOpaque(false); dongtaiLie.setLayout(new BoxLayout(dongtaiLie, BoxLayout.Y_AXIS));
        dongtai.add(dongtaiLie, BorderLayout.CENTER); add(dongtai, BorderLayout.SOUTH);
        shuaxin();
    }

    private JLabel biaoti(String t)
    {
        JLabel l = new JLabel(t); l.setFont(Zhuti.FONT_H2); l.setForeground(Zhuti.TEXT); l.setBorder(new EmptyBorder(0, 0, 8, 0));
        return l;
    }

    public void shuaxin()
    {
        zhiZong.setText(String.valueOf(dao.goujianCount())); zhiJindu.setText(String.format("%.0f%%", dao.pingJunJindu()));
        zhiRenwu.setText(String.valueOf(new LiandongRenwuDao().countByZhuangtai(Changliang.RW_DAIQIDONG))); zhiYujing.setText(String.valueOf(dao.weichuliYujing()));
        zhuTu.shezhi(dao.zhuangtaiFenbu()); huanTu.shezhi(dao.yujingLeixingFenbu());
        zhaiyaoLbl.setText("联动分析：" + LiandongFenxi.zhaiyao() + "   |   关键线路总工期约 " + GuanjianXianlu.zongGongqi() + " 天");
        dongtaiLie.removeAll();
        List<Log> lie = new LogDao().listAll();
        if (lie.isEmpty())
        {
            JLabel kong = new JLabel("暂无操作动态，在模型构件或预警管理中处理一条业务后会显示在这里");
            kong.setFont(Zhuti.FONT_BODY); kong.setForeground(Zhuti.MUTED); dongtaiLie.add(Box.createVerticalStrut(8)); dongtaiLie.add(kong);
        }
        String[] dian = {"#4338ca", "#06b6d4", "#f97316", "#10b981", "#ef4444"};
        for (int i = 0; i < Math.min(lie.size(), 4); i++)
        {
            Log o = lie.get(i);
            String sj = o.getTime() == null ? "" : (o.getTime().length() > 16 ? o.getTime().substring(5, 16) : o.getTime());
            JLabel hang = new JLabel("<html><font color='" + dian[i % dian.length] + "'>●</font>&nbsp;&nbsp;" + o.getAction() + "  ·  " + o.getDetail() + "&nbsp;&nbsp;&nbsp;<font color='#94a3b8'>" + o.getUser() + " · " + sj + "</font></html>");
            hang.setFont(Zhuti.FONT_BODY); hang.setForeground(Zhuti.TEXT); hang.setBorder(new EmptyBorder(4, 2, 4, 2));
            hang.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); hang.setAlignmentX(Component.LEFT_ALIGNMENT); dongtaiLie.add(hang);
        }
        dongtaiLie.revalidate(); dongtaiLie.repaint(); repaint();
    }

    // 自绘柱状图
    static class ZhuZhuangTu extends JPanel
    {
        private List<Object[]> shuju = new ArrayList<>();
        ZhuZhuangTu() { setOpaque(false); }
        void shezhi(List<Object[]> d) { shuju = d; repaint(); }
        @Override protected void paintComponent(Graphics g)
        {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight(), zuo = 40, shang = 22, xia = 32, cw = w - zuo - 16, ch = h - shang - xia;
            if (cw <= 0 || ch <= 0) { g2.dispose(); return; }
            double max = 1;
            for (Object[] o : shuju) max = Math.max(max, ((Number) o[1]).doubleValue());
            g2.setFont(Zhuti.FONT_SMALL);
            for (int i = 0; i <= 4; i++) { int y = shang + ch * i / 4; g2.setColor(new Color(226, 231, 242, 170)); g2.drawLine(zuo, y, zuo + cw, y); }
            if (shuju.isEmpty()) { g2.dispose(); return; }
            int gap = cw / shuju.size(), zhuKuan = Math.min(46, gap / 2);
            for (int i = 0; i < shuju.size(); i++)
            {
                String label = String.valueOf(shuju.get(i)[0]);
                double shu = ((Number) shuju.get(i)[1]).doubleValue();
                int barH = (int) Math.round(shu / max * ch), x = zuo + i * gap + (gap - zhuKuan) / 2, y = shang + ch - barH;
                g2.setPaint(new GradientPaint(0, y, Zhuti.PRIMARY_LIGHT, 0, shang + ch, Zhuti.PRIMARY)); g2.fillRoundRect(x, y, zhuKuan, Math.max(barH, 3), 8, 8);
                g2.setColor(Zhuti.TEXT); FontMetrics fm = g2.getFontMetrics();
                String vs = String.valueOf((int) shu);
                g2.drawString(vs, x + zhuKuan / 2 - fm.stringWidth(vs) / 2, y - 5);
                g2.setColor(Zhuti.MUTED); g2.drawString(label, zuo + i * gap + gap / 2 - fm.stringWidth(label) / 2, shang + ch + 20);
            }
            g2.dispose();
        }
    }

    // 自绘环形图
    static class HuanXingTu extends JPanel
    {
        private List<Object[]> shuju = new ArrayList<>();
        private final Color[] yanse = {Zhuti.ORANGE, Zhuti.PRIMARY, Zhuti.CYAN, Zhuti.DANGER};
        HuanXingTu() { setOpaque(false); }
        void shezhi(List<Object[]> d) { shuju = d; repaint(); }
        @Override protected void paintComponent(Graphics g)
        {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight(), zong = 0;
            for (Object[] o : shuju) zong += ((Number) o[1]).intValue();
            int zhiJing = Math.min(h - 20, 152), x = Math.max(12, w / 4 - zhiJing / 2), y = (h - zhiJing) / 2;
            g2.setStroke(new BasicStroke(22, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            if (zong == 0) { g2.setColor(new Color(226, 231, 242)); g2.drawOval(x + 11, y + 11, zhiJing - 22, zhiJing - 22); }
            else
            {
                double jiao = 90;
                for (int i = 0; i < shuju.size(); i++)
                {
                    int shu = ((Number) shuju.get(i)[1]).intValue();
                    if (shu <= 0) continue;
                    double du = 360.0 * shu / zong;
                    g2.setColor(yanse[i % yanse.length]);
                    g2.drawArc(x + 11, y + 11, zhiJing - 22, zhiJing - 22, (int) Math.round(jiao), -(int) Math.round(du));
                    jiao -= du;
                }
            }
            g2.setFont(Zhuti.FONT_H2); g2.setColor(Zhuti.TEXT);
            String zs = String.valueOf(zong); g2.drawString(zs, x + zhiJing / 2 - g2.getFontMetrics().stringWidth(zs) / 2, y + zhiJing / 2 + 4);
            g2.setFont(Zhuti.FONT_SMALL); g2.setColor(Zhuti.MUTED);
            String zt = "预警总数"; g2.drawString(zt, x + zhiJing / 2 - g2.getFontMetrics().stringWidth(zt) / 2, y + zhiJing / 2 + 22);
            int lx = Math.max(x + zhiJing + 26, w / 2 - 8), ly = h / 2 - shuju.size() * 17;
            for (int i = 0; i < shuju.size(); i++)
            {
                int shu = ((Number) shuju.get(i)[1]).intValue();
                g2.setColor(yanse[i % yanse.length]); g2.fillRoundRect(lx, ly + i * 34 + 2, 10, 10, 4, 4);
                g2.setColor(Zhuti.TEXT); g2.setFont(Zhuti.FONT_BODY); g2.drawString(String.valueOf(shuju.get(i)[0]), lx + 18, ly + i * 34 + 13);
                g2.setColor(Zhuti.MUTED); g2.setFont(Zhuti.FONT_SMALL); g2.drawString(shu + " 条", lx + 106, ly + i * 34 + 13);
            }
            g2.dispose();
        }
    }
}
