package com.twh.liandong.ui;

import com.twh.liandong.dao.GoujianDao;
import com.twh.liandong.dao.GoujianZhuangtaiDao;
import com.twh.liandong.dao.LogDao;
import com.twh.liandong.model.Goujian;
 import com.twh.liandong.model.GoujianZhuangtai;
 import com.twh.liandong.util.Changliang;
 import com.twh.liandong.util.RiqiGongju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
 import javax.swing.table.DefaultTableModel;
 import java.awt.*;
 import java.util.List;

public class GoujianPanel extends JPanel
{

    private JTable biao;      private DefaultTableModel mx;      private GoujianDao dao = new GoujianDao();
     private JComboBox<String> shaixuan;

    public GoujianPanel()
    {
        setLayout(new BorderLayout(0, 12));          setBackground(Zhuti.BG);

        JPanel bar = Zhuti.card();          bar.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));          bar.add(new JLabel("状态："));
        shaixuan = new JComboBox<>(new String[]{"全部", "设计", "深化", "加工", "安装", "完成"});
        shaixuan.setFont(Zhuti.FONT_BODY);          shaixuan.addActionListener(e -> shuaxin());          bar.add(shaixuan);
         bar.add(Box.createHorizontalStrut(10));         JButton btnAdd = Zhuti.primaryBtn("＋ 新增构件");          JButton btnShenhua = Zhuti.ghostBtn("转深化");
         JButton btnJiagong = Zhuti.ghostBtn("转加工");         JButton btnAnzhuang = Zhuti.ghostBtn("转安装");          JButton btnWancheng = Zhuti.ghostBtn("完成");
         JButton btnEdit = Zhuti.ghostBtn("修改");         JButton btnDel = Zhuti.dangerBtn("删除");          bar.add(btnAdd);
 bar.add(btnShenhua);  bar.add(btnJiagong);  bar.add(btnAnzhuang);
        bar.add(btnWancheng);  bar.add(btnEdit);  bar.add(btnDel);
         add(bar, BorderLayout.NORTH);

        JPanel biaoCard = Zhuti.card();          biaoCard.setLayout(new BorderLayout());
        mx = new DefaultTableModel(new Object[]{"ID", "构件编号", "名称", "楼层", "专业", "类型", "底模", "数量", "计划日期", "实际日期", "状态", "创建时间"}, 0)
        {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        biao = new JTable(mx);          Zhuti.yangshiBiao(biao);
        biao.getColumnModel().getColumn(10).setCellRenderer(Zhuti.zhuangtaiLan());
        biaoCard.add(Zhuti.gunDong(biao), BorderLayout.CENTER);          add(biaoCard, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> bianjiGoujian(null));          btnShenhua.addActionListener(e -> qianzhuangtai(Changliang.GJ_SHENHUA));
        btnJiagong.addActionListener(e -> qianzhuangtai(Changliang.GJ_JIAGONG));
        btnAnzhuang.addActionListener(e -> qianzhuangtai(Changliang.GJ_ANZHUANG));
        btnWancheng.addActionListener(e -> qianzhuangtai(Changliang.GJ_WANCHENG));
        btnEdit.addActionListener(e ->
        {
            int row = biao.getSelectedRow();
            if (row < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
            bianjiGoujian(dao.getById((int) mx.getValueAt(row, 0)));
        });
        btnDel.addActionListener(e ->
        {
            int row = biao.getSelectedRow();
            if (row < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
            if (UiUtil.confirm(this, "确定删除该构件？相关进度与联动记录将保留。"))
            {
                if (dao.delete((int) mx.getValueAt(row, 0))) { LogDao.ji("构件管理", "删除构件 " + mx.getValueAt(row, 1)); shuaxin(); }
            }
        });
    }

    private void qianzhuangtai(int zt)
    {
        int row = biao.getSelectedRow();
        if (row < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
        int id = (int) mx.getValueAt(row, 0);          Goujian gj = dao.getById(id);          if (gj == null) return;
         int yuan = gj.getZhuangtai();         dao.updateZhuangtai(id, zt);          GoujianZhuangtai gz = new GoujianZhuangtai();
         gz.setGoujianId(id);          gz.setYuanZhuangtai(yuan);          gz.setXinZhuangtai(zt);
        gz.setBiangengShijian(RiqiGongju.now());          gz.setCaozuoren(Changliang.DANGQIAN_YONGHU);          gz.setBeizhu("状态流转到" + UiUtil.goujianZhuangtai(zt));
        gz.setChuangjianShijian(RiqiGongju.now());          new GoujianZhuangtaiDao().add(gz);
        LogDao.ji("构件管理", "构件 " + gj.getGoujianBianhao() + " 状态流转为" + UiUtil.goujianZhuangtai(zt));          shuaxin();
    }

    private void bianjiGoujian(Goujian gj)
    {
        boolean zengjia = (gj == null);
        JTextField txtBh = new JTextField(zengjia ? "GJ-2026-" + String.format("%03d", dao.countAll() + 1) : gj.getGoujianBianhao());
        JTextField txtMc = new JTextField(zengjia ? "" : gj.getMingcheng());          JTextField txtLc = new JTextField(zengjia ? "一层" : gj.getLouceng());
        JTextField txtZy = new JTextField(zengjia ? "土建" : gj.getZhuanye());          JTextField txtLx = new JTextField(zengjia ? "墙" : gj.getLeixing());
        JTextField txtDm = new JTextField(zengjia ? "Q1" : gj.getDiming());
        JTextField txtSl = new JTextField(zengjia ? "10" : String.valueOf(gj.getShuliang()));
        JTextField txtJh = new JTextField(zengjia ? RiqiGongju.today() : gj.getJihuaRiqi());
        JTextField txtSj = new JTextField(zengjia ? "" : (gj.getShijiRiqi() == null ? "" : gj.getShijiRiqi()));

        JPanel p = new JPanel(new GridLayout(9, 2, 8, 12));          p.setBackground(Color.WHITE);          p.setBorder(new EmptyBorder(16, 16, 16, 16));
        p.add(new JLabel("构件编号："));  p.add(txtBh);          p.add(new JLabel("名称："));
 p.add(txtMc);          p.add(new JLabel("楼层："));  p.add(txtLc);
        p.add(new JLabel("专业："));  p.add(txtZy);          p.add(new JLabel("类型："));
 p.add(txtLx);          p.add(new JLabel("底模："));  p.add(txtDm);
        p.add(new JLabel("数量："));  p.add(txtSl);          p.add(new JLabel("计划日期："));
 p.add(txtJh);          p.add(new JLabel("实际日期："));  p.add(txtSj);

        int ret = JOptionPane.showConfirmDialog(this, p, zengjia ? "新增构件" : "修改构件", JOptionPane.OK_CANCEL_OPTION);
        if (ret != JOptionPane.OK_OPTION) return;

        Goujian o = zengjia ? new Goujian() : gj;          o.setGoujianBianhao(txtBh.getText().trim());          o.setMingcheng(txtMc.getText().trim());
        o.setLouceng(txtLc.getText().trim());          o.setZhuanye(txtZy.getText().trim());          o.setLeixing(txtLx.getText().trim());
         o.setDiming(txtDm.getText().trim());
        try { o.setShuliang(Double.parseDouble(txtSl.getText().trim())); } catch (Exception e) {}
        o.setJihuaRiqi(txtJh.getText().trim());          o.setShijiRiqi(txtSj.getText().trim());
        if (o.getGoujianBianhao().length() == 0) { UiUtil.msg(this, "构件编号不能为空"); return; }
        if (zengjia)
        {
            o.setZhuangtai(Changliang.GJ_SHEJI);              o.setChuangjianShijian(RiqiGongju.now());
            if (dao.add(o)) { LogDao.ji("构件管理", "新增构件 " + o.getGoujianBianhao() + " " + o.getMingcheng()); UiUtil.msg(this, "新增成功"); shuaxin(); }
            else UiUtil.msg(this, "新增失败，编号可能重复");
        }
        else
        {
            if (dao.update(o)) { LogDao.ji("构件管理", "修改构件 " + o.getGoujianBianhao() + " " + o.getMingcheng()); UiUtil.msg(this, "修改成功"); shuaxin(); }
            else UiUtil.msg(this, "修改失败");
        }
    }

    public void shuaxin()
    {
        mx.setRowCount(0);
        int filter = shaixuan.getSelectedIndex();
        List<Goujian> shujuLie = (filter == 0) ? dao.listAll() : dao.listByZhuangtai(filter - 1);
        for (Goujian o : shujuLie)
        {
            mx.addRow(new Object[]{o.getId(), o.getGoujianBianhao(), o.getMingcheng(), o.getLouceng(),
                o.getZhuanye(), o.getLeixing(), o.getDiming(), o.getShuliang(),
                o.getJihuaRiqi(), o.getShijiRiqi(), UiUtil.goujianZhuangtai(o.getZhuangtai()),
                o.getChuangjianShijian()});
        }
    }
}