package com.twh.liandong.ui;

import com.twh.liandong.dao.LogDao;
import com.twh.liandong.model.Log;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LogPanel extends JPanel
{
    private JTable biao;
    private DefaultTableModel mx;
    private LogDao dao = new LogDao();
    private JTextField guanjian;

    public LogPanel()
    {
        setLayout(new BorderLayout(0, 12)); setBackground(Zhuti.BG);
        JPanel bar = Zhuti.card(); bar.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0)); bar.add(new JLabel("关键字："));
        guanjian = new JTextField(20); guanjian.setFont(Zhuti.FONT_BODY); guanjian.setForeground(Zhuti.TEXT);
        guanjian.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Zhuti.BORDER), new EmptyBorder(7, 10, 7, 10)));
        guanjian.addActionListener(e -> shuaxin());
        JButton btnCha = Zhuti.primaryBtn("查询"), btnQing = Zhuti.dangerBtn("清空日志");
        bar.add(guanjian); bar.add(btnCha); bar.add(btnQing); add(bar, BorderLayout.NORTH);
        JPanel biaoCard = Zhuti.card(); biaoCard.setLayout(new BorderLayout());
        mx = new DefaultTableModel(new Object[]{"ID", "操作人", "操作类型", "操作详情", "操作时间"}, 0)
        {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        biao = new JTable(mx); Zhuti.yangshiBiao(biao);
        biao.getColumnModel().getColumn(0).setPreferredWidth(56); biao.getColumnModel().getColumn(1).setPreferredWidth(96);
        biao.getColumnModel().getColumn(2).setPreferredWidth(120); biao.getColumnModel().getColumn(3).setPreferredWidth(460);
        biao.getColumnModel().getColumn(4).setPreferredWidth(150);
        biao.getColumnModel().getColumn(2).setCellRenderer(Zhuti.zhuangtaiLan());
        biaoCard.add(Zhuti.gunDong(biao), BorderLayout.CENTER); add(biaoCard, BorderLayout.CENTER);
        btnCha.addActionListener(e -> shuaxin());
        btnQing.addActionListener(e ->
        {
            if (mx.getRowCount() == 0) { UiUtil.msg(this, "暂无可清空的日志"); return; }
            if (UiUtil.confirm(this, "确定清空全部操作日志？清空后不可恢复。")) { dao.clear(); shuaxin(); }
        });
    }

    public void shuaxin()
    {
        mx.setRowCount(0);
        for (Log o : dao.chaxun(guanjian.getText())) mx.addRow(new Object[]{o.getId(), o.getUser(), o.getAction(), o.getDetail(), o.getTime()});
    }
}
