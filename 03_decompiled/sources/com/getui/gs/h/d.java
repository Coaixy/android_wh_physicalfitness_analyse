package com.getui.gs.h;

import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.text.TextUtils;
import com.getui.gs.h.b;
import com.getui.gtc.base.util.CommonUtil;
import com.igexin.sdk.PushManager;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, String> f4608a = new HashMap<String, String>() { // from class: com.getui.gs.h.d.1
        {
            put("46000", "中国移动");
            put("46002", "中国移动");
            put("46007", "中国移动");
            put("46008", "中国移动");
            put("46001", "中国联通");
            put("46006", "中国联通");
            put("46009", "中国联通");
            put("46003", "中国电信");
            put("46005", "中国电信");
            put("46011", "中国电信");
            put("46004", "中国卫通");
            put("46020", "中国铁通");
        }
    };

    public static String a() {
        try {
            Class<?> a2 = e.a("com.getui.oneid.OneIDManager");
            Object invoke = e.a(a2, "getInstance", new Class[0]).invoke(null, null);
            Class<?> a3 = e.a("com.getui.oneid.OneResponse");
            Method a4 = e.a(a2, "getOneResponse", new Class[0]);
            a4.setAccessible(true);
            Object invoke2 = a4.invoke(invoke, null);
            if (invoke2 == null) {
                return "";
            }
            Method a5 = e.a(a3, "getOneAID", new Class[0]);
            a5.setAccessible(true);
            Object invoke3 = a5.invoke(invoke2, null);
            return invoke3 instanceof String ? (String) invoke3 : "";
        } catch (Throwable th) {
            b.b("getOneId error" + th.getMessage());
            return "";
        }
    }

    public static String b() {
        return CommonUtil.isAppForeground() ? "1" : "0";
    }

    public static String a(PackageItemInfo packageItemInfo, String str) {
        if (packageItemInfo != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return packageItemInfo.metaData.getString(str);
                }
            } catch (Throwable th) {
                b.a(th);
            }
        }
        return null;
    }

    public static String b(Context context) {
        try {
            Object invoke = PushManager.class.getDeclaredMethod("getClientid", Context.class).invoke(PushManager.class.getDeclaredMethod("getInstance", null).invoke(null, null), context);
            return invoke != null ? (String) invoke : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static <E> String a(List<E> list, int i, int i2) {
        if (list == null || list.isEmpty()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        int max = Math.max(i, 0);
        int min = Math.min(i2, list.size() - 1);
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        while (true) {
            if (max > min) {
                break;
            }
            sb.append(list.get(max));
            if (max == min) {
                sb.append(']');
                break;
            }
            sb.append(',');
            sb.append(' ');
            max++;
        }
        return sb.toString();
    }

    public static SimpleDateFormat a(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        return simpleDateFormat;
    }

    public static Date a(long j) {
        Date date = new Date(j);
        return new Date(date.getYear(), date.getMonth(), date.getDate());
    }

    public static boolean a(Context context) {
        try {
            return ((Boolean) NotificationManager.class.getDeclaredMethod("areNotificationsEnabled", null).invoke((NotificationManager) context.getSystemService("notification"), null)).booleanValue();
        } catch (Throwable th) {
            b.a.f4600a.f4599a.w(th);
            return true;
        }
    }
}
