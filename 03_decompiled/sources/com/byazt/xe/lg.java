package com.byazt.xe;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.byazt.yz.ix;
import com.efs.sdk.base.core.util.NetworkUtil;

@com.byazt.od.st(st = {0, 1, 292, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class lg {

    @com.byazt.od.st(st = {0, 1, 292, 203})
    /* renamed from: com.byazt.xe.lg$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[ix.EnumC0325ix.values().length];
            st = iArr;
            try {
                iArr[ix.EnumC0325ix.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[ix.EnumC0325ix.MOBILE_2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[ix.EnumC0325ix.MOBILE_3G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                st[ix.EnumC0325ix.MOBILE_4G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                st[ix.EnumC0325ix.MOBILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static boolean ix(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                if (activeNetworkInfo.isAvailable()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private static ix.EnumC0325ix l(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return ix.EnumC0325ix.NONE;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return ix.EnumC0325ix.WIFI;
                }
                if (type != 0) {
                    return ix.EnumC0325ix.MOBILE;
                }
                switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return ix.EnumC0325ix.MOBILE_3G;
                    case 4:
                    case 7:
                    case 11:
                    default:
                        return ix.EnumC0325ix.MOBILE;
                    case 13:
                        return ix.EnumC0325ix.MOBILE_4G;
                }
            }
            return ix.EnumC0325ix.NONE;
        } catch (Throwable unused) {
            return ix.EnumC0325ix.MOBILE;
        }
    }

    public static String st(Context context) {
        return st(l(context));
    }

    public static String st(ix.EnumC0325ix enumC0325ix) {
        try {
            int i = AnonymousClass1.st[enumC0325ix.ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "" : "mobile" : NetworkUtil.NETWORK_CLASS_4G : NetworkUtil.NETWORK_CLASS_3G : NetworkUtil.NETWORK_CLASS_2G : NetworkUtil.NETWORK_TYPE_WIFI;
        } catch (Exception unused) {
            return "";
        }
    }
}
