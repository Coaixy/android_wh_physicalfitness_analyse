package com.byazt.ys;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 999, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class x {
    public static final AtomicInteger st = new AtomicInteger(0);

    public static String ab() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getUserAgent() : "";
    }

    public static String ax() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getOsVersion() : "";
    }

    public static String c() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getSSID(null) : "";
    }

    public static String dm() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getDeviceName() : "";
    }

    public static String dw() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getWifiMac(null) : "";
    }

    public static String e() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getTotalSpace() : "";
    }

    public static int eb() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        int i = 0;
        if (com.byazt.cm.st.v().jf().l() && stVar != null) {
            i = stVar.getConnType();
        }
        return st(i);
    }

    public static String ek() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getTotalMem() : "";
    }

    public static String f() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getTimeZone() : "";
    }

    public static String g() {
        com.byazt.fz.st stVar;
        return (vr() && (stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info")) != null) ? stVar.getCarrierName() : "";
    }

    public static String gi() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getBuildSerial() : "";
    }

    public static String i() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getIP() : "";
    }

    public static String ix() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getOAID(false) : "";
    }

    public static String iy() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getVendor() : "";
    }

    public static String jf() {
        AtomicInteger atomicInteger = st;
        if (atomicInteger.intValue() > 5) {
            return null;
        }
        atomicInteger.incrementAndGet();
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        if (stVar != null) {
            return stVar.getImei(null);
        }
        return null;
    }

    public static String k() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getAndroidId() : "";
    }

    public static String l() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getCompilingTime() : "";
    }

    public static String lg() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getLanguage() : "";
    }

    public static String m() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getLocalLanguage() : "";
    }

    public static String mi() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getDeviceModel() : "";
    }

    public static int mp() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        if (stVar != null) {
            return stVar.getTimeZoneInt();
        }
        return 0;
    }

    public static String p() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getUUId() : "";
    }

    public static String q() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getBoot() : "";
    }

    public static String qj() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getMacAddress(null) : "";
    }

    public static String re() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        int i = 0;
        if (com.byazt.cm.st.v().jf().l() && stVar != null) {
            i = stVar.getConnType();
        }
        return ix(i);
    }

    public static String sl() {
        com.byazt.fz.st stVar;
        return (vr() && (stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info")) != null) ? stVar.getMnc() : "";
    }

    private static int st(int i) {
        if (i == 0) {
            return 0;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                if (i == 4) {
                    return 1;
                }
                if (i == 5) {
                    return 4;
                }
                if (i != 6) {
                    return i;
                }
                return 5;
            }
        }
        return i2;
    }

    public static int t() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        if (stVar != null) {
            return stVar.getOs();
        }
        return 0;
    }

    public static String v() {
        com.byazt.fz.st stVar;
        return (vr() && (stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info")) != null) ? stVar.getMcc() : "";
    }

    private static boolean vr() {
        return com.byazt.cm.st.v().jf().l() && k(com.byazt.cm.ix.getContext());
    }

    public static String wy() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getRom() : "";
    }

    public static String x() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getImsi(null) : "";
    }

    public static String y() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getDisplayDensity() : "";
    }

    public static int z() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        if (stVar != null) {
            return stVar.getDeviceType(false);
        }
        return 1;
    }

    public static String st() {
        com.byazt.fz.st stVar = (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
        return stVar != null ? stVar.getAppLogDid() : "";
    }

    private static String ix(int i) {
        if (i == 0) {
            return "unknown";
        }
        if (i == 2) {
            return NetworkUtil.NETWORK_CLASS_2G;
        }
        if (i == 3) {
            return NetworkUtil.NETWORK_CLASS_3G;
        }
        if (i == 4) {
            return NetworkUtil.NETWORK_TYPE_WIFI;
        }
        if (i == 5) {
            return NetworkUtil.NETWORK_CLASS_4G;
        }
        if (i != 6) {
            return "mobile";
        }
        return NetworkUtil.NETWORK_CLASS_5G;
    }

    private static boolean k(Context context) {
        return com.byazt.rs.l.st(context, "android.permission.READ_PHONE_STATE") == 0;
    }

    public static boolean l(Context context) {
        return com.byazt.hd.e.l(context) == 2;
    }

    public static boolean st(Context context) {
        NetworkInfo[] allNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (allNetworkInfo = connectivityManager.getAllNetworkInfo()) != null) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo.getState() == NetworkInfo.State.CONNECTED || networkInfo.getState() == NetworkInfo.State.CONNECTING) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean ix(Context context) {
        return com.byazt.hd.e.l(context) == 3;
    }
}
