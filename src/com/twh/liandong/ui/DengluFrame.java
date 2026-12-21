package com.twh.liandong.ui;

import com.twh.liandong.dao.LogDao;
import com.twh.liandong.dao.YonghuDao;
import com.twh.liandong.model.Yonghu;
import com.twh.liandong.util.Changliang;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class DengluFrame extends JFrame
{
    private JTextField srYh;
    private JPasswordField srMm;
    private JLabel tishiLbl;
    private JButton dlAn;

    public DengluFrame()
    {
        setTitle(Changliang.APP_NAME + " - 登录");          setSize(580, 650);          setLocationRelativeTo(null);
         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);         setResizable(false);          goujianJiemian();
    }

    private void goujianJiemian()
    {
        JPanel beijing = new JPanel(new GridBagLayout())
        {
            @Override protected void paintComponent(Graphics g)
            {
                Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, new Color(30, 27, 75), getWidth(), getHeight(), new Color(37, 99, 235))); g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(6, 182, 212, 62)); g2.fillOval(getWidth() - 210, -80, 320, 320);
                g2.setColor(new Color(249, 115, 22, 84)); g2.fillOval(-90, getHeight() - 200, 270, 270);
                g2.setColor(new Color(255, 255, 255, 16));
                for (int x = 0; x < getWidth(); x += 38) g2.drawLine(x, 0, x, getHeight());
                for (int y = 0; y < getHeight(); y += 38) g2.drawLine(0, y, getWidth(), y);
                g2.dispose();
            }
        };
        beijing.setOpaque(false);
        JPanel card = new JPanel()
        {
            @Override protected void paintComponent(Graphics g)
            {
                Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(15, 23, 42, 70)); g2.fillRoundRect(6, 10, getWidth() - 12, getHeight() - 12, 30, 30);
                g2.setColor(Color.WHITE); g2.fillRoundRect(0, 0, getWidth() - 6, getHeight() - 10, 26, 26); g2.dispose();
            }
        };
        card.setOpaque(false); card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(34, 48, 38, 48)); card.setPreferredSize(new Dimension(430, 560));
        JLabel logo = new JLabel("B", JLabel.CENTER)
        {
            @Override protected void paintComponent(Graphics g)
            {
                Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, Zhuti.ORANGE, getWidth(), getHeight(), new Color(251, 146, 60)));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16); g2.dispose(); super.paintComponent(g);
            }
        };
        logo.setFont(new Font("微软雅黑", Font.BOLD, 28)); logo.setForeground(Color.WHITE);
        logo.setPreferredSize(new Dimension(56, 56)); logo.setMaximumSize(new Dimension(56, 56)); logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(logo); card.add(Box.createVerticalStrut(14));
        JLabel ming = new JLabel("BIM 联动管控平台", JLabel.CENTER);
        ming.setFont(new Font("微软雅黑", Font.BOLD, 24)); ming.setForeground(Zhuti.TEXT); ming.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(ming); card.add(Box.createVerticalStrut(6));
        JLabel subLbl = new JLabel("施工全过程 · 数字孪生管控", JLabel.CENTER);
        subLbl.setFont(Zhuti.FONT_SMALL); subLbl.setForeground(Zhuti.MUTED); subLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(subLbl); card.add(Box.createVerticalStrut(24));
        card.add(biaoqian("用户名")); card.add(Box.createVerticalStrut(6));
        srYh = new JTextField(Changliang.DEFAULT_ADMIN); card.add(shurukuang(srYh)); card.add(Box.createVerticalStrut(14));
        card.add(biaoqian("密码")); card.add(Box.createVerticalStrut(6));
        srMm = new JPasswordField(Changliang.DEFAULT_PWD); card.add(shurukuang(srMm)); card.add(Box.createVerticalStrut(6));
        tishiLbl = new JLabel(" "); tishiLbl.setFont(Zhuti.FONT_SMALL); tishiLbl.setForeground(Zhuti.DANGER); tishiLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(tishiLbl); card.add(Box.createVerticalStrut(8));
        dlAn = Zhuti.primaryBtn("登  录"); dlAn.setFont(Zhuti.FONT_H2); dlAn.setAlignmentX(Component.LEFT_ALIGNMENT);
        dlAn.setMaximumSize(new Dimension(340, 44)); dlAn.setPreferredSize(new Dimension(340, 44));
        dlAn.addActionListener(e -> zhiXingDenglu()); card.add(dlAn); card.add(Box.createVerticalStrut(14));
        JLabel tip = new JLabel("默认账号 admin · 初始密码 123456");
        tip.setFont(Zhuti.FONT_SMALL); tip.setForeground(new Color(148, 163, 184)); tip.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(tip);
        beijing.add(card); setContentPane(beijing);
        srMm.addActionListener(e -> zhiXingDenglu());
        getRootPane().setDefaultButton(dlAn);
        SwingUtilities.invokeLater(() -> srMm.requestFocusInWindow());
    }

    private JLabel biaoqian(String t)
    {
        JLabel l = new JLabel(t);
        l.setFont(Zhuti.FONT_SMALL.deriveFont(Font.BOLD)); l.setForeground(Zhuti.MUTED); l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private JTextField shurukuang(JTextField f)
    {
        f.setFont(Zhuti.FONT_BODY); f.setForeground(Zhuti.TEXT); f.setBackground(new Color(248, 250, 252)); f.setBorder(new YuanBianKuang());
        f.setMaximumSize(new Dimension(340, 42)); f.setPreferredSize(new Dimension(340, 42)); f.setAlignmentX(Component.LEFT_ALIGNMENT);
        f.addFocusListener(new FocusAdapter()
        {
            @Override public void focusGained(FocusEvent e) { f.setBackground(Color.WHITE); f.repaint(); }
            @Override public void focusLost(FocusEvent e) { f.setBackground(new Color(248, 250, 252)); f.repaint(); }
        });
        return f;
    }

    private void zhiXingDenglu()
    {
        String zhangHao = srYh.getText().trim();          String miMa = new String(srMm.getPassword());
        if (zhangHao.length() == 0 || miMa.length() == 0)
        {
            tishiLbl.setText("请输入用户名和密码");
            return;
        }
        Yonghu yongHu = new YonghuDao().login(zhangHao, miMa);
        if (yongHu == null)
        {
            tishiLbl.setText("用户名或密码错误");
            return;
        }
        Changliang.DANGQIAN_YONGHU = yongHu.getYonghuming();
        LogDao.ji("系统登录", yongHu.getZhenshiMingcheng() + " 登录管控平台");
        dispose();          new ZhuFrame(yongHu).setVisible(true);
    }

    static class YuanBianKuang extends AbstractBorder
    {
        @Override public void paintBorder(Component c, Graphics g, int x, int y, int w, int h)
        {
            Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(c.isFocusOwner() ? Zhuti.PRIMARY : Zhuti.BORDER); g2.drawRoundRect(x + 1, y + 1, w - 3, h - 3, 12, 12); g2.dispose();
        }
        @Override public Insets getBorderInsets(Component c) { return new Insets(10, 14, 10, 14); }
        @Override public Insets getBorderInsets(Component c, Insets insets) { insets.set(10, 14, 10, 14); return insets; }
    }
}
