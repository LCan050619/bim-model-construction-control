package com.twh.liandong.ui;

import com.twh.liandong.dao.GoujianDao;
 import com.twh.liandong.dao.LogDao;
 import com.twh.liandong.dao.YonghuDao;
 import com.twh.liandong.model.Yonghu;
 import com.twh.liandong.util.Changliang;
import com.twh.liandong.util.RiqiGongju;

import javax.swing.*;
 import javax.swing.border.EmptyBorder;
 import javax.swing.table.DefaultTableModel;
 import java.awt.*;
 import java.util.List;

public class XitongPanel extends JPanel
{

    private Yonghu dangqianYh;
     private YonghuDao yhDao = new YonghuDao();

    private JTable yhBiao;
     private DefaultTableModel yhMx;

    public XitongPanel(Yonghu yh)
    {
        this.dangqianYh = yh;
         setLayout(new BorderLayout());
         setBackground(Zhuti.BG);

        JTabbedPane biaoQian = new JTabbedPane();
         biaoQian.setFont(Zhuti.FONT_H2);
         biaoQian.addTab("操作员管理", yonghuMianban());
         biaoQian.addTab("修改密码", mimaMianban());
        biaoQian.addTab("系统信息", xinxiMianban());
         add(biaoQian, BorderLayout.CENTER);
    }

