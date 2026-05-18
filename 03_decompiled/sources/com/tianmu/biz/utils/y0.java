package com.tianmu.biz.utils;

import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class y0 {
    public static String a(String str, int i) {
        try {
            return str.replace("__TM_CLICK_TYPE__", i + "");
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String b(String str) {
        try {
            long c = com.tianmu.c.p.o.h().c();
            return str.replaceAll("__TM_EVENT_TIME__", (c / 1000) + "").replaceAll("__TM_EVENT_MILLI_TIME__", c + "");
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String c(String str) {
        try {
            return !TextUtils.isEmpty(str) ? str.replace("__TM_TSH5_FLAG__", "1") : str;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String a(String str, int i, int i2) {
        try {
            return str.replace("__TM_WIDTH__", i + "").replace("__TM_HEIGHT__", i2 + "");
        } catch (Exception unused) {
            return str;
        }
    }

    public static String b(String str, int i) {
        try {
            return !TextUtils.isEmpty(str) ? str.replace("__TM_CLICK_GROUP__", String.valueOf(i)) : str;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String a(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (str == null) {
            return null;
        }
        try {
            return str.replace("__TM_DOWN_X__", i + "").replace("__TM_ABS_DOWN_X__", i5 + "").replace("__TM_DOWN_Y__", i2 + "").replace("__TM_ABS_DOWN_Y__", i6 + "").replace("__TM_UP_X__", i3 + "").replace("__TM_ABS_UP_X__", i7 + "").replace("__TM_UP_Y__", i4 + "").replace("__TM_ABS_UP_Y__", i8 + "").replace("__TM_WIDTH__", i9 + "").replace("__TM_HEIGHT__", i10 + "").replace("[", "%5b").replace("]", "%5d");
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String b(String str, String str2) {
        com.tianmu.c.q.e.a a2;
        String replaceAll;
        String str3;
        String str4;
        if (!TextUtils.isEmpty(str2) && (a2 = com.tianmu.c.q.a.a().a(str2)) != null) {
            if (a2.d() == 1) {
                replaceAll = str.replaceAll("__TM_ACC_MAX_X__", a2.a() + "").replaceAll("__TM_ACC_MAX_Y__", a2.b() + "");
                str3 = a2.c() + "";
                str4 = "__TM_ACC_MAX_Z__";
            } else {
                if (a2.d() == 5) {
                    replaceAll = str.replaceAll("__TM_TURN_X__", a2.f() + "").replaceAll("__TM_TURN_Y__", a2.g() + "").replaceAll("__TM_TURN_Z__", a2.h() + "");
                    str3 = a2.e() + "";
                    str4 = "__TM_TURN_MILLI_TIME__";
                }
                com.tianmu.c.q.a.a().b(str2);
            }
            str = replaceAll.replaceAll(str4, str3);
            com.tianmu.c.q.a.a().b(str2);
        }
        return str;
    }

    public static String a(String str, int i, int i2, String str2) {
        try {
            String replace = str.replace("__TM_BID_PRICE__", URLEncoder.encode(com.tianmu.c.e.a.c(String.valueOf(i), "0276af914fee82a4"), "UTF-8")).replace("__TM_LOSS_REASON__", String.valueOf(i2));
            return !TextUtils.isEmpty(str2) ? replace.replace("__TM_COMBINE_INFO__", str2) : replace;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String a(String str, int i, String str2) {
        try {
            return !TextUtils.isEmpty(str) ? str.replace("__TM_AZ_GROUP__", String.valueOf(i)).replace("__TM_AZ_INFO__", str2) : str;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String a(String str, int i, String str2, String str3, String str4) {
        try {
            return str.replace("__TM_BID_PRICE__", URLEncoder.encode(com.tianmu.c.e.a.c(String.valueOf(i), "0276af914fee82a4"), "UTF-8")).replace("__TM_COMBINE_INFO__", str2).replace("__TM_AZ_GROUP__", str3).replace("__TM_AZ_INFO__", str4);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String a(String str, com.tianmu.c.j.k kVar) {
        int c;
        int d;
        int h;
        int i;
        int a2;
        int b;
        int f;
        int g;
        int j;
        int e;
        if (kVar == null) {
            j = 0;
            e = 0;
            c = 0;
            d = 0;
            h = 0;
            i = 0;
            a2 = 0;
            b = 0;
            f = 0;
            g = 0;
        } else {
            c = kVar.c();
            d = kVar.d();
            h = kVar.h();
            i = kVar.i();
            a2 = kVar.a();
            b = kVar.b();
            f = kVar.f();
            g = kVar.g();
            j = kVar.j();
            e = kVar.e();
        }
        return a(str, c, d, h, i, a2, b, f, g, j, e);
    }

    public static String a(String str, String str2) {
        try {
            return !TextUtils.isEmpty(str2) ? str.replace("__TM_COMBINE_INFO__", str2) : str;
        } catch (Exception unused) {
            return str;
        }
    }

    public static String a(List<String> list) {
        StringBuilder sb = new StringBuilder();
        if (list == null || list.size() == 0) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    public static List<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Arrays.asList(str.split(","));
    }
}
