package com.baidu.oauth.sdkbqt.auth;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.huawei.hms.framework.common.ContainerUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.SimpleTimeZone;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3662a = "EEE, dd-MMM-yyyy HH:mm:ss 'GMT'";
    private static final String b = "https://";

    public String a(Context context) {
        return a(context, com.baidu.oauth.sdkbqt.a.c.g(), "BDUSS");
    }

    public boolean b(Context context, String str) {
        if (context == null) {
            return false;
        }
        HashMap<String, String> hashMap = new HashMap<>(2);
        try {
            Iterator<String> it = com.baidu.oauth.sdkbqt.a.c.f().iterator();
            while (it.hasNext()) {
                String next = it.next();
                hashMap.put("https://" + next, b(next, "BDUSS", str));
            }
            a(context, hashMap);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean c(Context context, String str) {
        if (context == null) {
            return false;
        }
        HashMap<String, String> hashMap = new HashMap<>(2);
        try {
            Iterator<String> it = com.baidu.oauth.sdkbqt.a.c.e().iterator();
            while (it.hasNext()) {
                String next = it.next();
                hashMap.put("https://" + next, c(next, "PTOKEN", str));
            }
            a(context, hashMap);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean d(Context context, String str) {
        if (context == null) {
            return false;
        }
        HashMap<String, String> hashMap = new HashMap<>(2);
        try {
            Iterator<String> it = com.baidu.oauth.sdkbqt.a.c.f().iterator();
            while (it.hasNext()) {
                String next = it.next();
                hashMap.put("https://" + next, a(next, "BDUSS_BFESS", str));
            }
            a(context, hashMap);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                HashMap<String, String> hashMap = new HashMap<>(3);
                Iterator<String> it = com.baidu.oauth.sdkbqt.a.c.d().iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    hashMap.put("https://" + next, a(next, str));
                }
                a(context, hashMap);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private String b(String str, String str2, String str3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(1, TextUtils.isEmpty(str3) ? -8 : 8);
        return a(str, str2, str3, calendar.getTime(), true);
    }

    private String c(String str, String str2, String str3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(1, TextUtils.isEmpty(str3) ? -8 : 8);
        return a(str, str2, str3, calendar.getTime(), true);
    }

    private String a(String str, String str2, String str3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(1, TextUtils.isEmpty(str3) ? -8 : 8);
        return a(str, str2, str3, calendar.getTime(), true);
    }

    private String a(String str, String str2) {
        return "cuid=" + str2 + ";domain=" + str + ";path=/;httponly";
    }

    private String a(String str, String str2, String str3, Date date, boolean z) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f3662a, Locale.US);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "GMT"));
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        sb.append(str3);
        sb.append(";domain=");
        sb.append(str);
        sb.append(";path=/;expires=");
        sb.append(simpleDateFormat.format(date));
        sb.append(";httponly");
        sb.append(z ? ";secure" : "");
        return sb.toString();
    }

    private void a(Context context, HashMap<String, String> hashMap) {
        com.baidu.oauth.sdkbqt.a.h.a((Object) context, "context is null");
        if (hashMap == null || hashMap.size() == 0) {
            return;
        }
        CookieSyncManager.createInstance(context);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        for (String str : hashMap.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(hashMap.get(str))) {
                cookieManager.setCookie(str, hashMap.get(str));
            }
        }
        cookieManager.flush();
    }

    private String a(Context context, String str, String str2) {
        try {
            CookieSyncManager.createInstance(context);
            String cookie = CookieManager.getInstance().getCookie(str);
            if (TextUtils.isEmpty(cookie)) {
                return "";
            }
            for (String str3 : cookie.split(";")) {
                String trim = str3.trim();
                if (!TextUtils.isEmpty(trim)) {
                    String[] split = trim.split(ContainerUtils.KEY_VALUE_DELIMITER);
                    if (split.length == 2 && split[0].equals(str2)) {
                        return split[1];
                    }
                }
            }
            return "";
        } catch (Throwable th) {
            com.baidu.oauth.sdkbqt.a.d.a(th);
            return "";
        }
    }
}
