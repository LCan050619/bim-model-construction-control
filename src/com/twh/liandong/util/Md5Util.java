package com.twh.liandong.util;

import java.security.MessageDigest;

public class Md5Util
{

    public static String md5(String src)
    {
        if (src == null) return "";
        try
        {
            MessageDigest zhaiyao = MessageDigest.getInstance("MD5");
             byte[] bytes = zhaiyao.digest(src.getBytes("UTF-8"));
            StringBuilder zifuChuan = new StringBuilder();
            for (byte z : bytes)
            {
                String hex = Integer.toHexString(z & 0xff);
                 if (hex.length() == 1) zifuChuan.append("0");
                 zifuChuan.append(hex);
            }
            return zifuChuan.toString();
        } catch (Exception ex)
        {}
        return "";
    }
}