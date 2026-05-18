package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.alipay.sdk.util.f;
import com.amap.api.services.core.AMapException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class kx {

    /* renamed from: a, reason: collision with root package name */
    static pj f2836a;

    public static void a(Context context, String str, long j, boolean z) {
        try {
            String a2 = a(str, j, z);
            if (a2 != null && a2.length() > 0) {
                if (f2836a == null) {
                    f2836a = new pj(context, "sea", "9.7.2", "O002");
                }
                f2836a.a(a2);
                pk.a(f2836a, context);
            }
        } catch (Throwable th) {
            jo.a(th, "StatisticsUtil", "recordResponseAction");
        }
    }

    private static String a(String str, long j, boolean z) {
        try {
            return "{\"RequestPath\":\"" + str + "\",\"ResponseTime\":" + j + ",\"Success\":" + z + f.d;
        } catch (Throwable th) {
            jo.a(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }

    public static void a(String str, String str2, AMapException aMapException) {
        if (str != null) {
            String errorType = aMapException.getErrorType();
            String a2 = a(aMapException);
            if (a2 == null || a2.length() <= 0) {
                return;
            }
            nv.a(jn.a(true), str, errorType, str2, a2);
        }
    }

    private static String a(AMapException aMapException) {
        if (aMapException == null) {
            return null;
        }
        if (aMapException.getErrorLevel() == 0) {
            int errorCode = aMapException.getErrorCode();
            if (errorCode == 0) {
                return "4";
            }
            int pow = (int) Math.pow(10.0d, Math.floor(Math.log10(errorCode)));
            return String.valueOf((errorCode % pow) + (pow * 4));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(aMapException.getErrorCode());
        return sb.toString();
    }

    public static void a(Context context, String str, boolean z) {
        try {
            String a2 = a(str, z);
            if (a2 != null && a2.length() > 0) {
                pj pjVar = new pj(context, "sea", "9.7.2", "O006");
                pjVar.a(a2);
                pk.a(pjVar, context);
            }
        } catch (Throwable th) {
            jo.a(th, "StatisticsUtil", "recordResponseAction");
        }
    }

    private static String a(String str, boolean z) {
        try {
            String str2 = "";
            int indexOf = str.indexOf("?");
            int length = str.length();
            if (indexOf > 0) {
                String substring = str.substring(0, indexOf);
                int i = indexOf + 1;
                if (i < length) {
                    str2 = str.substring(i);
                }
                str = substring;
            }
            return "{\"RequestPath\":\"" + str + "\",\"RequestParm\":\"" + str2 + "\",\"IsCacheRequest\":" + z + f.d;
        } catch (Throwable th) {
            jo.a(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }
}
