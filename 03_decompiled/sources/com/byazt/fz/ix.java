package com.byazt.fz;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 662, 13})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements st {
    public Function st;

    public ix(Function function) {
        this.st = function;
    }

    @Override // com.byazt.fz.st
    public String getAndroidId() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getAppLogDid() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 43);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getBoot() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getBuildSerial() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getCarrierName() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getCompilingTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public int getConnType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.fz.st
    public String getDeviceModel() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getDeviceName() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public int getDeviceType(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 33);
        sparseArray.put(1, Boolean.valueOf(z));
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.fz.st
    public String getDisplayDensity() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 32);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getIP() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getImei(Boolean bool) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 38);
        sparseArray.put(1, bool);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getImsi(Boolean bool) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 41);
        sparseArray.put(1, bool);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getIpv6() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 44);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getLanguage() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getLocalLanguage() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return (String) this.st.apply(sparseArray);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.fz.st
    public l getLocation() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 37);
        ?? apply = this.st.apply(sparseArray);
        k kVar = apply;
        if (apply != 0) {
            kVar = new k((Function) apply);
        }
        return kVar;
    }

    @Override // com.byazt.fz.st
    public String getMacAddress(Boolean bool) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 39);
        sparseArray.put(1, bool);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getMcc() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getMnc() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String[] getNewIpAddrs(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 35);
        sparseArray.put(1, Boolean.valueOf(z));
        return (String[]) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getOAID(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 42);
        sparseArray.put(1, Boolean.valueOf(z));
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public int getOs() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.fz.st
    public String getOsVersion() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getRom() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 30);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getSSID(Boolean bool) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 40);
        sparseArray.put(1, bool);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getTimeZone() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public int getTimeZoneInt() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 31);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.fz.st
    public String getTotalMem() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getTotalSpace() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getUUId() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getUserAgent() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 29);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getVendor() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getWebViewUA() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 34);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.fz.st
    public String getWifiMac(Boolean bool) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 36);
        sparseArray.put(1, bool);
        return (String) this.st.apply(sparseArray);
    }
}
