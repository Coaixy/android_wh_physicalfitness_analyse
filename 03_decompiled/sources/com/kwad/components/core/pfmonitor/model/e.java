package com.kwad.components.core.pfmonitor.model;

import android.content.Context;
import android.os.Environment;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private String ahT;
    private String ahU;
    private String ahV;

    private e(String str, String str2, String str3) {
        this.ahT = str;
        this.ahU = str2;
        this.ahV = str3;
    }

    private static String aG(Context context) {
        try {
            return context.getExternalFilesDir(null).getParent();
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return null;
        }
    }

    private static String aH(Context context) {
        try {
            return context.getExternalFilesDir(null).getAbsolutePath();
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return null;
        }
    }

    private static String aI(Context context) {
        try {
            return context.getExternalFilesDir(null).getAbsolutePath();
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return null;
        }
    }

    private static String aJ(Context context) {
        return context.getDataDir().getAbsolutePath();
    }

    public static e j(Context context, String str) {
        if (str.startsWith("/appInner/")) {
            return new e("/appInner/", str, aJ(context) + str.substring(9));
        }
        if (str.startsWith("/appInnerFiles/")) {
            try {
                return new e("/appInnerFiles/", str, context.getFilesDir().getAbsolutePath() + str.substring(14));
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                return null;
            }
        }
        if (str.startsWith("/appInnerCache/")) {
            try {
                return new e("/appInnerCache/", str, context.getCacheDir().getAbsolutePath() + str.substring(14));
            } catch (Exception e2) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e2);
                return null;
            }
        }
        if (str.startsWith("/appExternal/")) {
            String substring = str.substring(12);
            String aG = aG(context);
            if (aG == null) {
                return null;
            }
            return new e("/appExternal/", str, aG + substring);
        }
        if (str.startsWith("/appExternalFiles/")) {
            String substring2 = str.substring(17);
            return new e("/appExternalFiles/", str, aH(context) + substring2);
        }
        if (str.startsWith("/appExternalCache/")) {
            String substring3 = str.substring(17);
            return new e("/appExternalCache/", str, aI(context) + substring3);
        }
        if (!str.startsWith("/sdcard/")) {
            return null;
        }
        return new e("/sdcard/", str, Environment.getExternalStorageDirectory().getAbsolutePath() + str.substring(7));
    }

    public final String vu() {
        return this.ahV;
    }

    public final String vv() {
        return this.ahU;
    }
}
