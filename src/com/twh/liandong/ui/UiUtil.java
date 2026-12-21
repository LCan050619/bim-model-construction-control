package com.twh.liandong.ui;

import javax.swing.JOptionPane;
 import java.awt.Component;

public class UiUtil
{

    public static void msg(Component fu, String msg)
    {
        JOptionPane.showMessageDialog(fu, msg);
    }

    public static boolean confirm(Component fu, String msg)
    {
        return JOptionPane.showConfirmDialog(fu, msg, "确认",
        JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public static String shuru(Component fu, String msg)
    {
        return JOptionPane.showInputDialog(fu, msg);
    }

    public static String goujianZhuangtai(int s)
    {
        switch (s)
        {
            case 0: return "设计";
             case 1: return "深化";
             case 2: return "加工";
             case 3: return "安装";
             case 4: return "完成";
            default: return "未知";
        }
    }

    public static String renwuZhuangtai(int s)
    {
        switch (s)
        {
            case 0: return "待启动";
             case 1: return "进行中";
             case 2: return "已完成";
             case 3: return "预警";
             default: return "未知";
        }
    }

    public static String chuliZhuangtai(int s)
    {
        switch (s)
        {
            case 0: return "未处理";
             case 1: return "已处理";
             default: return "未知";
        }
    }
}