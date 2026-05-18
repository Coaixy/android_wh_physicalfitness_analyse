package com.opos.cmn.an.h.e;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static TelephonyManager f7264a;

    public static TelephonyManager a(Context context) {
        if (f7264a == null && context != null) {
            f7264a = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
        }
        return f7264a;
    }

    public static String b(Context context) {
        if (context == null) {
            return "none";
        }
        try {
            TelephonyManager a2 = a(context);
            return a2 != null ? a2.getNetworkOperatorName() : "none";
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("TelMgrTool", "", e);
            return "none";
        }
    }

    public static String c(Context context) {
        if (context == null) {
            return "none";
        }
        try {
            TelephonyManager a2 = a(context);
            return a2 != null ? a2.getSimOperatorName() : "none";
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("TelMgrTool", "", e);
            return "none";
        }
    }

    public static String d(Context context) {
        if (context == null) {
            return "none";
        }
        try {
            TelephonyManager a2 = a(context);
            return a2 != null ? a2.getSimOperator() : "none";
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("TelMgrTool", "", e);
            return "none";
        }
    }

    public static String e(Context context) {
        if (context == null) {
            return "none";
        }
        try {
            return a(d(context));
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("TelMgrTool", "", e);
            return "none";
        }
    }

    private static String a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("46000") || str.startsWith("46002") || str.startsWith("46004") || str.startsWith("46007") || str.startsWith("46008")) {
                return "mobile";
            }
            if (str.startsWith("46001") || str.startsWith("46006") || str.startsWith("46009")) {
                return "unicom";
            }
            if (str.startsWith("46003") || str.startsWith("46011")) {
                return "telecom";
            }
        }
        return "none";
    }
}
