package com.byazt.eex;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.byazt.mjm.m;
import com.byazt.tcp.eb;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

@com.byazt.od.st(st = {0, 1, 831, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    private static synchronized void ix() {
        synchronized (st.class) {
            if (com.byazt.cm.ix.getContext() == null) {
                return;
            }
            com.byazt.jyd.l.st().eb();
        }
    }

    private static boolean k(String str, String str2) {
        if (str == null || str2 == null || str.length() == 0 || str2.length() == 0 || str.length() > str2.length()) {
            return false;
        }
        if (str.startsWith("v") || str.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            str = str.substring(1);
        }
        if (str2.startsWith("v") || str2.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            str2 = str2.substring(1);
        }
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        for (int i = 0; i < split.length; i++) {
            if (split[i].length() == split[i].length() && split[i].compareTo(split2[i]) != 0) {
                return false;
            }
        }
        return true;
    }

    private static int l(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (TextUtils.isEmpty(str2)) {
            return 1;
        }
        if (str.startsWith("v") || str.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            str = str.substring(1);
        }
        if (str2.startsWith("v") || str2.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            str2 = str2.substring(1);
        }
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        int min = Math.min(split.length, split2.length);
        for (int i = 0; i < min; i++) {
            if (split[i].length() != split2[i].length()) {
                return split[i].length() > split2[i].length() ? 1 : -1;
            }
            int compareTo = split[i].compareTo(split2[i]);
            if (compareTo != 0) {
                return compareTo;
            }
        }
        if (split.length == split2.length) {
            return 0;
        }
        return split.length > split2.length ? 1 : -1;
    }

    public static void st() {
        try {
            if (com.byazt.orw.ix.ix() && m.st()) {
                ix();
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals("baidu") || str.equals(MediationConstant.ADN_ADMOB) || str.equals(MediationConstant.ADN_PANGLE)) {
            return true;
        }
        switch (str) {
            case "sigmob":
                if (l(str2, "4.25.2") != 0) {
                    com.byazt.orw.ix.k("TTMediationSDK_InitChecker", "sigmob版本不符合, 要求版本等于4.25.2，当前是" + str2);
                    break;
                } else {
                    com.byazt.orw.ix.st("TTMediationSDK_InitChecker", "sigmob版本正常, 要求版本等于4.25.2，当前是" + str2);
                    return true;
                }
            case "xiaomi":
                if (l(str2, "5.3.3.7") != 0) {
                    com.byazt.orw.ix.k("TTMediationSDK_InitChecker", "xiaomi版本不符合, 要求版本等于5.3.3.7，当前是" + str2);
                    break;
                } else {
                    com.byazt.orw.ix.st("TTMediationSDK_InitChecker", "xiaomi版本正常, 要求版本等于5.3.3.7，当前是" + str2);
                    return true;
                }
            case "ks":
                if (l(str2, "4.11.20.1") != 0) {
                    com.byazt.orw.ix.k("TTMediationSDK_InitChecker", "快手版本不符合, 要求版本等于4.11.20.1，当前是" + str2);
                    break;
                } else {
                    com.byazt.orw.ix.st("TTMediationSDK_InitChecker", "快手版本正常, 要求版本等于4.11.20.1，当前是" + str2);
                    return true;
                }
            case "gdt":
                if (l(str2, "4.662.1532") != 0) {
                    com.byazt.orw.ix.k("TTMediationSDK_InitChecker", "gdt版本不符合，要求等于4.662.1532，当前是" + str2);
                    break;
                } else {
                    com.byazt.orw.ix.st("TTMediationSDK_InitChecker", "gdt版本正常，要求等于4.662.1532，当前是" + str2);
                    return true;
                }
        }
        return false;
    }

    public static boolean ix(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(MediationConstant.ADN_PANGLE)) {
            return true;
        }
        switch (str) {
            case "sigmob":
                if (k("4.25.2", str2)) {
                    st("sigmobAdapter", "4.25.2", str2);
                    return true;
                }
                ix("sigmobAdapter", "4.25.2", str2);
                break;
            case "xiaomi":
                if (k("5.3.3.7", str2)) {
                    st("xiaomiAdapter", "5.3.3.7", str2);
                    return true;
                }
                ix("xiaomiAdapter", "5.3.3.7", str2);
                break;
            case "ks":
                if (eb.l(MediationConstant.ADN_KS) == null) {
                    if (k("4.11.20.1", str2)) {
                        st("ksAdapter", "4.11.20.1", str2);
                        return true;
                    }
                    ix("ksAdapter", "4.11.20.1", str2);
                    break;
                }
                break;
            case "gdt":
                if (eb.l(MediationConstant.ADN_GDT) == null) {
                    if (k("4.662.1532", str2)) {
                        st("gdtAdapter", "4.662.1532", str2);
                        return true;
                    }
                    ix("gdtAdapter", "4.662.1532", str2);
                    break;
                }
                break;
            case "admob":
                if (k("17.2.0", str2)) {
                    st("admobAdapter", "17.2.0", str2);
                    return true;
                }
                ix("admobAdapter", "17.2.0", str2);
                break;
            case "baidu":
                if (k("9.423", str2)) {
                    st("baiduAdapter", "9.423", str2);
                    return true;
                }
                ix("baiduAdapter", "9.423", str2);
                break;
        }
        return false;
    }

    private static void st(String str, String str2, String str3) {
        com.byazt.orw.ix.st("TTMediationSDK_InitChecker", str + "接入版本正常, 要求版为：" + str2 + "，当前版本为：" + str3);
    }

    private static void ix(String str, String str2, String str3) {
        com.byazt.orw.ix.k("TTMediationSDK_InitChecker", str + "接入版本不符合, 要求版为：" + str2 + ".x，当前版本为：" + str3);
    }
}
