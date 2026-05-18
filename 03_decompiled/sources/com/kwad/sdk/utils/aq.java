package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.net.InetAddress;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class aq {
    private static int boJ = 0;
    private static boolean boK = false;
    private static String boL = "";

    public static int dA(Context context) {
        if (context != null && SystemUtil.b(context, com.kuaishou.weapon.p0.g.b) && SystemUtil.b(context, "android.permission.READ_PHONE_STATE")) {
            try {
                NetworkInfo dy = dy(context);
                if (dy != null && dy.isConnected()) {
                    if (1 == dy.getType()) {
                        return 100;
                    }
                    TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
                    if (telephonyManager != null) {
                        int n = n(context, telephonyManager.getNetworkType());
                        if (n == 20) {
                            return 5;
                        }
                        switch (n) {
                        }
                        return 0;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @Nullable
    @SuppressLint({"MissingPermission"})
    public static NetworkInfo dy(Context context) {
        ConnectivityManager connectivityManager;
        if (!SystemUtil.b(context, com.kuaishou.weapon.p0.g.b) || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return null;
        }
        try {
            return connectivityManager.getActiveNetworkInfo();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String dz(Context context) {
        try {
            NetworkInfo dy = dy(context);
            if (dy != null && dy.isConnected()) {
                int type = dy.getType();
                if (type == 0) {
                    String subtypeName = dy.getSubtypeName();
                    return TextUtils.isEmpty(subtypeName) ? dy.getTypeName() : subtypeName;
                }
                if (type == 1) {
                    return dy.getTypeName();
                }
            }
        } catch (Exception unused) {
        }
        return "unknown";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a0 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:9:0x001a, B:11:0x0033, B:12:0x0036, B:15:0x009d, B:16:0x00a0, B:17:0x00ae, B:19:0x00b2, B:21:0x00b8, B:23:0x00be, B:26:0x00c5, B:28:0x00cb, B:29:0x00ce, B:31:0x00d4, B:32:0x00d7, B:39:0x00a3, B:40:0x00a6, B:41:0x00a9, B:42:0x003b, B:45:0x0048, B:48:0x0052, B:51:0x005c, B:54:0x0066, B:57:0x0071, B:60:0x0079, B:63:0x0081, B:66:0x0089, B:69:0x0091, B:72:0x00ac), top: B:7:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:9:0x001a, B:11:0x0033, B:12:0x0036, B:15:0x009d, B:16:0x00a0, B:17:0x00ae, B:19:0x00b2, B:21:0x00b8, B:23:0x00be, B:26:0x00c5, B:28:0x00cb, B:29:0x00ce, B:31:0x00d4, B:32:0x00d7, B:39:0x00a3, B:40:0x00a6, B:41:0x00a9, B:42:0x003b, B:45:0x0048, B:48:0x0052, B:51:0x005c, B:54:0x0066, B:57:0x0071, B:60:0x0079, B:63:0x0081, B:66:0x0089, B:69:0x0091, B:72:0x00ac), top: B:7:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:9:0x001a, B:11:0x0033, B:12:0x0036, B:15:0x009d, B:16:0x00a0, B:17:0x00ae, B:19:0x00b2, B:21:0x00b8, B:23:0x00be, B:26:0x00c5, B:28:0x00cb, B:29:0x00ce, B:31:0x00d4, B:32:0x00d7, B:39:0x00a3, B:40:0x00a6, B:41:0x00a9, B:42:0x003b, B:45:0x0048, B:48:0x0052, B:51:0x005c, B:54:0x0066, B:57:0x0071, B:60:0x0079, B:63:0x0081, B:66:0x0089, B:69:0x0091, B:72:0x00ac), top: B:7:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:9:0x001a, B:11:0x0033, B:12:0x0036, B:15:0x009d, B:16:0x00a0, B:17:0x00ae, B:19:0x00b2, B:21:0x00b8, B:23:0x00be, B:26:0x00c5, B:28:0x00cb, B:29:0x00ce, B:31:0x00d4, B:32:0x00d7, B:39:0x00a3, B:40:0x00a6, B:41:0x00a9, B:42:0x003b, B:45:0x0048, B:48:0x0052, B:51:0x005c, B:54:0x0066, B:57:0x0071, B:60:0x0079, B:63:0x0081, B:66:0x0089, B:69:0x0091, B:72:0x00ac), top: B:7:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int e(android.content.Context r9, java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.sdk.utils.aq.e(android.content.Context, java.lang.String, boolean):int");
    }

    public static int getActiveNetworkType(Context context) {
        try {
            NetworkInfo dy = dy(context);
            if (dy == null) {
                return -1;
            }
            return dy.getType();
        } catch (Exception unused) {
            return -1;
        }
    }

    private static int getSubId() {
        return SubscriptionManager.getDefaultDataSubscriptionId();
    }

    public static String h(Context context, boolean z) {
        if (z) {
            return "";
        }
        if (!TextUtils.isEmpty(boL)) {
            return boL;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            try {
                boL = telephonyManager.getSimOperator();
            } catch (Exception unused) {
            }
        }
        return boL;
    }

    private static boolean hR(@NonNull String str) {
        return str.contains("nrState=NOT_RESTRICTED") || str.contains("nrState=CONNECTED");
    }

    @WorkerThread
    public static boolean hS(String str) {
        return t(str, 3000);
    }

    public static boolean isMobileConnected(Context context) {
        try {
            NetworkInfo dy = dy(context);
            if (dy != null && dy.isConnected()) {
                if (dy.getType() == 0) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean isNetworkConnected(Context context) {
        try {
            NetworkInfo dy = dy(context);
            if (dy != null) {
                if (dy.isConnected()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isWifiConnected(Context context) {
        try {
            NetworkInfo dy = dy(context);
            if (dy != null && dy.isConnected()) {
                return 1 == dy.getType();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    private static int n(Context context, int i) {
        ServiceState serviceState;
        int i2 = Build.VERSION.SDK_INT;
        if (!SystemUtil.b(context, com.kuaishou.weapon.p0.g.b)) {
            return i;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return i;
            }
            int subId = getSubId();
            if (subId == -1) {
                serviceState = telephonyManager.getServiceState();
            } else if (context.getApplicationInfo().targetSdkVersion < 29 || i2 < 29) {
                try {
                    serviceState = (ServiceState) ab.callMethod(telephonyManager, "getServiceStateForSubscriber", Integer.valueOf(subId));
                } catch (Throwable unused) {
                    serviceState = telephonyManager.getServiceState();
                }
            } else {
                serviceState = telephonyManager.getServiceState();
            }
            if (serviceState == null) {
                return i;
            }
            if (bd.VR()) {
                Integer num = (Integer) ab.a("com.huawei.android.telephony.ServiceStateEx", "getConfigRadioTechnology", serviceState);
                return num != null ? num.intValue() : i;
            }
            if (hR(serviceState.toString())) {
                return 20;
            }
            return i;
        } catch (Exception unused2) {
            return i;
        }
    }

    @WorkerThread
    private static boolean t(String str, int i) {
        try {
            return InetAddress.getByName(str).isReachable(3000);
        } catch (Throwable unused) {
            return false;
        }
    }
}
