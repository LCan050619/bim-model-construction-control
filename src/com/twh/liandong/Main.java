package com.twh.liandong;

import com.twh.liandong.db.ChushihuaShujuku;
import com.twh.liandong.ui.DengluFrame;
import com.twh.liandong.ui.Zhuti;

import javax.swing.UIManager;

public class Main
{

    // 启动入口：设置外观、初始化数据库后弹出登录窗口

    public static void main(String[] canshu)
    {

        try
        {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex)
        {

        }

        Zhuti.yingyongQuanjuZiti();

        ChushihuaShujuku.init();

        javax.swing.SwingUtilities.invokeLater(new Runnable()
        {
            @Override
            public void run()
            {
                new DengluFrame().setVisible(true);
            }
        });
    }
}