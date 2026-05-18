package com.igexin.push.g;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Pair;
import com.getui.gtc.BuildConfig;
import com.google.android.exoplayer2.ExoPlayer;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.igexin.assist.util.AssistUtils;
import com.vivo.push.PushClientConstants;
import com.yfanads.android.qapp.Val;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    static long f6286a = 0;
    static HashMap<String, Object> b = new HashMap<>();
    private static final String c = "ro.miui.ui.version.name";
    private static final String d = "ro.miui.ui.version.code";
    private static final String e = "GT";
    private static volatile Boolean f;
    private static String g;
    private static PackageInfo h;

    /* JADX WARN: Code restructure failed: missing block: B:144:0x023a, code lost:
    
        if (r11 == false) goto L121;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x027a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent a(java.lang.String r17) throws java.net.URISyntaxException {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.g.d.a(java.lang.String):android.content.Intent");
    }

    private static boolean b() {
        boolean z;
        try {
            if (f != null) {
                return f.booleanValue();
            }
            String c2 = c("ro.miui.ui.version.name");
            String c3 = c("ro.miui.ui.version.code");
            if (!"Xiaomi".equalsIgnoreCase(com.igexin.push.core.e.G) && TextUtils.isEmpty(c2) && TextUtils.isEmpty(c3)) {
                z = false;
                f = Boolean.valueOf(z);
                return z;
            }
            z = true;
            f = Boolean.valueOf(z);
            return z;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static String c() {
        try {
            Field declaredField = BuildConfig.class.getDeclaredField("VERSION_NAME");
            declaredField.setAccessible(true);
            return ((String) declaredField.get(null)).substring(4);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return "";
        }
    }

    private static Intent d(String str) throws URISyntaxException {
        boolean z;
        int i;
        String str2;
        int lastIndexOf = str.lastIndexOf(35);
        if (lastIndexOf < 0) {
            return new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str));
        }
        int i2 = lastIndexOf + 1;
        boolean z2 = true;
        if (str.regionMatches(i2, "action(", 0, 7)) {
            int i3 = lastIndexOf + 8;
            int indexOf = str.indexOf(41, i3);
            str2 = str.substring(i3, indexOf);
            i = indexOf + 1;
            z = true;
        } else {
            z = false;
            i = i2;
            str2 = null;
        }
        Intent intent = new Intent(str2);
        int i4 = 33;
        if (str.regionMatches(i, "categories(", 0, 11)) {
            int i5 = i + 11;
            int indexOf2 = str.indexOf(41, i5);
            while (i5 < indexOf2) {
                int indexOf3 = str.indexOf(33, i5);
                if (indexOf3 < 0 || indexOf3 > indexOf2) {
                    indexOf3 = indexOf2;
                }
                if (i5 < indexOf3) {
                    intent.addCategory(str.substring(i5, indexOf3));
                }
                i5 = indexOf3 + 1;
            }
            i = indexOf2 + 1;
            z = true;
        }
        if (str.regionMatches(i, "type(", 0, 5)) {
            int i6 = i + 5;
            int indexOf4 = str.indexOf(41, i6);
            intent.setType(str.substring(i6, indexOf4));
            i = indexOf4 + 1;
            z = true;
        }
        if (str.regionMatches(i, "launchFlags(", 0, 12)) {
            int i7 = i + 12;
            int indexOf5 = str.indexOf(41, i7);
            intent.setFlags(Integer.decode(str.substring(i7, indexOf5)).intValue());
            intent.setFlags((~(67 | 128)) & intent.getFlags());
            i = indexOf5 + 1;
            z = true;
        }
        if (str.regionMatches(i, "component(", 0, 10)) {
            int i8 = i + 10;
            int indexOf6 = str.indexOf(41, i8);
            int indexOf7 = str.indexOf(33, i8);
            if (indexOf7 >= 0 && indexOf7 < indexOf6) {
                intent.setComponent(new ComponentName(str.substring(i8, indexOf7), str.substring(indexOf7 + 1, indexOf6)));
            }
            i = indexOf6 + 1;
            z = true;
        }
        if (str.regionMatches(i, "extras(", 0, 7)) {
            int i9 = i + 7;
            int indexOf8 = str.indexOf(41, i9);
            int i10 = -1;
            if (indexOf8 == -1) {
                throw new URISyntaxException(str, "EXTRA missing trailing ')'", i9);
            }
            if (intent.getExtras() == null) {
                intent.putExtras(new Bundle());
            }
            Bundle extras = intent.getExtras();
            while (i9 < indexOf8) {
                int indexOf9 = str.indexOf(61, i9);
                int i11 = i9 + 1;
                if (indexOf9 <= i11 || i9 >= indexOf8) {
                    throw new URISyntaxException(str, "EXTRA missing '='", i9);
                }
                char charAt = str.charAt(i9);
                String substring = str.substring(i11, indexOf9);
                int i12 = indexOf9 + 1;
                int indexOf10 = str.indexOf(i4, i12);
                if (indexOf10 == i10 || indexOf10 >= indexOf8) {
                    indexOf10 = indexOf8;
                }
                if (i12 >= indexOf10) {
                    throw new URISyntaxException(str, "EXTRA missing '!'", i12);
                }
                String substring2 = str.substring(i12, indexOf10);
                if (charAt == 'B') {
                    extras.putBoolean(substring, Boolean.parseBoolean(substring2));
                } else if (charAt == 'S') {
                    extras.putString(substring, Uri.decode(substring2));
                } else if (charAt == 'f') {
                    extras.putFloat(substring, Float.parseFloat(substring2));
                } else if (charAt == 'i') {
                    extras.putInt(substring, Integer.parseInt(substring2));
                } else if (charAt == 'l') {
                    extras.putLong(substring, Long.parseLong(substring2));
                } else {
                    if (charAt != 's') {
                        switch (charAt) {
                            case 'b':
                                extras.putByte(substring, Byte.parseByte(substring2));
                                break;
                            case 'c':
                                extras.putChar(substring, Uri.decode(substring2).charAt(0));
                                break;
                            case 'd':
                                try {
                                    extras.putDouble(substring, Double.parseDouble(substring2));
                                    break;
                                } catch (NumberFormatException unused) {
                                    throw new URISyntaxException(str, "EXTRA value can't be parsed", indexOf10);
                                }
                            default:
                                throw new URISyntaxException(str, "EXTRA has unknown type", indexOf10);
                        }
                        throw new URISyntaxException(str, "EXTRA value can't be parsed", indexOf10);
                    }
                    extras.putShort(substring, Short.parseShort(substring2));
                }
                char charAt2 = str.charAt(indexOf10);
                if (charAt2 == ')') {
                    intent.putExtras(extras);
                } else {
                    if (charAt2 != '!') {
                        throw new URISyntaxException(str, "EXTRA missing '!'", indexOf10);
                    }
                    i9 = indexOf10 + 1;
                    i4 = 33;
                    i10 = -1;
                }
            }
            intent.putExtras(extras);
        } else {
            z2 = z;
        }
        intent.setData(z2 ? Uri.parse(str.substring(0, lastIndexOf)) : Uri.parse(str));
        if (intent.getAction() != null) {
            return intent;
        }
        intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
        return intent;
    }

    public static Pair<ServiceInfo, Class> a(Context context, Class cls) {
        try {
            if (h == null) {
                h = context.getPackageManager().getPackageInfo(context.getPackageName(), 516);
            }
            ServiceInfo[] serviceInfoArr = h.services;
            if (serviceInfoArr != null && serviceInfoArr.length > 0) {
                int length = serviceInfoArr.length;
                for (int i = 0; i < length; i++) {
                    ServiceInfo serviceInfo = serviceInfoArr[i];
                    try {
                        Class<?> cls2 = Class.forName(serviceInfo.name);
                        if (cls2 != cls && cls.isAssignableFrom(cls2)) {
                            com.igexin.c.a.c.a.b("GT", cls.getSimpleName() + " child is " + cls2.getSimpleName());
                            return Pair.create(serviceInfo, cls2);
                        }
                    } catch (Throwable th) {
                        com.igexin.c.a.c.a.a(th);
                    }
                }
            }
        } catch (Throwable th2) {
            com.igexin.c.a.c.a.a(th2);
            com.igexin.c.a.c.a.c.a().a(" findGtImplClassInManifest error = " + th2.toString());
        }
        return Pair.create(null, null);
    }

    public static boolean b(int i, boolean z) {
        try {
            if (com.igexin.push.core.e.l == null || !AssistUtils.BRAND_VIVO.equalsIgnoreCase(com.igexin.push.core.e.G)) {
                return false;
            }
            Intent intent = new Intent();
            intent.setAction("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
            intent.putExtra(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, com.igexin.push.core.e.l.getPackageName());
            Intent launchIntentForPackage = com.igexin.push.core.e.l.getPackageManager().getLaunchIntentForPackage(com.igexin.push.core.e.l.getPackageName());
            if (launchIntentForPackage == null || launchIntentForPackage.getComponent() == null) {
                return false;
            }
            int intValue = ((Integer) q.b(com.igexin.push.core.e.l, q.i, 0)).intValue();
            if (!z) {
                i += intValue;
            }
            q.a(com.igexin.push.core.e.l, q.i, Integer.valueOf(i));
            intent.putExtra(PushClientConstants.TAG_CLASS_NAME, launchIntentForPackage.getComponent().getClassName());
            intent.putExtra("notificationNum", i);
            intent.addFlags(16777216);
            com.igexin.push.core.e.l.sendBroadcast(intent);
            return true;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return false;
        }
    }

    private static String c(String str) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
            try {
                String readLine = bufferedReader.readLine();
                try {
                    bufferedReader.close();
                } catch (IOException e2) {
                    com.igexin.c.a.c.a.a(e2);
                }
                return readLine;
            } catch (Exception unused) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e3) {
                        com.igexin.c.a.c.a.a(e3);
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e4) {
                        com.igexin.c.a.c.a.a(e4);
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String a(Context context) {
        try {
            Intent launchIntentForPackage = context.getApplicationContext().getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            return (launchIntentForPackage == null || launchIntentForPackage.getComponent() == null) ? "" : launchIntentForPackage.getComponent().getClassName();
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return "";
        }
    }

    public static boolean b(String str) {
        try {
            if (TextUtils.isEmpty(g)) {
                g = c();
                com.igexin.c.a.c.a.b("GT", " gtcVersion = " + g);
            }
            String[] split = g.split("\\.");
            String[] split2 = str.split("\\.");
            if (split.length >= 4 && split2.length >= 4) {
                for (int i = 0; i < 3; i++) {
                    int parseInt = Integer.parseInt(split2[i]);
                    int parseInt2 = Integer.parseInt(split[i]);
                    if (parseInt2 != parseInt) {
                        return parseInt2 < parseInt;
                    }
                }
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
        return false;
    }

    public static boolean c(int i, boolean z) {
        try {
            if (com.igexin.push.core.e.l == null || !AssistUtils.BRAND_OPPO.equalsIgnoreCase(com.igexin.push.core.e.G)) {
                return false;
            }
            int intValue = ((Integer) q.b(com.igexin.push.core.e.l, q.j, 0)).intValue();
            if (!z) {
                i += intValue;
            }
            q.a(com.igexin.push.core.e.l, q.j, Integer.valueOf(i));
            Intent intent = new Intent("com.oppo.unsettledevent");
            intent.putExtra(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, com.igexin.push.core.e.l.getPackageName());
            intent.putExtra("number", i);
            intent.putExtra("upgradeNumber", i);
            List<ResolveInfo> queryBroadcastReceivers = com.igexin.push.core.e.l.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers != null && queryBroadcastReceivers.size() > 0) {
                com.igexin.push.core.e.l.sendBroadcast(intent);
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("app_badge_count", i);
            com.igexin.push.core.e.l.getContentResolver().call(Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", (String) null, bundle);
            return true;
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            return false;
        }
    }

    public static String a(ApplicationInfo applicationInfo) {
        try {
            String string = applicationInfo.metaData.getString(com.igexin.push.core.b.f6091a);
            if (TextUtils.isEmpty(string)) {
                string = applicationInfo.packageName;
            }
            Class<?> cls = Class.forName(string + ".BuildConfig");
            return (String) cls.getField("GETUI_APPID").get(cls);
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a("get cf error|" + e2.toString(), new Object[0]);
            return "";
        }
    }

    public static HashMap<String, Object> a() {
        boolean z;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - f6286a < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                return b;
            }
            HashMap<String, Object> hashMap = b;
            Boolean bool = Boolean.FALSE;
            hashMap.put("isPause", bool);
            b.put("isTranslucent", bool);
            f6286a = currentTimeMillis;
            Class<?> cls = Class.forName(Val.AT);
            Activity activity = null;
            Object invoke = cls.getMethod(Val.CAT, null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(invoke);
            if (arrayMap.size() <= 0) {
                return b;
            }
            Iterator it = arrayMap.values().iterator();
            Boolean bool2 = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Class<?> cls2 = next.getClass();
                Field declaredField2 = cls2.getDeclaredField("activity");
                declaredField2.setAccessible(true);
                Activity activity2 = (Activity) declaredField2.get(next);
                Field declaredField3 = cls2.getDeclaredField("paused");
                declaredField3.setAccessible(true);
                boolean z2 = declaredField3.getBoolean(next);
                if (bool2 == null) {
                    z = z2;
                } else if (bool2.booleanValue() && z2) {
                    z = true;
                }
                bool2 = Boolean.valueOf(z);
                if (!z2) {
                    activity = activity2;
                }
            }
            z = activity != null ? activity.getTheme().obtainStyledAttributes(new int[]{R.attr.windowIsTranslucent}).getBoolean(0, false) : false;
            b.put("isPause", Boolean.valueOf(Boolean.TRUE.equals(bool2)));
            b.put("isTranslucent", Boolean.valueOf(z));
            return b;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return b;
        }
    }

    public static synchronized boolean a(int i, boolean z) {
        synchronized (d.class) {
            try {
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
            }
            if (com.igexin.push.core.e.l == null) {
                return false;
            }
            String str = com.igexin.push.core.e.G;
            if (!AssistUtils.BRAND_HW.equalsIgnoreCase(str)) {
                if (AssistUtils.BRAND_HON.equalsIgnoreCase(str)) {
                }
                return false;
            }
            int intValue = ((Integer) q.b(com.igexin.push.core.e.l, q.h, 0)).intValue();
            if (!z) {
                i += intValue;
            }
            q.a(com.igexin.push.core.e.l, q.h, Integer.valueOf(i));
            Bundle bundle = new Bundle();
            bundle.putString("package", com.igexin.push.core.e.g);
            bundle.putString("class", a(com.igexin.push.core.e.l));
            bundle.putInt("badgenumber", i);
            Uri parse = Uri.parse("content://com.huawei.android.launcher.settings/badge/");
            Uri parse2 = Uri.parse("content://com.hihonor.android.launcher.settings/badge/");
            if (TextUtils.isEmpty(com.igexin.push.core.e.l.getContentResolver().getType(parse))) {
                parse = parse2;
            }
            com.igexin.push.core.e.l.getContentResolver().call(parse, "change_badge", (String) null, bundle);
            return true;
        }
    }

    public static boolean a(String... strArr) {
        for (int i = 0; i < 5; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                return true;
            }
        }
        return false;
    }
}
