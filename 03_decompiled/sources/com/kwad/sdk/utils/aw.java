package com.kwad.sdk.utils;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Process;
import android.provider.Settings;
import com.alibaba.idst.nui.FileUtil;
import com.hjq.permissions.Permission;
import com.igexin.assist.sdk.AssistPushConsts;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class aw {
    private static Map<String, Integer> boR;
    private static Set<String> boS;
    private static Method boT;

    static {
        HashSet hashSet = new HashSet();
        boS = hashSet;
        hashSet.add(Permission.REQUEST_INSTALL_PACKAGES);
        boS.add(Permission.WRITE_SETTINGS);
        boS.add(Permission.SYSTEM_ALERT_WINDOW);
    }

    public static int aA(Context context, String str) {
        int aB;
        if (boR == null) {
            h(aa.dh(context));
        }
        if (boS.contains(str) && (aB = aB(context, str)) != -2) {
            return aB;
        }
        int aC = aC(context, str);
        if (aC != -2) {
            return aC;
        }
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable unused) {
            return aC;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static int aB(Context context, String str) {
        char c;
        str.hashCode();
        switch (str.hashCode()) {
            case -2078357533:
                if (str.equals(Permission.WRITE_SETTINGS)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1561629405:
                if (str.equals(Permission.SYSTEM_ALERT_WINDOW)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1777263169:
                if (str.equals(Permission.REQUEST_INSTALL_PACKAGES)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                try {
                    if (!Settings.System.canWrite(context)) {
                        return -1;
                    }
                    return 0;
                } catch (Throwable unused) {
                    break;
                }
            case 1:
                try {
                    if (!Settings.canDrawOverlays(context)) {
                        return -1;
                    }
                    return 0;
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                    break;
                }
            case 2:
                if (!aa.dg(context)) {
                    return -1;
                }
                return 0;
            default:
                return -2;
        }
    }

    private static int aC(Context context, String str) {
        if (boR == null || str == null || !boR.containsKey(str)) {
            return -2;
        }
        try {
            Integer num = boR.get(str);
            if (num == null) {
                return -2;
            }
            if (boT == null) {
                Class cls = Integer.TYPE;
                Method declaredMethod = AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class);
                boT = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return ((Integer) boT.invoke((AppOpsManager) context.getSystemService("appops"), num, Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0 ? 0 : -1;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            return 0;
        }
    }

    public static boolean dJ(Context context) {
        int i;
        try {
            i = Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled");
        } catch (Throwable unused) {
            i = 0;
        }
        return i == 1;
    }

    private static void h(String[] strArr) {
        if (strArr == null) {
            return;
        }
        boR = new HashMap();
        for (String str : strArr) {
            try {
                Integer num = (Integer) ab.c(AppOpsManager.class, AssistPushConsts.OPPO_PREFIX + hW(str));
                if (num.intValue() >= 0) {
                    boR.put(str, num);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static String hW(String str) {
        if (str == null) {
            return null;
        }
        int lastIndexOf = str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR);
        if (lastIndexOf < 0) {
            return str;
        }
        try {
            return str.substring(lastIndexOf + 1);
        } catch (Exception unused) {
            return str;
        }
    }
}
