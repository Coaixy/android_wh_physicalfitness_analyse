package com.android.msasdk;

import android.content.Context;
import android.content.pm.PackageInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AppUtil {
    public static native PackageInfo getAppInfo(Context context, String str);

    public static native boolean isDebuggable(Context context);

    public static native boolean isInstalled(Context context, String str);

    public static native boolean isSystemApp(Context context, String str);
}
