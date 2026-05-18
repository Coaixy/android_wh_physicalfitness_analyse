package com.opos.cmn.biz.ststrategy.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public static long a(Context context) {
        long j = 30;
        if (context == null) {
            return 30L;
        }
        SharedPreferences g = g(context);
        if (g != null) {
            try {
                j = g.getLong("nxLimitNew", 30L);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("SPUtil", "", e);
                return 30L;
            }
        }
        long j2 = 15;
        if (j >= 15) {
            j2 = 10080;
            if (j <= 10080) {
                return j;
            }
        }
        return j2;
    }

    public static long b(Context context, String str) {
        SharedPreferences g;
        if (context == null || TextUtils.isEmpty(str) || (g = g(context)) == null) {
            return 0L;
        }
        return g.getLong("lastTime_" + str, 0L);
    }

    public static int c(Context context) {
        SharedPreferences g;
        int i = (context == null || (g = g(context)) == null) ? 60 : g.getInt("dtLimit", 60);
        if (i < 60) {
            return 60;
        }
        return i;
    }

    public static int d(Context context) {
        SharedPreferences g;
        if (context == null || (g = g(context)) == null) {
            return 2880;
        }
        return g.getInt("blackListLimit", 2880);
    }

    public static long e(Context context, String str) {
        SharedPreferences g;
        if (context == null || TextUtils.isEmpty(str) || (g = g(context)) == null) {
            return 0L;
        }
        return g.getLong("firDTLimit_" + str, 0L);
    }

    public static boolean f(Context context) {
        SharedPreferences g;
        if (context == null || (g = g(context)) == null) {
            return false;
        }
        return g.getBoolean("isWbsVer", false);
    }

    private static final SharedPreferences g(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("com.opos.st.strategy.prefs", 0);
    }

    public static void a(Context context, int i) {
        SharedPreferences g;
        if (context == null || (g = g(context)) == null) {
            return;
        }
        SharedPreferences.Editor edit = g.edit();
        edit.putInt("dtLimit", i);
        edit.apply();
    }

    public static String b(Context context) {
        SharedPreferences g = g(context);
        String string = g != null ? g.getString("lastRegion", "") : "";
        com.opos.cmn.an.f.a.b("SPUtil", "getLastRegion=" + string);
        return string;
    }

    public static long c(Context context, String str) {
        SharedPreferences g;
        if (context == null) {
            return 0L;
        }
        try {
            if (TextUtils.isEmpty(str) || (g = g(context)) == null) {
                return 0L;
            }
            return g.getLong("curr_" + str, 0L);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("SPUtil", "", e);
            return 0L;
        }
    }

    public static long d(Context context, String str) {
        SharedPreferences g;
        if (context == null || TextUtils.isEmpty(str) || (g = g(context)) == null) {
            return 0L;
        }
        return g.getLong("firReq_" + str, 0L);
    }

    public static void e(Context context) {
        SharedPreferences g;
        if (context == null || (g = g(context)) == null) {
            return;
        }
        SharedPreferences.Editor edit = g.edit();
        edit.putBoolean("isWbsVer", true);
        edit.apply();
    }

    public static void a(Context context, long j) {
        SharedPreferences g;
        if (context == null || (g = g(context)) == null) {
            return;
        }
        SharedPreferences.Editor edit = g.edit();
        if (j < 15 || j > 10080) {
            j = j < 15 ? 15L : j > 10080 ? 10080L : 30L;
        }
        edit.putLong("nxLimitNew", j);
        edit.apply();
    }

    public static void b(Context context, int i) {
        SharedPreferences g;
        if (context == null || (g = g(context)) == null) {
            return;
        }
        SharedPreferences.Editor edit = g.edit();
        edit.putInt("blackListLimit", i);
        edit.apply();
    }

    public static void c(Context context, String str, long j) {
        SharedPreferences g;
        if (context == null || TextUtils.isEmpty(str) || (g = g(context)) == null) {
            return;
        }
        SharedPreferences.Editor edit = g.edit();
        edit.putLong("firReq_" + str, j);
        edit.apply();
    }

    public static void d(Context context, String str, long j) {
        SharedPreferences g;
        if (context == null || TextUtils.isEmpty(str) || (g = g(context)) == null) {
            return;
        }
        SharedPreferences.Editor edit = g.edit();
        edit.putLong("firDTLimit_" + str, j);
        edit.apply();
    }

    public static void a(Context context, String str) {
        SharedPreferences g = g(context);
        if (context == null || g == null || str == null) {
            return;
        }
        com.opos.cmn.an.f.a.b("SPUtil", "setLastRegion=" + str);
        SharedPreferences.Editor edit = g.edit();
        edit.putString("lastRegion", str);
        edit.apply();
    }

    public static void b(Context context, String str, long j) {
        SharedPreferences g;
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || (g = g(context)) == null) {
                    return;
                }
                SharedPreferences.Editor edit = g.edit();
                edit.putLong("curr_" + str, j);
                edit.apply();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("SPUtil", "", e);
            }
        }
    }

    public static void a(Context context, String str, long j) {
        SharedPreferences g;
        if (context == null || TextUtils.isEmpty(str) || (g = g(context)) == null) {
            return;
        }
        SharedPreferences.Editor edit = g.edit();
        edit.putLong("lastTime_" + str, j);
        edit.apply();
    }
}
