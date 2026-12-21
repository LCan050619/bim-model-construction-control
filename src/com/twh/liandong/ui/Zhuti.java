package com.twh.liandong.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class Zhuti
{

    public static final Color BG = new Color(240, 243, 250);
     public static final Color CARD = Color.WHITE;
    public static final Color TEXT = new Color(26, 32, 56);
    public static final Color MUTED = new Color(100, 110, 140);
    public static final Color BORDER = new Color(226, 231, 242);
    public static final Color ROW_ALT = new Color(247, 249, 253);
    public static final Color HOVER_BG = new Color(238, 242, 255);
    public static final Color SELECT_BG = new Color(224, 231, 255);
    public static final Color PRIMARY = new Color(67, 56, 202);
    public static final Color PRIMARY_DARK = new Color(30, 27, 75);
    public static final Color PRIMARY_LIGHT = new Color(129, 140, 248);
    public static final Color CYAN = new Color(6, 182, 212);
    public static final Color ORANGE = new Color(249, 115, 22);
    public static final Color ACCENT = new Color(16, 185, 129);
     public static final Color DANGER = new Color(239, 68, 68);
     public static final Color WARNING = new Color(245, 158, 11);
    public static final Font FONT_BODY = new Font("微软雅黑", Font.PLAIN, 13);
     public static final Font FONT_SMALL = new Font("微软雅黑", Font.PLAIN, 12);
    public static final Font FONT_TITLE = new Font("微软雅黑", Font.BOLD, 21);
     public static final Font FONT_H2 = new Font("微软雅黑", Font.BOLD, 14);

    public static void yingyongQuanjuZiti()
    {
        java.util.Enumeration<Object> meiju = UIManager.getDefaults().keys();
        while (meiju.hasMoreElements())
        {
            Object jian = meiju.nextElement();
             Object zhi = UIManager.get(jian);
             if (zhi instanceof Font) UIManager.put(jian, FONT_BODY);
        }
    }

    public static JButton primaryBtn(String wenzi) { return new YuanJiaoAnniu(wenzi, PRIMARY, Color.WHITE, null); }
    public static JButton ghostBtn(String wenzi) { return new YuanJiaoAnniu(wenzi, CARD, PRIMARY, BORDER); }
    public static JButton dangerBtn(String wenzi) { return new YuanJiaoAnniu(wenzi, DANGER, Color.WHITE, null); }

    // 圆角按钮：自绘背景，带悬停与按下状态
    public static class YuanJiaoAnniu extends JButton
    {
        private final Color diSe, bianKuang;
        public YuanJiaoAnniu(String wenzi, Color diSe, Color wenZiSe, Color bianKuang)
        {
            super(wenzi); this.diSe = diSe; this.bianKuang = bianKuang;
            setFont(FONT_BODY); setForeground(wenZiSe); setFocusPainted(false); setBorderPainted(false);
            setContentAreaFilled(false); setOpaque(false); setRolloverEnabled(true);
            setCursor(new Cursor(Cursor.HAND_CURSOR)); setBorder(new EmptyBorder(8, 18, 8, 18));
        }
        @Override protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color se = !isEnabled() ? new Color(203, 213, 225) : (getModel().isPressed() ? tiaose(diSe, 0.80f) : (getModel().isRollover() ? tiaose(diSe, 0.90f) : diSe));
            g2.setColor(se); g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
            if (bianKuang != null) { g2.setColor(bianKuang); g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18); }
            g2.dispose(); super.paintComponent(g);
        }
        private static Color tiaose(Color c, float f) { return new Color((int) (c.getRed() * f), (int) (c.getGreen() * f), (int) (c.getBlue() * f)); }
    }

    // 白色圆角卡片，带细边框与柔和投影
    public static JPanel card()
    {
        JPanel mianban = new JPanel()
        {
            @Override protected void paintComponent(Graphics g)
            {
                Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(15, 23, 42, 12)); g2.fillRoundRect(1, 3, getWidth() - 3, getHeight() - 4, 16, 16);
                g2.setColor(CARD); g2.fillRoundRect(0, 0, getWidth() - 2, getHeight() - 5, 14, 14);
                g2.setColor(BORDER); g2.drawRoundRect(0, 0, getWidth() - 2, getHeight() - 5, 14, 14); g2.dispose();
            }
        };
        mianban.setOpaque(false); mianban.setBorder(new EmptyBorder(16, 16, 18, 16));
        return mianban;
    }

    // KPI 指标卡：左侧装饰条 + 右上角图标圆 + 大号数字
    public static JPanel kpi(String biaoti, JLabel zhi, Color yanse, String tuBiao)
    {
        JPanel ka = new JPanel()
        {
            @Override protected void paintComponent(Graphics g)
            {
                Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(15, 23, 42, 12)); g2.fillRoundRect(2, 3, getWidth() - 4, getHeight() - 4, 16, 16);
                g2.setColor(CARD); g2.fillRoundRect(0, 0, getWidth() - 2, getHeight() - 5, 14, 14);
                g2.setColor(yanse); g2.fillRoundRect(0, 12, 5, getHeight() - 30, 5, 5);
                g2.setColor(new Color(yanse.getRed(), yanse.getGreen(), yanse.getBlue(), 32)); g2.fillOval(getWidth() - 66, 14, 42, 42);
                g2.setFont(new Font("微软雅黑", Font.BOLD, 18)); g2.setColor(yanse);
                g2.drawString(tuBiao, getWidth() - 66 + 21 - g2.getFontMetrics().stringWidth(tuBiao) / 2, 41); g2.dispose();
            }
        };
        ka.setOpaque(false); ka.setLayout(new BoxLayout(ka, BoxLayout.Y_AXIS)); ka.setBorder(new EmptyBorder(14, 20, 20, 20));
        JLabel bt = new JLabel(biaoti); bt.setFont(FONT_SMALL); bt.setForeground(MUTED); bt.setAlignmentX(Component.LEFT_ALIGNMENT);
        zhi.setFont(new Font("微软雅黑", Font.BOLD, 28)); zhi.setForeground(yanse); zhi.setAlignmentX(Component.LEFT_ALIGNMENT);
        ka.add(bt); ka.add(Box.createVerticalStrut(4)); ka.add(zhi);
        return ka;
    }

    public static void yangshiBiao(JTable biao)
    {
        biao.setFont(FONT_BODY);
         biao.setRowHeight(36);
         biao.setShowGrid(false);
         biao.setIntercellSpacing(new Dimension(0, 0));
        biao.setSelectionBackground(SELECT_BG);
         biao.setSelectionForeground(TEXT);
        biao.setFillsViewportHeight(true); biao.setBackground(CARD);
        final int[] xuanFu = {-1};
        biao.putClientProperty("hoverRow", xuanFu);
        biao.addMouseMotionListener(new MouseMotionAdapter()
        {
            @Override public void mouseMoved(MouseEvent e)
            {
                int hang = biao.rowAtPoint(e.getPoint());
                if (hang != xuanFu[0]) { xuanFu[0] = hang; biao.repaint(); }
            }
        });
        biao.addMouseListener(new MouseAdapter()
        {
            @Override public void mouseExited(MouseEvent e) { xuanFu[0] = -1; biao.repaint(); }
        });
        JTableHeader tou = biao.getTableHeader();
         tou.setFont(FONT_H2);
         tou.setBackground(PRIMARY_DARK);
         tou.setForeground(Color.WHITE);
        tou.setPreferredSize(new Dimension(tou.getWidth(), 40)); tou.setReorderingAllowed(false);
         tou.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, PRIMARY));
        DefaultTableCellRenderer biaoTiXuanRan = new DefaultTableCellRenderer();
        biaoTiXuanRan.setOpaque(true);
        biaoTiXuanRan.setBackground(PRIMARY_DARK);
        biaoTiXuanRan.setForeground(Color.WHITE);
        biaoTiXuanRan.setFont(FONT_H2);
        biaoTiXuanRan.setHorizontalAlignment(SwingConstants.CENTER);
        biaoTiXuanRan.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        tou.setDefaultRenderer(biaoTiXuanRan);

        biao.setDefaultRenderer(Object.class, new DefaultTableCellRenderer()
        {
            @Override
            public Component getTableCellRendererComponent(JTable jtab, Object danYuan, boolean xuan, boolean jiaoDian, int hang, int lie)
            {
                Component jianrong = super.getTableCellRendererComponent(jtab, danYuan, xuan, jiaoDian, hang, lie);
                if (!xuan) jianrong.setBackground(hang == xuanFu[0] ? HOVER_BG : (hang % 2 == 0 ? CARD : ROW_ALT));
                jianrong.setForeground(TEXT);
                 setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return jianrong;
            }
        });
    }

    // 统一表格滚动容器：美化滚动条 + 无数据时的空状态提示
    public static JScrollPane gunDong(JTable biao)
    {
        JScrollPane gun = new JScrollPane(biao)
        {
            @Override public void paint(Graphics g)
            {
                super.paint(g);
                if (biao.getRowCount() > 0) return;
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setFont(FONT_BODY); g2.setColor(MUTED);
                String tishi = "暂无数据记录"; FontMetrics fm = g2.getFontMetrics(); Rectangle quyu = getViewport().getBounds();
                g2.drawString(tishi, quyu.x + (quyu.width - fm.stringWidth(tishi)) / 2, quyu.y + quyu.height / 2);
                g2.dispose();
            }
        };
        gun.setBorder(BorderFactory.createEmptyBorder()); gun.setOpaque(false); gun.getViewport().setBackground(CARD);
        gun.getVerticalScrollBar().setUnitIncrement(16);
        gun.getVerticalScrollBar().setUI(new MeiHuaGunDongTiao()); gun.getHorizontalScrollBar().setUI(new MeiHuaGunDongTiao());
        gun.getVerticalScrollBar().setPreferredSize(new Dimension(10, 0)); gun.getHorizontalScrollBar().setPreferredSize(new Dimension(0, 10));
        return gun;
    }

    // 状态列胶囊徽标渲染器
    public static DefaultTableCellRenderer zhuangtaiLan()
    {
        return new DefaultTableCellRenderer()
        {
            @Override public Component getTableCellRendererComponent(JTable t, Object v, boolean xuan, boolean jiaoDian, int hang, int lie)
            {
                super.getTableCellRendererComponent(t, v, xuan, jiaoDian, hang, lie);
                String s = v == null ? "" : v.toString();
                setForeground(zhuangtaiQianse(s)); setFont(FONT_SMALL.deriveFont(Font.BOLD));
                Object hr = t.getClientProperty("hoverRow");
                boolean xuanFu = hr instanceof int[] && ((int[]) hr)[0] == hang;
                setBackground(xuan ? SELECT_BG : (xuanFu ? HOVER_BG : (hang % 2 == 0 ? CARD : ROW_ALT)));
                setOpaque(false); setText(s);
                return this;
            }
            @Override protected void paintComponent(Graphics g)
            {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground()); g2.fillRect(0, 0, getWidth(), getHeight());
                String s = getText(); g2.setFont(getFont()); FontMetrics fm = g2.getFontMetrics();
                int pw = Math.min(getWidth() - 8, fm.stringWidth(s) + 20), ph = 22, px = (getWidth() - pw) / 2, py = (getHeight() - ph) / 2;
                g2.setColor(getForeground()); g2.fillRoundRect(px, py, pw, ph, ph, ph);
                g2.setColor(new Color(255, 255, 255, 224)); g2.fillRoundRect(px + 1, py + 1, pw - 2, ph - 2, ph, ph);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setColor(getForeground());
                g2.drawString(s, (getWidth() - fm.stringWidth(s)) / 2, (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                g2.dispose();
            }
        };
    }

    private static Color zhuangtaiQianse(String s)
    {
        if (s.contains("完成") || s.contains("已处理") || s.contains("启用") || s.contains("正常")) return new Color(5, 150, 105);
        if (s.contains("预警") || s.contains("未处理") || s.contains("禁用") || s.contains("异常") || s.contains("阻塞") || s.contains("滞后")) return new Color(220, 38, 38);
        if (s.contains("安装")) return new Color(234, 88, 12);
        if (s.contains("进行中") || s.contains("深化") || s.contains("加工")) return new Color(67, 56, 202);
        return new Color(71, 85, 105);
    }

    static class MeiHuaGunDongTiao extends BasicScrollBarUI
    {
        @Override protected JButton createDecreaseButton(int f) { JButton an = new JButton(); an.setPreferredSize(new Dimension(0, 0)); return an; }
        @Override protected JButton createIncreaseButton(int f) { return createDecreaseButton(f); }
        @Override protected void paintTrack(Graphics g, JComponent c, Rectangle r) { g.setColor(CARD); g.fillRect(r.x, r.y, r.width, r.height); }
        @Override protected void paintThumb(Graphics g, JComponent c, Rectangle r)
        {
            Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(148, 163, 184, 150)); g2.fillRoundRect(r.x + 2, r.y + 2, r.width - 4, r.height - 4, 8, 8); g2.dispose();
        }
    }
}
