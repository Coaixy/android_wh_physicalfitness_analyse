package cn.fly.verify;

import android.text.TextUtils;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class af {

    /* renamed from: a, reason: collision with root package name */
    protected static SharePrefrenceHelper f1586a;

    static {
        try {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(cn.fly.verify.util.a.c());
            f1586a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("Fly_Pure_Cache", 1);
        } catch (Throwable unused) {
        }
    }

    public static int a(String str, int i) {
        return f1586a.getInt(str, i);
    }

    public static void b(String str, int i) {
        f1586a.putInt(str, Integer.valueOf(i));
    }

    public static long a(String str, long j) {
        return f1586a.getLong(str, j);
    }

    public static void b(String str, long j) {
        f1586a.putLong(str, Long.valueOf(j));
    }

    public static String a(String str) {
        return f1586a.getString(str);
    }

    public static void b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            f1586a.remove(str);
        } else {
            f1586a.putString(str, str2);
        }
    }

    public static String a(String str, String str2) {
        return f1586a.getString(str, str2);
    }

    public static void b(String str, boolean z) {
        f1586a.putBoolean(str, Boolean.valueOf(z));
    }

    public static boolean a(String str, boolean z) {
        return f1586a.getBoolean(str, z);
    }
}
