package com.yfanads.android.dp;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class DpNative {
    static {
        try {
            System.loadLibrary("yf_ads");
        } catch (UnsatisfiedLinkError e) {
            Log.e("yf_native", "load so failed: " + e.getMessage());
        }
    }

    public static native boolean ghr(Context context, String str, String str2);

    public static native boolean ghr2(Intent intent, String str);

    public static native Intent gnt(Context context, Intent intent);

    public static native boolean gop(Intent intent);

    public static native Intent gst(Intent intent);

    public static native void scl(Intent intent);

    public static native boolean txm(Context context, Intent intent);
}
