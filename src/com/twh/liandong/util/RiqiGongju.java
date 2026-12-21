package com.twh.liandong.util;

import java.text.SimpleDateFormat;
 import java.util.Calendar;
 import java.util.Date;

public class RiqiGongju
{

    private static final SimpleDateFormat geshi1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     private static final SimpleDateFormat geshi2 = new SimpleDateFormat("yyyy-MM-dd");

    public static String now() { return geshi1.format(new Date()); }
    public static String today() { return geshi2.format(new Date()); }

    public static String fmt(Date riqi)
    {
        if (riqi == null) return "";
        return geshi1.format(riqi);
    }

    public static String fmtDate(Date riqi)
    {
        if (riqi == null) return "";
        return geshi2.format(riqi);
    }

    public static int diffDays(String a, String b)
    {
        try
        {
            Date qi = geshi2.parse(a);
             Date mo = geshi2.parse(b);
            return (int) ((mo.getTime() - qi.getTime()) / (1000 * 60 * 60 * 24));
        } catch (Exception ex) { return 0; }
    }

    public static String addDays(String ri, int tianShu)
    {
        try
        {
            Date riqi = geshi2.parse(ri);
             Calendar shi = Calendar.getInstance();
             shi.setTime(riqi);
             shi.add(Calendar.DAY_OF_MONTH, tianShu);
            return geshi2.format(shi.getTime());
        } catch (Exception ex) { return ri; }
    }

    public static Date parseRiqi(String ri)
    {
        try { return geshi2.parse(ri); } catch (Exception ex) { return null; }
    }
}