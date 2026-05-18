package com.byazt.iv;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.SparseArray;
import com.umeng.analytics.pro.bm;
import java.text.DecimalFormat;
import java.util.Formatter;
import java.util.Locale;
import java.util.TimeZone;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 111, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m implements com.byazt.fz.st, Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return getAndroidId();
            case 2:
            case 6:
            case 19:
            case 22:
            case 23:
            case 24:
            case 27:
            case 28:
            default:
                return null;
            case 3:
                return Integer.valueOf(getConnType());
            case 4:
                return getDeviceModel();
            case 5:
                return getDeviceName();
            case 7:
                return getLanguage();
            case 8:
                return getLocalLanguage();
            case 9:
                return getMcc();
            case 10:
                return getMnc();
            case 11:
                return Integer.valueOf(getOs());
            case 12:
                return getOsVersion();
            case 13:
                return getTimeZone();
            case 14:
                return getTotalMem();
            case 15:
                return getTotalSpace();
            case 16:
                return getVendor();
            case 17:
                return getBoot();
            case 18:
                return getCarrierName();
            case 20:
                return getIP();
            case 21:
                return getUUId();
            case 25:
                return getCompilingTime();
            case 26:
                return getBuildSerial();
            case 29:
                return getUserAgent();
            case 30:
                return getRom();
            case 31:
                return Integer.valueOf(getTimeZoneInt());
            case 32:
                return getDisplayDensity();
            case 33:
                return Integer.valueOf(getDeviceType(((Boolean) sparseArray.get(1)).booleanValue()));
            case 34:
                return getWebViewUA();
            case 35:
                return getNewIpAddrs(((Boolean) sparseArray.get(1)).booleanValue());
            case 36:
                return getWifiMac((Boolean) sparseArray.get(1));
            case 37:
                com.byazt.fz.l location = getLocation();
                return location != null ? new com.byazt.fz.k(location) : location;
            case 38:
                return getImei((Boolean) sparseArray.get(1));
            case 39:
                return getMacAddress((Boolean) sparseArray.get(1));
            case 40:
                return getSSID((Boolean) sparseArray.get(1));
            case 41:
                return getImsi((Boolean) sparseArray.get(1));
            case 42:
                return getOAID(((Boolean) sparseArray.get(1)).booleanValue());
            case 43:
                return getAppLogDid();
            case 44:
                return getIpv6();
        }
    }

    @Override // com.byazt.fz.st
    public String getAndroidId() {
        return com.byazt.hv.f.re();
    }

    @Override // com.byazt.fz.st
    public String getAppLogDid() {
        return com.byazt.hv.re.st().l();
    }

    @Override // com.byazt.fz.st
    public String getBoot() {
        String str;
        double currentTimeMillis = (System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000.0d;
        try {
            str = new Formatter().format("%.6f", Double.valueOf(currentTimeMillis)).toString();
        } catch (Exception unused) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return new DecimalFormat("#0.000000").format(currentTimeMillis);
        } catch (Exception unused2) {
            return str;
        }
    }

    @Override // com.byazt.fz.st
    public String getBuildSerial() {
        return com.byazt.hv.f.dm();
    }

    @Override // com.byazt.fz.st
    public String getCarrierName() {
        return com.byazt.hv.f.iy();
    }

    @Override // com.byazt.fz.st
    public String getCompilingTime() {
        return com.byazt.hv.f.k();
    }

    @Override // com.byazt.fz.st
    public int getConnType() {
        return com.byazt.hd.e.l(com.byazt.hv.jf.getContext());
    }

    @Override // com.byazt.fz.st
    public String getDeviceModel() {
        return com.byazt.hv.f.f();
    }

    @Override // com.byazt.fz.st
    public String getDeviceName() {
        Context context = com.byazt.hv.jf.getContext();
        return context == null ? "" : Settings.Global.getString(context.getContentResolver(), bm.J);
    }

    @Override // com.byazt.fz.st
    public int getDeviceType(boolean z) {
        return sl.st(com.byazt.hv.jf.getContext(), z);
    }

    @Override // com.byazt.fz.st
    public String getDisplayDensity() {
        return com.byazt.vl.st.st(tp.dm(com.byazt.hv.jf.getContext()));
    }

    @Override // com.byazt.fz.st
    public String getIP() {
        return q.l();
    }

    @Override // com.byazt.fz.st
    public String getImei(Boolean bool) {
        return com.byazt.hv.f.st(bool);
    }

    @Override // com.byazt.fz.st
    public String getImsi(Boolean bool) {
        return com.byazt.hv.f.ix(bool);
    }

    @Override // com.byazt.fz.st
    public String getIpv6() {
        return q.k();
    }

    @Override // com.byazt.fz.st
    public String getLanguage() {
        return Locale.getDefault().getLanguage();
    }

    @Override // com.byazt.fz.st
    public String getLocalLanguage() {
        return sl.re();
    }

    @Override // com.byazt.fz.st
    public com.byazt.fz.l getLocation() {
        return k.st(com.byazt.hv.jf.getContext());
    }

    @Override // com.byazt.fz.st
    public String getMacAddress(Boolean bool) {
        return com.byazt.hv.f.eb(bool);
    }

    @Override // com.byazt.fz.st
    public String getMcc() {
        return com.byazt.hv.f.t();
    }

    @Override // com.byazt.fz.st
    public String getMnc() {
        return com.byazt.hv.f.ek();
    }

    @Override // com.byazt.fz.st
    public String[] getNewIpAddrs(boolean z) {
        return q.ix(z);
    }

    @Override // com.byazt.fz.st
    public String getOAID(boolean z) {
        return c.st(z);
    }

    @Override // com.byazt.fz.st
    public int getOs() {
        return 1;
    }

    @Override // com.byazt.fz.st
    public String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    @Override // com.byazt.fz.st
    public String getRom() {
        return com.byazt.vl.st.v();
    }

    @Override // com.byazt.fz.st
    public String getSSID(Boolean bool) {
        return com.byazt.hv.f.l(bool);
    }

    @Override // com.byazt.fz.st
    public String getTimeZone() {
        try {
            return TimeZone.getDefault().getDisplayName(false, 0);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return "";
        }
    }

    @Override // com.byazt.fz.st
    public int getTimeZoneInt() {
        return com.byazt.vl.st.sl();
    }

    @Override // com.byazt.fz.st
    public String getTotalMem() {
        return String.valueOf(Long.parseLong(uh.t()) * 1024);
    }

    @Override // com.byazt.fz.st
    public String getTotalSpace() {
        return String.valueOf(uh.f());
    }

    @Override // com.byazt.fz.st
    public String getUUId() {
        return com.byazt.eb.st.l();
    }

    @Override // com.byazt.fz.st
    public String getUserAgent() {
        return uh.re();
    }

    @Override // com.byazt.fz.st
    public String getVendor() {
        return Build.MANUFACTURER;
    }

    @Override // com.byazt.fz.st
    public String getWebViewUA() {
        return uh.mi();
    }

    @Override // com.byazt.fz.st
    public String getWifiMac(Boolean bool) {
        return com.byazt.hv.f.k(bool);
    }
}
