package com.twh.liandong.ui;

import com.twh.liandong.dao.GoujianDao;
import com.twh.liandong.dao.LiandongRenwuDao;
import com.twh.liandong.dao.YujingDao;
import com.twh.liandong.model.Yonghu;
import com.twh.liandong.util.Changliang;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ZhuFrame extends JFrame
{

    private Yonghu dangqianYh;
    private JPanel neirongMianban;
    private CardLayout kapian;
    private JLabel biaoqianZhuangtai, biaotiLbl, fubiaotiLbl, shijianLbl;
    private List<DaohangAnniu> dhAnn = new ArrayList<>();

    private DashboardPanel mianbanHome;
    private GoujianPanel mianbanGoujian; private JinduPanel mianbanJindu; private LiandongPanel mianbanLiandong; private YujingPanel mianbanYujing;
    private TongjiPanel mianbanTongji; private LogPanel mianbanLog; private XitongPanel mianbanXitong;

    public ZhuFrame(Yonghu u)
    {
        this.dangqianYh = u;
         setTitle(Changliang.APP_NAME + " " + Changliang.APP_VER);
         setSize(1280, 800);
        setMinimumSize(new Dimension(1160, 700));
         setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         Zhuti.yingyongQuanjuZiti();
         goujianJiemian();
         shuaXinZhuangtai();

        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(e ->
        {
            if (e.getID() == KeyEvent.KEY_PRESSED && e.isControlDown())
            {
                int idx = e.getKeyCode() - KeyEvent.VK_1;
                if (idx >= 0 && idx < dhAnn.size())
                {
                    dhAnn.get(idx).doClick();
                    return true;
                }
            }
            return false;
        });
    }

    private void goujianJiemian()
    {
        JPanel gen = new JPanel(new BorderLayout()); gen.setBackground(Zhuti.BG); gen.add(goujianCebianlan(), BorderLayout.WEST);
        JPanel youce = new JPanel(new BorderLayout()); youce.setBackground(Zhuti.BG); youce.add(goujianDingbu(), BorderLayout.NORTH);

        neirongMianban = new JPanel(); kapian = new CardLayout();
        neirongMianban.setLayout(kapian); neirongMianban.setBackground(Zhuti.BG); neirongMianban.setBorder(new EmptyBorder(14, 18, 14, 18));
        mianbanHome = new DashboardPanel(); mianbanGoujian = new GoujianPanel(); mianbanJindu = new JinduPanel();
        mianbanLiandong = new LiandongPanel(); mianbanYujing = new YujingPanel(); mianbanTongji = new TongjiPanel();
        mianbanLog = new LogPanel(); mianbanXitong = new XitongPanel(dangqianYh);
        neirongMianban.add(mianbanHome, "home"); neirongMianban.add(mianbanGoujian, "goujian"); neirongMianban.add(mianbanJindu, "jindu");
        neirongMianban.add(mianbanLiandong, "liandong"); neirongMianban.add(mianbanYujing, "yujing"); neirongMianban.add(mianbanTongji, "tongji");
        neirongMianban.add(mianbanLog, "log"); neirongMianban.add(mianbanXitong, "xitong");
        youce.add(neirongMianban, BorderLayout.CENTER);

        JPanel zhuangtai = new JPanel(new BorderLayout());
        zhuangtai.setBackground(Zhuti.PRIMARY_DARK); zhuangtai.setBorder(new EmptyBorder(7, 18, 7, 18));
        biaoqianZhuangtai = new JLabel("  就绪");
        biaoqianZhuangtai.setFont(Zhuti.FONT_SMALL); biaoqianZhuangtai.setForeground(new Color(226, 232, 255)); zhuangtai.add(biaoqianZhuangtai, BorderLayout.WEST);
        JLabel banben = new JLabel(Changliang.APP_VER + "  ·  SQLite 本地数据  ·  BIM 数字孪生管控");
        banben.setFont(Zhuti.FONT_SMALL); banben.setForeground(new Color(165, 180, 252)); zhuangtai.add(banben, BorderLayout.EAST);
        youce.add(zhuangtai, BorderLayout.SOUTH); gen.add(youce, BorderLayout.CENTER);
        setContentPane(gen); kapian.show(neirongMianban, "home");
    }

    // 深色渐变侧边栏：品牌区 + 图标导航 + 底部用户卡
    private JPanel goujianCebianlan()
    {
        final String xing = dangqianYh.getZhenshiMingcheng() == null || dangqianYh.getZhenshiMingcheng().length() == 0 ? "U" : dangqianYh.getZhenshiMingcheng().substring(0, 1);
        JPanel cebian = new JPanel()
        {
            @Override protected void paintComponent(Graphics g)
            {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, new Color(30, 27, 75), 0, getHeight(), new Color(55, 48, 163))); g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(6, 182, 212, 36)); g2.fillOval(getWidth() - 110, -50, 190, 190);
                g2.setColor(new Color(249, 115, 22, 30)); g2.fillOval(-70, getHeight() - 150, 170, 170);
                g2.setPaint(new GradientPaint(18, 20, Zhuti.ORANGE, 62, 64, new Color(251, 146, 60))); g2.fillRoundRect(18, 20, 44, 44, 14, 14);
                g2.setFont(new Font("微软雅黑", Font.BOLD, 22)); g2.setColor(Color.WHITE);
                g2.drawString("B", 18 + 22 - g2.getFontMetrics().stringWidth("B") / 2, 49);
                int ay = getHeight() - 56;
                g2.setPaint(new GradientPaint(16, ay, Zhuti.CYAN, 54, ay + 38, Zhuti.PRIMARY_LIGHT)); g2.fillOval(16, ay, 38, 38);
                g2.setFont(new Font("微软雅黑", Font.BOLD, 15)); g2.setColor(Color.WHITE);
                g2.drawString(xing, 16 + 19 - g2.getFontMetrics().stringWidth(xing) / 2, ay + 25);
                g2.dispose();
            }
        };
        cebian.setOpaque(false); cebian.setLayout(new BoxLayout(cebian, BoxLayout.Y_AXIS)); cebian.setPreferredSize(new Dimension(226, 0));

        JPanel biaoZhi = new JPanel(); biaoZhi.setOpaque(false); biaoZhi.setLayout(new BoxLayout(biaoZhi, BoxLayout.Y_AXIS));
        biaoZhi.setBorder(new EmptyBorder(24, 74, 14, 6)); biaoZhi.setMaximumSize(new Dimension(226, 86)); biaoZhi.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel ming1 = new JLabel("BIM 联动管控"); ming1.setFont(new Font("微软雅黑", Font.BOLD, 16)); ming1.setForeground(Color.WHITE);
        JLabel ming2 = new JLabel("施工全过程 · 数字孪生"); ming2.setFont(new Font("微软雅黑", Font.PLAIN, 11)); ming2.setForeground(new Color(165, 180, 252));
        ming1.setAlignmentX(Component.LEFT_ALIGNMENT); ming2.setAlignmentX(Component.LEFT_ALIGNMENT);
        biaoZhi.add(ming1); biaoZhi.add(Box.createVerticalStrut(4)); biaoZhi.add(ming2); cebian.add(biaoZhi);

        JLabel fenzu = new JLabel("业务导航");
        fenzu.setFont(new Font("微软雅黑", Font.PLAIN, 11)); fenzu.setForeground(new Color(148, 163, 184));
        fenzu.setAlignmentX(Component.LEFT_ALIGNMENT); fenzu.setMaximumSize(new Dimension(226, 24));
        fenzu.setBorder(new EmptyBorder(6, 16, 6, 0)); cebian.add(fenzu);

        String[][] items =
        {
            {"◆", "数据看板", "home"}, {"◆", "模型构件", "goujian"}, {"◎", "施工进度", "jindu"}, {"→", "联动任务", "liandong"},
            {"▲", "预警管理", "yujing"}, {"●", "统计分析", "tongji"}, {"≡", "操作日志", "log"}, {"◎", "系统设置", "xitong"},
        };
        for (String[] it : items) cebian.add(daohangXiang(it[0], it[1], it[2]));
        if (!dhAnn.isEmpty()) dhAnn.get(0).xuanzhong(true);
        cebian.add(Box.createVerticalGlue());

        JPanel yongHu = new JPanel(); yongHu.setOpaque(false); yongHu.setLayout(new BoxLayout(yongHu, BoxLayout.Y_AXIS));
        yongHu.setBorder(new EmptyBorder(14, 64, 14, 8)); yongHu.setMaximumSize(new Dimension(226, 74)); yongHu.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel n1 = new JLabel(dangqianYh.getZhenshiMingcheng()); n1.setFont(Zhuti.FONT_BODY); n1.setForeground(Color.WHITE);
        JLabel n2 = new JLabel("管理员".equals(dangqianYh.getJuese()) ? "系统管理员" : "现场操作员");
        n2.setFont(new Font("微软雅黑", Font.PLAIN, 11)); n2.setForeground(new Color(165, 180, 252));
        n1.setAlignmentX(Component.LEFT_ALIGNMENT); n2.setAlignmentX(Component.LEFT_ALIGNMENT);
        yongHu.add(Box.createVerticalStrut(2)); yongHu.add(n1); yongHu.add(Box.createVerticalStrut(2)); yongHu.add(n2); cebian.add(yongHu);
        return cebian;
    }

    private JButton daohangXiang(String tuBiao, String text, String key)
    {
        DaohangAnniu an = new DaohangAnniu(tuBiao + "   " + text); an.setAlignmentX(Component.LEFT_ALIGNMENT); an.setMaximumSize(new Dimension(226, 42));
        an.addActionListener(e ->
        {
            show(key, text);
            for (DaohangAnniu x : dhAnn) x.xuanzhong(x == an);
        });
        dhAnn.add(an);
        return an;
    }

    private JPanel goujianDingbu()
    {
        JPanel dingbu = new JPanel(new BorderLayout()); dingbu.setBackground(Color.WHITE);
        dingbu.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Zhuti.BORDER), new EmptyBorder(11, 20, 11, 20)));
        JPanel zuo = new JPanel(); zuo.setOpaque(false); zuo.setLayout(new BoxLayout(zuo, BoxLayout.Y_AXIS));
        biaotiLbl = new JLabel("数据看板"); biaotiLbl.setFont(Zhuti.FONT_TITLE); biaotiLbl.setForeground(Zhuti.TEXT); biaotiLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        fubiaotiLbl = new JLabel("施工全过程关键指标与动态总览"); fubiaotiLbl.setFont(Zhuti.FONT_SMALL); fubiaotiLbl.setForeground(Zhuti.MUTED); fubiaotiLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        zuo.add(biaotiLbl); zuo.add(Box.createVerticalStrut(2)); zuo.add(fubiaotiLbl); dingbu.add(zuo, BorderLayout.WEST);

        JPanel you = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 4)); you.setOpaque(false);
        shijianLbl = new JLabel(); shijianLbl.setFont(Zhuti.FONT_SMALL); shijianLbl.setForeground(Zhuti.MUTED); you.add(shijianLbl);
        JLabel yhBadge = new JLabel(" " + dangqianYh.getZhenshiMingcheng() + " · " + dangqianYh.getJuese() + " ");
        yhBadge.setFont(Zhuti.FONT_SMALL.deriveFont(Font.BOLD)); yhBadge.setForeground(Zhuti.PRIMARY);
        yhBadge.setOpaque(true); yhBadge.setBackground(new Color(238, 242, 255)); yhBadge.setBorder(new EmptyBorder(5, 8, 5, 8));
        you.add(yhBadge); dingbu.add(you, BorderLayout.EAST);
        shijianLbl.setText(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        new javax.swing.Timer(1000, e -> shijianLbl.setText(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()))).start();
        return dingbu;
    }

    private void show(String mingcheng, String biaoti)
    {
        kapian.show(neirongMianban, mingcheng);
        if ("home".equals(mingcheng)) { mianbanHome.shuaxin(); fubiaotiLbl.setText("施工全过程关键指标与动态总览"); }
        else if ("goujian".equals(mingcheng)) { mianbanGoujian.shuaxin(); fubiaotiLbl.setText("BIM 构件档案维护与状态流转"); }
        else if ("jindu".equals(mingcheng)) { mianbanJindu.shuaxin(); fubiaotiLbl.setText("按构件上报施工进度与实际用时"); }
        else if ("liandong".equals(mingcheng)) { mianbanLiandong.shuaxin(); fubiaotiLbl.setText("前置构件依赖驱动的联动任务管理"); }
        else if ("yujing".equals(mingcheng)) { mianbanYujing.shuaxin(); fubiaotiLbl.setText("进度滞后 · 状态阻塞 · 联动异常闭环处置"); }
        else if ("tongji".equals(mingcheng)) { mianbanTongji.shuaxin(); fubiaotiLbl.setText("自绘图表 · 关键线路 · 报表导出"); }
        else if ("log".equals(mingcheng)) { mianbanLog.shuaxin(); fubiaotiLbl.setText("系统关键操作留痕与检索"); }
        else if ("xitong".equals(mingcheng)) { mianbanXitong.shuaxin(); fubiaotiLbl.setText("操作员管理、密码修改与系统信息"); }
        biaotiLbl.setText(biaoti);
        shuaXinZhuangtai();
    }

    private void shuaXinZhuangtai()
    {
        GoujianDao gd = new GoujianDao();
         int sheji = gd.countByZhuangtai(Changliang.GJ_SHEJI);
         int anzhuang = gd.countByZhuangtai(Changliang.GJ_ANZHUANG);
        int wan = gd.countByZhuangtai(Changliang.GJ_WANCHENG);
         int dai = new LiandongRenwuDao().countByZhuangtai(Changliang.RW_DAIQIDONG);
        int yj = new YujingDao().countByChuli(Changliang.YJ_WCL);
        biaoqianZhuangtai.setText(String.format("  设计中：%d   |   安装中：%d   |   已完成：%d   |   待启动任务：%d   |   未处理预警：%d",
        sheji, anzhuang, wan, dai, yj));
    }

    // 侧边栏导航按钮：胶囊高亮 + 悬停态
    static class DaohangAnniu extends JButton
    {
        private boolean xuanzhong = false;
        DaohangAnniu(String wenzi)
        {
            super(wenzi);
            setFont(Zhuti.FONT_BODY); setHorizontalAlignment(SwingConstants.LEFT); setFocusPainted(false);
            setBorderPainted(false); setContentAreaFilled(false); setOpaque(false); setRolloverEnabled(true);
            setCursor(new Cursor(Cursor.HAND_CURSOR)); setBorder(new EmptyBorder(0, 18, 0, 10));
            setPreferredSize(new Dimension(194, 42)); setMaximumSize(new Dimension(194, 42)); setAlignmentX(Component.CENTER_ALIGNMENT);
        }
        void xuanzhong(boolean xz) { this.xuanzhong = xz; repaint(); }
        @Override protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (xuanzhong)
            {
                g2.setPaint(new GradientPaint(0, 0, new Color(255, 255, 255, 48), getWidth(), 0, new Color(255, 255, 255, 14)));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
                g2.setColor(Zhuti.ORANGE); g2.fillRoundRect(0, 12, 4, getHeight() - 24, 4, 4);
                setForeground(Color.WHITE);
            } else
            {
                if (getModel().isRollover()) { g2.setColor(new Color(255, 255, 255, 22)); g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24); }
                setForeground(new Color(203, 213, 255));
            }
            g2.dispose(); super.paintComponent(g);
        }
    }
}
