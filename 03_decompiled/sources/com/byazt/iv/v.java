package com.byazt.iv;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 111, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {
    public static String ax() {
        return jf().getIP();
    }

    public static String dm() {
        return jf().getImei(null);
    }

    public static com.byazt.fz.l e() {
        return jf().getLocation();
    }

    public static String eb() {
        return jf().getMnc();
    }

    public static String ek() {
        return jf().getIpv6();
    }

    public static String f() {
        return jf().getUUId();
    }

    public static String g() {
        return jf().getRom();
    }

    public static String ix() {
        return jf().getDeviceModel();
    }

    public static String iy() {
        return jf().getAppLogDid();
    }

    public static com.byazt.fz.st jf() {
        return (com.byazt.fz.st) com.byazt.zx.l.st("device_info");
    }

    public static String k() {
        return jf().getMcc();
    }

    public static String l() {
        return jf().getLocalLanguage();
    }

    public static String lg() {
        return jf().getWifiMac(null);
    }

    public static String m() {
        return jf().getCompilingTime();
    }

    public static String mi() {
        return jf().getTotalSpace();
    }

    public static int q() {
        return jf().getTimeZoneInt();
    }

    public static String re() {
        return jf().getTotalMem();
    }

    public static String sl() {
        return jf().getMacAddress(null);
    }

    public static String st() {
        return jf().getAndroidId();
    }

    public static String t() {
        return jf().getWebViewUA();
    }

    public static String v() {
        return jf().getBuildSerial();
    }

    public static String eb(com.byazt.ixa.st stVar) {
        return jf().getImsi(Boolean.valueOf(stVar.st()));
    }

    public static String[] ix(boolean z) {
        return jf().getNewIpAddrs(z);
    }

    public static String k(com.byazt.ixa.st stVar) {
        return jf().getSSID(Boolean.valueOf((stVar.ix() && stVar.l()) ? false : true));
    }

    public static String l(com.byazt.ixa.st stVar) {
        return jf().getMacAddress(Boolean.valueOf(stVar.ix()));
    }

    public static int st(boolean z) {
        return jf().getDeviceType(z);
    }

    public static String ix(com.byazt.ixa.st stVar) {
        return jf().getImei(Boolean.valueOf(stVar.st()));
    }

    public static String l(boolean z) {
        return jf().getOAID(z);
    }

    public static String st(com.byazt.ixa.st stVar) {
        return jf().getWifiMac(Boolean.valueOf((stVar.ix() && stVar.l()) ? false : true));
    }

    public static List<ResolveInfo> st(Intent intent, int i) {
        return com.byazt.hv.jf.getContext().getPackageManager().queryIntentActivities(intent, i);
    }
}