    private JPanel yonghuMianban()
    {
        JPanel ban = new JPanel(new BorderLayout(0, 12));
         ban.setBackground(Zhuti.BG);
         ban.setBorder(new EmptyBorder(12, 0, 0, 0));

        JPanel tiao = Zhuti.card();
         tiao.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
         JButton btnAdd = Zhuti.primaryBtn("＋ 新增");
        JButton btnEdit = Zhuti.ghostBtn("修改");
         JButton btnReset = Zhuti.ghostBtn("重置密码");
         JButton btnDel = Zhuti.dangerBtn("删除");
        tiao.add(btnAdd);
 tiao.add(btnEdit);
 tiao.add(btnReset);
 tiao.add(btnDel);
         ban.add(tiao, BorderLayout.NORTH);

        JPanel kp = Zhuti.card();
         kp.setLayout(new BorderLayout());
        yhMx = new DefaultTableModel(new Object[]{"ID", "用户名", "真实姓名", "角色", "状态", "创建时间"}, 0)
        {
            @Override public boolean isCellEditable(int r, int lie) { return false; }
        };
        yhBiao = new JTable(yhMx);
         Zhuti.yangshiBiao(yhBiao);
        yhBiao.getColumnModel().getColumn(4).setCellRenderer(Zhuti.zhuangtaiLan());
         kp.add(Zhuti.gunDong(yhBiao), BorderLayout.CENTER);
         ban.add(kp, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> bianjiYonghu(null));
        btnEdit.addActionListener(e ->
        {
            int hang = yhBiao.getSelectedRow();
            if (hang < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
            int id = (int) yhMx.getValueAt(hang, 0);
             Yonghu yh = null;
             for (Yonghu y : yhDao.listAll()) if (y.getId() == id) yh = y;
             bianjiYonghu(yh);
        });
        btnReset.addActionListener(e ->
        {
            int hang = yhBiao.getSelectedRow();
            if (hang < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
            if (UiUtil.confirm(this, "确定重置该用户密码为123456？"))
            {
                yhDao.resetPwd((int) yhMx.getValueAt(hang, 0));
                LogDao.ji("系统设置", "重置用户 " + yhMx.getValueAt(hang, 1) + " 密码");
                 UiUtil.msg(this, "密码已重置为 123456");
                 refreshYonghu();
            }
        });
        btnDel.addActionListener(e ->
        {
            int hang = yhBiao.getSelectedRow();
            if (hang < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
            if ((int) yhMx.getValueAt(hang, 0) == dangqianYh.getId())
            {
                UiUtil.msg(this, "不能删除当前登录用户");
 return;
            }
            if (UiUtil.confirm(this, "确定删除该用户？"))
            {
                yhDao.delete((int) yhMx.getValueAt(hang, 0));
                LogDao.ji("系统设置", "删除用户 " + yhMx.getValueAt(hang, 1));
                 refreshYonghu();
            }
        });

        return ban;
    }

    private void bianjiYonghu(Yonghu yh)
    {
        boolean zengjia = (yh == null);
         JTextField txtName = new JTextField(zengjia ? "" : yh.getYonghuming());
        JTextField zsTxt = new JTextField(zengjia ? "" : yh.getZhenshiMingcheng());
        JComboBox<String> jsBox = new JComboBox<>(new String[]{"管理员", "操作员"});
        if (!zengjia) jsBox.setSelectedItem(yh.getJuese());
        JComboBox<String> ztBox = new JComboBox<>(new String[]{"启用", "禁用"});
        if (!zengjia) ztBox.setSelectedIndex(yh.getZhuangtai() == Changliang.YH_QIYONG ? 0 : 1);

        JPanel ban = new JPanel(new GridLayout(4, 2, 8, 12));
         ban.setBackground(Color.WHITE);
         ban.setBorder(new EmptyBorder(16, 16, 16, 16));
        ban.add(new JLabel("用户名："));
 ban.add(txtName);
         ban.add(new JLabel("真实姓名："));
 ban.add(zsTxt);
         ban.add(new JLabel("角色："));
 ban.add(jsBox);
        ban.add(new JLabel("状态："));
 ban.add(ztBox);

        int ret = JOptionPane.showConfirmDialog(this, ban, zengjia ? "新增用户" : "修改用户",
        JOptionPane.OK_CANCEL_OPTION);
         if (ret != JOptionPane.OK_OPTION) return;

        if (zengjia)
        {
            Yonghu shu = new Yonghu();
             shu.setYonghuming(txtName.getText().trim());
             shu.setZhenshiMingcheng(zsTxt.getText().trim());
            shu.setJuese((String) jsBox.getSelectedItem());
             shu.setZhuangtai(ztBox.getSelectedIndex() == 0 ? Changliang.YH_QIYONG : Changliang.YH_JINYONG);
            shu.setPassword("123456");
             shu.setChuangjianShijian(RiqiGongju.now());
            if (shu.getYonghuming().length() == 0) { UiUtil.msg(this, "用户名不能为空"); return; }
            if (yhDao.add(shu)) { LogDao.ji("系统设置", "新增用户 " + shu.getYonghuming() + "（" + shu.getJuese() + "）"); UiUtil.msg(this, "新增成功，初始密码 123456"); refreshYonghu(); }
            else UiUtil.msg(this, "新增失败，用户名可能重复");
        } else
        {
            yh.setZhenshiMingcheng(zsTxt.getText().trim());
             yh.setJuese((String) jsBox.getSelectedItem());
            yh.setZhuangtai(ztBox.getSelectedIndex() == 0 ? Changliang.YH_QIYONG : Changliang.YH_JINYONG);
            if (yhDao.update(yh)) { LogDao.ji("系统设置", "修改用户 " + yh.getYonghuming() + " 信息"); UiUtil.msg(this, "修改成功"); refreshYonghu(); }
            else UiUtil.msg(this, "修改失败");
        }
    }

    private JPanel mimaMianban()
    {
        JPanel ban = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
         ban.setBackground(Zhuti.BG);
         ban.setBorder(new EmptyBorder(30, 20, 0, 0));

        JPanel kp = Zhuti.card();
         kp.setLayout(new GridLayout(4, 2, 10, 14));
         kp.setBorder(new EmptyBorder(24, 24, 24, 24));
        kp.setPreferredSize(new Dimension(460, 220));

        JTextField oldTxt = new JPasswordField();
         JTextField newTxt = new JPasswordField();
         JTextField txtNew2 = new JPasswordField();

        kp.add(new JLabel("原密码："));
 kp.add(oldTxt);
         kp.add(new JLabel("新密码："));
 kp.add(newTxt);
         kp.add(new JLabel("确认新密码："));
 kp.add(txtNew2);

        JButton btn = Zhuti.primaryBtn("确认修改");
         kp.add(new JLabel(""));
 kp.add(btn);
         ban.add(kp);

        btn.addActionListener(e ->
        {
            String old = oldTxt.getText();
             String n1 = newTxt.getText();
             String n2 = txtNew2.getText();
            if (old.length() == 0 || n1.length() == 0) { UiUtil.msg(this, "请输入密码"); return; }
            if (!n1.equals(n2)) { UiUtil.msg(this, "两次输入的新密码不一致"); return; }
            Yonghu yh = new YonghuDao().login(dangqianYh.getYonghuming(), old);
            if (yh == null) { UiUtil.msg(this, "原密码错误"); return; }
            if (yhDao.changePwd(dangqianYh.getId(), n1))
            {
                LogDao.ji("系统设置", "修改本人登录密码");
                UiUtil.msg(this, "密码修改成功");
                 oldTxt.setText("");
 newTxt.setText("");
 txtNew2.setText("");
            } else UiUtil.msg(this, "修改失败");
        });

        return ban;
    }

    private JPanel xinxiMianban()
    {
        JPanel ban = new JPanel(new BorderLayout(0, 12));
         ban.setBackground(Zhuti.BG);
         ban.setBorder(new EmptyBorder(12, 0, 0, 0));

        JPanel kp = Zhuti.card();
         kp.setLayout(new BoxLayout(kp, BoxLayout.Y_AXIS));
         kp.add(new JLabel("软件名称：" + Changliang.APP_NAME));
        kp.add(new JLabel("软件版本：" + Changliang.APP_VER));
         kp.add(new JLabel("数据库：" + Changliang.DB_PATH));
         kp.add(new JLabel("默认账号：admin / 123456（密码 MD5 加密存储）"));
        kp.add(new JLabel("构件总数：" + new GoujianDao().countAll()));
         kp.add(new JLabel("运行环境：Windows / JDK 21 / SQLite 3"));
         kp.add(new JLabel("界面主题：靛蓝 × 活力橙 BIM 数字孪生风格"));
        ban.add(kp, BorderLayout.NORTH);
        return ban;
    }

    private void refreshYonghu()
    {
        yhMx.setRowCount(0);
         List<Yonghu> shujuLie = yhDao.listAll();
        for (Yonghu yh : shujuLie)
        {
            yhMx.addRow(new Object[]{yh.getId(), yh.getYonghuming(), yh.getZhenshiMingcheng(),
                yh.getJuese(),
                yh.getZhuangtai() == Changliang.YH_QIYONG ? "启用" : "禁用",
                yh.getChuangjianShijian()});
        }
    }

    public void shuaxin()
    {
        refreshYonghu();
    }
}