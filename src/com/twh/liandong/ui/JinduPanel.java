package com.twh.liandong.ui;

import com.twh.liandong.dao.GoujianDao;
import com.twh.liandong.dao.JinduDao;
import com.twh.liandong.dao.LogDao;
import com.twh.liandong.model.Goujian;
 import com.twh.liandong.model.Jindu;
 import com.twh.liandong.util.RiqiGongju;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
 import javax.swing.table.DefaultTableModel;
 import java.awt.*;
 import java.util.List;

public class JinduPanel extends JPanel
{

    private JTable biao;      private DefaultTableModel mx;      private JinduDao dao = new JinduDao();
     private GoujianDao gjDao = new GoujianDao();     private JComboBox<String> shaixuan;      private List<Goujian> gjLie;

    public JinduPanel()
    {
        setLayout(new BorderLayout(0, 12));          setBackground(Zhuti.BG);

        gjLie = gjDao.listAll();          String[] sxx = new String[gjLie.size() + 1];          sxx[0] = "全部构件";
        for (int i = 0;  i < gjLie.size();  i++) sxx[i + 1] = gjLie.get(i).getGoujianBianhao();

        JPanel bar = Zhuti.card();          bar.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));          bar.add(new JLabel("构件："));
         shaixuan = new JComboBox<>(sxx);         shaixuan.setFont(Zhuti.FONT_BODY);          shaixuan.addActionListener(e -> shuaxin());
         bar.add(shaixuan);          bar.add(Box.createHorizontalStrut(10));         JButton btnAdd = Zhuti.primaryBtn("＋ 上报进度");
         JButton btnEdit = Zhuti.ghostBtn("修改");          JButton btnDel = Zhuti.dangerBtn("删除");         bar.add(btnAdd);
 bar.add(btnEdit);  bar.add(btnDel);          add(bar, BorderLayout.NORTH);

        JPanel biaoCard = Zhuti.card();          biaoCard.setLayout(new BorderLayout());
        mx = new DefaultTableModel(new Object[]{"ID", "进度编号", "构件编号", "构件名称", "进度%", "更新时间", "实际天数", "创建时间"}, 0)
        {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        biao = new JTable(mx);          Zhuti.yangshiBiao(biao);
        biao.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer()
        {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c)
            {
                Component comp = super.getTableCellRendererComponent(t, v, s, f, r, c);
                Object hr = t.getClientProperty("hoverRow");
                boolean xf = hr instanceof int[] && ((int[]) hr)[0] == r;
                if (!s) comp.setBackground(xf ? Zhuti.HOVER_BG : (r % 2 == 0 ? Zhuti.CARD : Zhuti.ROW_ALT));
                int bai = (int) mx.getValueAt(r, 4);
                if (bai >= 100) comp.setForeground(Zhuti.ACCENT);
                else if (bai < 40) comp.setForeground(Zhuti.DANGER);
                else comp.setForeground(Zhuti.WARNING);
                setHorizontalAlignment(SwingConstants.CENTER);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                return comp;
            }
        });
        biaoCard.add(Zhuti.gunDong(biao), BorderLayout.CENTER);          add(biaoCard, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> bianjiJindu(null));
        btnEdit.addActionListener(e ->
        {
            int row = biao.getSelectedRow();
            if (row < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
            bianjiJindu(dao.getById((int) mx.getValueAt(row, 0)));
        });
        btnDel.addActionListener(e ->
        {
            int row = biao.getSelectedRow();
            if (row < 0) { UiUtil.msg(this, "请选择一条记录"); return; }
            if (UiUtil.confirm(this, "确定删除该进度记录？"))
            {
                if (dao.delete((int) mx.getValueAt(row, 0))) { LogDao.ji("进度管理", "删除进度记录 " + mx.getValueAt(row, 1)); shuaxin(); }
            }
        });
    }

    private void bianjiJindu(Jindu jd)
    {
        boolean zengjia = (jd == null);          gjLie = gjDao.listAll();          String[] garr = new String[gjLie.size()];
         int defIdx = 0;         for (int i = 0;  i < gjLie.size();
i++)
        {
            garr[i] = gjLie.get(i).getGoujianBianhao() + "（" + gjLie.get(i).getMingcheng() + "）";
            if (!zengjia && gjLie.get(i).getId() == jd.getGoujianId()) defIdx = i;
        }
        JComboBox<String> gjBox = new JComboBox<>(garr);          gjBox.setSelectedIndex(defIdx);
        JTextField txtBh = new JTextField(zengjia ? "JD-2026-" + String.format("%03d", dao.countAll() + 1) : jd.getJinduBianhao());
        JTextField txtBai = new JTextField(zengjia ? "0" : String.valueOf(jd.getJinduBai()));
        JTextField txtTs = new JTextField(zengjia ? "0" : String.valueOf(jd.getShijianTianshu()));

        JPanel p = new JPanel(new GridLayout(4, 2, 8, 12));          p.setBackground(Color.WHITE);          p.setBorder(new EmptyBorder(16, 16, 16, 16));
        p.add(new JLabel("进度编号："));  p.add(txtBh);          p.add(new JLabel("所属构件："));
 p.add(gjBox);          p.add(new JLabel("进度百分比："));  p.add(txtBai);
        p.add(new JLabel("实际用时(天)："));  p.add(txtTs);

        int ret = JOptionPane.showConfirmDialog(this, p, zengjia ? "上报进度" : "修改进度", JOptionPane.OK_CANCEL_OPTION);
        if (ret != JOptionPane.OK_OPTION) return;

        int idx = gjBox.getSelectedIndex();
        if (idx < 0 || idx >= gjLie.size()) { UiUtil.msg(this, "请选择构件"); return; }
        Jindu o = zengjia ? new Jindu() : jd;          o.setJinduBianhao(txtBh.getText().trim());          o.setGoujianId(gjLie.get(idx).getId());
        try { o.setJinduBai(Integer.parseInt(txtBai.getText().trim())); } catch (Exception e) {}
        try { o.setShijianTianshu(Integer.parseInt(txtTs.getText().trim())); } catch (Exception e) {}
        o.setGengxinShijian(RiqiGongju.now());          if (o.getJinduBai() < 0) o.setJinduBai(0);          if (o.getJinduBai() > 100) o.setJinduBai(100);
        if (zengjia)
        {
            o.setChuangjianShijian(RiqiGongju.now());
            if (dao.add(o)) { LogDao.ji("进度管理", "上报进度 " + o.getJinduBianhao() + " " + gjLie.get(idx).getMingcheng() + " " + o.getJinduBai() + "%"); UiUtil.msg(this, "上报成功"); shuaxin(); }
            else UiUtil.msg(this, "上报失败，编号可能重复");
        }
        else
        {
            if (dao.update(o)) { LogDao.ji("进度管理", "修改进度 " + o.getJinduBianhao() + " 为 " + o.getJinduBai() + "%"); UiUtil.msg(this, "修改成功"); shuaxin(); }
            else UiUtil.msg(this, "修改失败");
        }
    }

    public void shuaxin()
    {
        mx.setRowCount(0);          int filter = shaixuan.getSelectedIndex();          List<Jindu> shujuLie;
         if (filter == 0) shujuLie = dao.listAll();         else shujuLie = dao.listByGoujianId(gjLie.get(filter - 1).getId());
        for (Jindu o : shujuLie)
        {
            Goujian gj = gjDao.getById(o.getGoujianId());
            mx.addRow(new Object[]{o.getId(), o.getJinduBianhao(),
                gj == null ? "" : gj.getGoujianBianhao(),
                gj == null ? "" : gj.getMingcheng(),
                o.getJinduBai(), o.getGengxinShijian(), o.getShijianTianshu(),
                o.getChuangjianShijian()});
        }
    }
}