package com.twh.liandong.ui;

import com.twh.liandong.dao.GoujianDao;
 import com.twh.liandong.dao.JinduDao;
 import com.twh.liandong.dao.LogDao;
 import com.twh.liandong.dao.LiandongRenwuDao;
 import com.twh.liandong.dao.YujingDao;
import com.twh.liandong.model.Goujian;
 import com.twh.liandong.model.Jindu;
 import com.twh.liandong.model.LiandongRenwu;
 import com.twh.liandong.model.Yujing;
import com.twh.liandong.util.Changliang;
 import com.twh.liandong.util.LiandongFenxi;
 import com.twh.liandong.util.RiqiGongju;

import javax.swing.*;
 import javax.swing.border.EmptyBorder;
 import javax.swing.table.DefaultTableCellRenderer;
 import javax.swing.table.DefaultTableModel;
 import java.awt.*;
import java.util.List;

public class YujingPanel extends JPanel
{

    private JTable biao;
     private DefaultTableModel mx;
     private YujingDao dao = new YujingDao();
     private GoujianDao gjDao = new GoujianDao();
    private LiandongRenwuDao rwDao = new LiandongRenwuDao();
     private JComboBox<String> shaixuan;

    public YujingPanel()
    {
        setLayout(new BorderLayout(0, 12));
         setBackground(Zhuti.BG);

        JPanel bar = Zhuti.card();
         bar.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
         bar.add(new JLabel("处理："));
        shaixuan = new JComboBox<>(new String[]{"全部", "未处理", "已处理"});
        shaixuan.setFont(Zhuti.FONT_BODY);
         shaixuan.addActionListener(e -> shuaxin());
         bar.add(shaixuan);
         bar.add(Box.createHorizontalStrut(10));
        JButton btnAdd = Zhuti.primaryBtn("＋ 新增预警");
         JButton btnScan = Zhuti.ghostBtn("扫描生成");
         JButton btnDeal = Zhuti.ghostBtn("处理");
        JButton btnDel = Zhuti.dangerBtn("删除");
         bar.add(btnAdd);
 bar.add(btnScan);
 bar.add(btnDeal);
 bar.add(btnDel);
         add(bar, BorderLayout.NORTH);

        JPanel biaoCard = Zhuti.card();
         biaoCard.setLayout(new BorderLayout());
        mx = new DefaultTableModel(new Object[]{"ID", "预警编号", "构件编号", "任务编号", "类型", "内容", "预警时间", "处理状态", "处理人", "处理时间", "备注"}, 0)
        {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        biao = new JTable(mx);
         Zhuti.yangshiBiao(biao);
        biao.getColumnModel().getColumn(7).setCellRenderer(Zhuti.zhuangtaiLan());
        biaoCard.add(Zhuti.gunDong(biao), BorderLayout.CENTER);
         add(biaoCard, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> xinjianYujing());
         btnScan.addActionListener(e -> saomiao());
         btnDeal.addActionListener(e -> chuliYujing());
        btnDel.addActionListener(e ->
        {
            int row = biao.getSelectedRow();
            if (row < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
            if (UiUtil.confirm(this, "确定删除该预警？"))
            {
                if (dao.delete((int) mx.getValueAt(row, 0))) { LogDao.ji("预警管理", "删除预警 " + mx.getValueAt(row, 1)); shuaxin(); }
            }
        });
    }

    private void chuliYujing()
    {
        int row = biao.getSelectedRow();
        if (row < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
        int id = (int) mx.getValueAt(row, 0);
         Yujing yj = dao.getById(id);
         if (yj == null) return;
        if (yj.getChuliZhuangtai() == Changliang.YJ_YCL) { UiUtil.msg(this, "该预警已处理"); return; }
        JTextField txtRen = new JTextField(Changliang.DANGQIAN_YONGHU);
         JTextField txtBz = new JTextField();
         JPanel p = new JPanel(new GridLayout(2, 2, 8, 12));
        p.setBackground(Color.WHITE);
         p.setBorder(new EmptyBorder(16, 16, 16, 16));
         p.add(new JLabel("处理人："));
 p.add(txtRen);
        p.add(new JLabel("处理说明："));
 p.add(txtBz);
         int ret = JOptionPane.showConfirmDialog(this, p, "处理预警", JOptionPane.OK_CANCEL_OPTION);
        if (ret != JOptionPane.OK_OPTION) return;
         dao.chuli(id, txtRen.getText().trim(), RiqiGongju.now(), txtBz.getText().trim());
        LogDao.ji("预警管理", "处理预警 " + yj.getYujingBianhao() + " " + txtBz.getText().trim());
         UiUtil.msg(this, "处理完成");
        shuaxin();
    }

    private void saomiao()
    {
        int cnt = 0;
         List<LiandongRenwu> yjRenwu = LiandongFenxi.yujingRenwu();
        for (LiandongRenwu rw : yjRenwu)
        {
            if (rw.getZhuangtai() == Changliang.RW_YIWANGCHENG) continue;
             Yujing y = new Yujing();
            y.setYujingBianhao("YJ-" + System.currentTimeMillis() + "-" + rw.getId());
             y.setGoujianId(rw.getGoujianId());
             y.setRenwuId(rw.getId());
            y.setYujingLeixing("联动异常");
             y.setYujingNeirong("任务 " + rw.getRenwuBianhao() + " 计划日期 " + rw.getJihuaRiqi() + " 已过仍未完成");
            y.setYujingShijian(RiqiGongju.now());
             y.setChuliZhuangtai(Changliang.YJ_WCL);
             y.setBeizhu("系统扫描生成");
            y.setChuangjianShijian(RiqiGongju.now());
             if (dao.add(y)) cnt++;
        }
        List<Goujian> gjLie = gjDao.listAll();
         JinduDao jdDao = new JinduDao();
        for (Goujian gj : gjLie)
        {
            if (gj.getZhuangtai() == Changliang.GJ_WANCHENG) continue;
             Jindu jd = jdDao.getZuiXinByGoujian(gj.getId());
             if (jd == null) continue;
            int jihuaBai = jihuaJindu(gj);
            if (jd.getJinduBai() + 10 < jihuaBai)
            {
                Yujing y = new Yujing();
                 y.setYujingBianhao("YJ-JD-" + gj.getId() + "-" + System.currentTimeMillis());
                 y.setGoujianId(gj.getId());
                y.setRenwuId(0);
                 y.setYujingLeixing("进度滞后");
                y.setYujingNeirong(gj.getGoujianBianhao() + " 实际进度 " + jd.getJinduBai() + "%，低于计划 " + jihuaBai + "%");
                 y.setYujingShijian(RiqiGongju.now());
                y.setChuliZhuangtai(Changliang.YJ_WCL);
                 y.setBeizhu("系统扫描生成");
                 y.setChuangjianShijian(RiqiGongju.now());
                if (dao.add(y)) cnt++;
            }
        }
        LogDao.ji("预警管理", "系统扫描新增预警 " + cnt + " 条");
        UiUtil.msg(this, "扫描完成，新增预警 " + cnt + " 条");
         shuaxin();
    }

    private int jihuaJindu(Goujian gj)
    {
        if (gj.getJihuaRiqi() == null) return 100;
         int quanguo = Math.max(1, RiqiGongju.diffDays("2026-11-01", gj.getJihuaRiqi()));
        int yong = Math.max(0, RiqiGongju.diffDays("2026-11-01", RiqiGongju.today()));
         int bai = (int) Math.round(100.0 * yong / quanguo);
         if (bai < 0) bai = 0;
        if (bai > 100) bai = 100;
        return bai;
    }

    private void xinjianYujing()
    {
        List<Goujian> gjLie = gjDao.listAll();
         String[] garr = new String[gjLie.size()];
         for (int i = 0;
 i < gjLie.size();
 i++) garr[i] = gjLie.get(i).getGoujianBianhao();
        List<LiandongRenwu> rwLie = rwDao.listAll();
         String[] rarr = new String[rwLie.size() + 1];
         rarr[0] = "（无）";
        for (int i = 0;
 i < rwLie.size();
 i++) rarr[i + 1] = rwLie.get(i).getRenwuBianhao();

        JComboBox<String> gjBox = new JComboBox<>(garr);
         JComboBox<String> rwBox = new JComboBox<>(rarr);
        JComboBox<String> lxBox = new JComboBox<>(new String[]{"进度滞后", "状态阻塞", "联动异常"});
        JTextField txtBh = new JTextField("YJ-2026-" + String.format("%03d", dao.countAll() + 1));
         JTextField txtNr = new JTextField();
         JTextField txtBz = new JTextField();

        JPanel p = new JPanel(new GridLayout(6, 2, 8, 12));
         p.setBackground(Color.WHITE);
         p.setBorder(new EmptyBorder(16, 16, 16, 16));
        p.add(new JLabel("预警编号："));
 p.add(txtBh);
         p.add(new JLabel("构件："));
 p.add(gjBox);
         p.add(new JLabel("任务："));
 p.add(rwBox);
        p.add(new JLabel("预警类型："));
 p.add(lxBox);
         p.add(new JLabel("预警内容："));
 p.add(txtNr);
         p.add(new JLabel("备注："));
 p.add(txtBz);

        int ret = JOptionPane.showConfirmDialog(this, p, "新增预警", JOptionPane.OK_CANCEL_OPTION);
         if (ret != JOptionPane.OK_OPTION) return;
        if (garr.length == 0) { UiUtil.msg(this, "请先添加构件"); return; }
        Yujing o = new Yujing();
         o.setYujingBianhao(txtBh.getText().trim());
         o.setGoujianId(gjLie.get(gjBox.getSelectedIndex()).getId());
        int rwi = rwBox.getSelectedIndex();
         o.setRenwuId(rwi <= 0 ? 0 : rwLie.get(rwi - 1).getId());
         o.setYujingLeixing((String) lxBox.getSelectedItem());
        o.setYujingNeirong(txtNr.getText().trim());
         o.setYujingShijian(RiqiGongju.now());
         o.setChuliZhuangtai(Changliang.YJ_WCL);
        o.setBeizhu(txtBz.getText().trim());
         o.setChuangjianShijian(RiqiGongju.now());
        if (o.getYujingBianhao().length() == 0) { UiUtil.msg(this, "预警编号不能为空"); return; }
        if (dao.add(o)) { LogDao.ji("预警管理", "登记预警 " + o.getYujingBianhao() + " " + o.getYujingLeixing()); UiUtil.msg(this, "新增成功"); shuaxin(); }
        else UiUtil.msg(this, "新增失败，编号可能重复");
    }

    public void shuaxin()
    {
        mx.setRowCount(0);
         int filter = shaixuan.getSelectedIndex();
         List<Yujing> shujuLie = (filter == 0) ? dao.listAll() : dao.listByChuliZhuangtai(filter - 1);
        for (Yujing o : shujuLie)
        {
            Goujian gj = gjDao.getById(o.getGoujianId());
             LiandongRenwu rw = o.getRenwuId() > 0 ? rwDao.getById(o.getRenwuId()) : null;
            mx.addRow(new Object[]{o.getId(), o.getYujingBianhao(),
                gj == null ? "" : gj.getGoujianBianhao(),
                rw == null ? "" : rw.getRenwuBianhao(),
                o.getYujingLeixing(), o.getYujingNeirong(), o.getYujingShijian(),
                UiUtil.chuliZhuangtai(o.getChuliZhuangtai()),
                o.getChuliRenyuan() == null ? "" : o.getChuliRenyuan(),
                o.getChuliShijian() == null ? "" : o.getChuliShijian(),
                o.getBeizhu() == null ? "" : o.getBeizhu()});
        }
    }
}