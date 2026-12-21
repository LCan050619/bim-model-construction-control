package com.twh.liandong.ui;

import com.twh.liandong.dao.GoujianDao;
import com.twh.liandong.dao.LiandongRenwuDao;
import com.twh.liandong.dao.LogDao;
import com.twh.liandong.model.Goujian;
 import com.twh.liandong.model.LiandongRenwu;
 import com.twh.liandong.util.Changliang;
 import com.twh.liandong.util.LiandongFenxi;
 import com.twh.liandong.util.RiqiGongju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
 import javax.swing.table.DefaultTableModel;
 import java.awt.*;
 import java.util.List;

public class LiandongPanel extends JPanel
{

    private JTable biao;      private DefaultTableModel mx;      private LiandongRenwuDao dao = new LiandongRenwuDao();
     private GoujianDao gjDao = new GoujianDao();     private JComboBox<String> shaixuan;

    public LiandongPanel()
    {
        setLayout(new BorderLayout(0, 12));          setBackground(Zhuti.BG);

        JPanel bar = Zhuti.card();          bar.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));          bar.add(new JLabel("状态："));
        shaixuan = new JComboBox<>(new String[]{"全部", "待启动", "进行中", "已完成", "预警"});
        shaixuan.setFont(Zhuti.FONT_BODY);          shaixuan.addActionListener(e -> shuaxin());          bar.add(shaixuan);
         bar.add(Box.createHorizontalStrut(10));         JButton btnAdd = Zhuti.primaryBtn("＋ 新增任务");          JButton btnStart = Zhuti.ghostBtn("启动");
         JButton btnDone = Zhuti.ghostBtn("完成");         JButton btnWarn = Zhuti.ghostBtn("标记预警");          JButton btnFenxi = Zhuti.ghostBtn("联动分析");
         JButton btnEdit = Zhuti.ghostBtn("修改");         JButton btnDel = Zhuti.dangerBtn("删除");          bar.add(btnAdd);
 bar.add(btnStart);  bar.add(btnDone);  bar.add(btnWarn);
         bar.add(btnFenxi);  bar.add(btnEdit);  bar.add(btnDel);
        add(bar, BorderLayout.NORTH);

        JPanel biaoCard = Zhuti.card();          biaoCard.setLayout(new BorderLayout());
        mx = new DefaultTableModel(new Object[]{"ID", "任务编号", "构件编号", "任务名称", "前置构件", "计划日期", "状态", "创建时间"}, 0)
        {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        biao = new JTable(mx);          Zhuti.yangshiBiao(biao);
        biao.getColumnModel().getColumn(6).setCellRenderer(Zhuti.zhuangtaiLan());
        biaoCard.add(Zhuti.gunDong(biao), BorderLayout.CENTER);          add(biaoCard, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> bianjiRenwu(null));          btnStart.addActionListener(e -> qianzhuangtai(Changliang.RW_JINXINGZHONG, true));
        btnDone.addActionListener(e -> qianzhuangtai(Changliang.RW_YIWANGCHENG, false));
        btnWarn.addActionListener(e -> qianzhuangtai(Changliang.RW_YUJING, false));
        btnFenxi.addActionListener(e -> showFenxi());
        btnEdit.addActionListener(e ->
        {
            int row = biao.getSelectedRow();
            if (row < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
            bianjiRenwu(dao.getById((int) mx.getValueAt(row, 0)));
        });
        btnDel.addActionListener(e ->
        {
            int row = biao.getSelectedRow();
            if (row < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
            if (UiUtil.confirm(this, "确定删除该联动任务？"))
            {
                if (dao.delete((int) mx.getValueAt(row, 0))) { LogDao.ji("联动任务", "删除任务 " + mx.getValueAt(row, 1)); shuaxin(); }
            }
        });
    }

    private void qianzhuangtai(int zt, boolean jiancha)
    {
        int row = biao.getSelectedRow();
        if (row < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
        int id = (int) mx.getValueAt(row, 0);          LiandongRenwu rw = dao.getById(id);          if (rw == null) return;
        if (jiancha)
        {
            List<LiandongRenwu> ke = LiandongFenxi.keQidongRenwu();
            boolean keyong = false;
            for (LiandongRenwu x : ke) if (x.getId() == id) keyong = true;
            if (!keyong) { UiUtil.msg(this, "前置构件尚未完成，任务被阻塞，无法启动"); return; }
        }
        dao.updateZhuangtai(id, zt);
        LogDao.ji("联动任务", "任务 " + rw.getRenwuBianhao() + " 状态更新为" + UiUtil.renwuZhuangtai(zt));
        shuaxin();
    }

    private void showFenxi()
    {
        StringBuilder sb = new StringBuilder();          sb.append("【可启动任务】\n");          List<LiandongRenwu> ke = LiandongFenxi.keQidongRenwu();
         if (ke.isEmpty()) sb.append("无\n");
         for (LiandongRenwu r : ke) sb.append("  ").append(r.getRenwuBianhao()).append(" ").append(r.getRenwuMingcheng()).append("\n");
         sb.append("\n【阻塞任务】\n");         List<LiandongRenwu> zu = LiandongFenxi.zuSeRenwu();          if (zu.isEmpty()) sb.append("无\n");
        for (LiandongRenwu r : zu) sb.append("  ").append(r.getRenwuBianhao()).append(" 前置：").append(r.getQianzhiGoujian()).append("\n");
        sb.append("\n【预警任务】\n");
        List<LiandongRenwu> yj = LiandongFenxi.yujingRenwu();          if (yj.isEmpty()) sb.append("无\n");
        for (LiandongRenwu r : yj) sb.append("  ").append(r.getRenwuBianhao()).append(" 计划：").append(r.getJihuaRiqi()).append("\n");
        UiUtil.msg(this, sb.toString());
    }

    private void bianjiRenwu(LiandongRenwu rw)
    {
        boolean zengjia = (rw == null);          List<Goujian> gjLie = gjDao.listAll();          String[] garr = new String[gjLie.size()];
         int defIdx = 0;         for (int i = 0;  i < gjLie.size();
i++)
        {
            garr[i] = gjLie.get(i).getGoujianBianhao() + "（" + gjLie.get(i).getMingcheng() + "）";
            if (!zengjia && gjLie.get(i).getId() == rw.getGoujianId()) defIdx = i;
        }
        JComboBox<String> gjBox = new JComboBox<>(garr);          if (garr.length > 0) gjBox.setSelectedIndex(defIdx);
        JTextField txtBh = new JTextField(zengjia ? "RW-2026-" + String.format("%03d", dao.countAll() + 1) : rw.getRenwuBianhao());
        JTextField txtMc = new JTextField(zengjia ? "" : rw.getRenwuMingcheng());
        JTextField txtQz = new JTextField(zengjia ? "" : (rw.getQianzhiGoujian() == null ? "" : rw.getQianzhiGoujian()));
        JTextField txtJh = new JTextField(zengjia ? RiqiGongju.today() : rw.getJihuaRiqi());

        JPanel p = new JPanel(new GridLayout(5, 2, 8, 12));          p.setBackground(Color.WHITE);          p.setBorder(new EmptyBorder(16, 16, 16, 16));
        p.add(new JLabel("任务编号："));  p.add(txtBh);          p.add(new JLabel("所属构件："));
 p.add(gjBox);          p.add(new JLabel("任务名称："));  p.add(txtMc);
        p.add(new JLabel("前置构件(逗号分隔)："));  p.add(txtQz);          p.add(new JLabel("计划日期："));
 p.add(txtJh);

        int ret = JOptionPane.showConfirmDialog(this, p, zengjia ? "新增任务" : "修改任务", JOptionPane.OK_CANCEL_OPTION);
        if (ret != JOptionPane.OK_OPTION) return;
        if (garr.length == 0) { UiUtil.msg(this, "请先在模型构件中添加构件"); return; }

        int idx = gjBox.getSelectedIndex();          LiandongRenwu o = zengjia ? new LiandongRenwu() : rw;          o.setRenwuBianhao(txtBh.getText().trim());
        o.setGoujianId(gjLie.get(idx).getId());          o.setRenwuMingcheng(txtMc.getText().trim());          o.setQianzhiGoujian(txtQz.getText().trim());
        o.setJihuaRiqi(txtJh.getText().trim());
        if (o.getRenwuBianhao().length() == 0) { UiUtil.msg(this, "任务编号不能为空"); return; }
        if (zengjia)
        {
            o.setZhuangtai(Changliang.RW_DAIQIDONG);              o.setChuangjianShijian(RiqiGongju.now());
            if (dao.add(o)) { LogDao.ji("联动任务", "新增任务 " + o.getRenwuBianhao() + " " + o.getRenwuMingcheng()); UiUtil.msg(this, "新增成功"); shuaxin(); }
            else UiUtil.msg(this, "新增失败，编号可能重复");
        }
        else
        {
            if (dao.update(o)) { LogDao.ji("联动任务", "修改任务 " + o.getRenwuBianhao() + " " + o.getRenwuMingcheng()); UiUtil.msg(this, "修改成功"); shuaxin(); }
            else UiUtil.msg(this, "修改失败");
        }
    }

    public void shuaxin()
    {
        mx.setRowCount(0);
        int filter = shaixuan.getSelectedIndex();
        List<LiandongRenwu> shujuLie = (filter == 0) ? dao.listAll() : dao.listByZhuangtai(filter - 1);
        for (LiandongRenwu o : shujuLie)
        {
            Goujian gj = gjDao.getById(o.getGoujianId());
            mx.addRow(new Object[]{o.getId(), o.getRenwuBianhao(),
                gj == null ? "" : gj.getGoujianBianhao(), o.getRenwuMingcheng(),
                o.getQianzhiGoujian(), o.getJihuaRiqi(),
                UiUtil.renwuZhuangtai(o.getZhuangtai()), o.getChuangjianShijian()});
        }
    }
}