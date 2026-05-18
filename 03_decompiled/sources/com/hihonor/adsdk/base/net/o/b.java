package com.hihonor.adsdk.base.net.o;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.g.j.d.c0;
import com.hihonor.adsdk.base.mediation.adn.AdnConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    private static final String hnadsb = "AdLoadMonitor";
    public static final int hnadsc = 0;
    public static final int hnadsd = 1;
    public static final int hnadse = 2;
    public static final int hnadsf = 3;
    public static final int hnadsg = 4;
    public static final int hnadsh = 5;
    public static final int hnadsi = 6;
    public static final int hnadsj = 7;
    public static final int hnadsk = 8;
    public static final int hnadsl = 9;
    public static final int hnadsm = 10;
    public static final int hnadsn = 11;
    public static final int hnadso = 12;
    public static final int hnadsp = 13;
    public static final int hnadsq = 14;
    public static final int hnadsr = 15;
    public static final int hnadss = 16;
    public static final int hnadst = 17;
    public static final int hnadsu = 18;
    public static final int hnadsv = 19;
    public static final int hnadsw = 20;
    public static final int hnadsx = 21;
    private final Map<String, com.hihonor.adsdk.base.net.o.a> hnadsa;

    /* renamed from: com.hihonor.adsdk.base.net.o.b$b, reason: collision with other inner class name */
    public static class C0472b {
        static final b hnadsa = new b();
    }

    public static b hnadsa() {
        return C0472b.hnadsa;
    }

    public void hnadsb(@NonNull String str) {
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsb, (Object) ("removeCostTime clientReqId: " + str));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.hnadsa.remove(str);
    }

    private b() {
        this.hnadsa = new ConcurrentHashMap();
    }

    public void hnadsa(@NonNull String str, int i) {
        if (TextUtils.isEmpty(str)) {
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.hihonor.adsdk.base.net.o.a aVar = this.hnadsa.get(str);
        switch (i) {
            case 0:
                if (aVar == null) {
                    aVar = new com.hihonor.adsdk.base.net.o.a();
                    this.hnadsa.put(str, aVar);
                }
                com.hihonor.adsdk.common.b.b.hnadsa(hnadsb, (Object) ("createCostTime clientReqId: " + str));
                aVar.hnadsj(elapsedRealtime);
                break;
            case 1:
                if (aVar != null) {
                    aVar.hnadsi(elapsedRealtime);
                    break;
                }
                break;
            case 2:
                if (aVar != null) {
                    aVar.hnadsb(elapsedRealtime);
                    break;
                }
                break;
            case 3:
                if (aVar != null) {
                    aVar.hnadsa(elapsedRealtime);
                    break;
                }
                break;
            case 4:
                if (aVar != null) {
                    aVar.hnadsf(elapsedRealtime);
                    break;
                }
                break;
            case 5:
                if (aVar != null) {
                    aVar.hnadse(elapsedRealtime);
                    break;
                }
                break;
            case 6:
                if (aVar != null) {
                    aVar.hnadsr(elapsedRealtime);
                    break;
                }
                break;
            case 7:
                if (aVar != null) {
                    aVar.hnadsq(elapsedRealtime);
                    break;
                }
                break;
            case 8:
                if (aVar != null) {
                    aVar.hnadsp(elapsedRealtime);
                    break;
                }
                break;
            case 9:
                if (aVar != null) {
                    aVar.hnadso(elapsedRealtime);
                    break;
                }
                break;
            case 10:
                if (aVar != null) {
                    aVar.hnadsv(elapsedRealtime);
                    break;
                }
                break;
            case 11:
                if (aVar != null) {
                    aVar.hnadsu(elapsedRealtime);
                    break;
                }
                break;
            case 12:
                if (aVar != null) {
                    aVar.hnadst(elapsedRealtime);
                    break;
                }
                break;
            case 13:
                if (aVar != null) {
                    aVar.hnadss(elapsedRealtime);
                    break;
                }
                break;
            case 14:
                if (aVar != null) {
                    aVar.hnadsl(elapsedRealtime);
                    break;
                }
                break;
            case 15:
                if (aVar != null) {
                    aVar.hnadsk(elapsedRealtime);
                    break;
                }
                break;
            case 16:
                if (aVar != null) {
                    aVar.hnadsn(elapsedRealtime);
                    break;
                }
                break;
            case 17:
                if (aVar != null) {
                    aVar.hnadsm(elapsedRealtime);
                    break;
                }
                break;
            case 18:
                if (aVar != null) {
                    aVar.hnadsh(elapsedRealtime);
                    break;
                }
                break;
            case 19:
                if (aVar != null) {
                    aVar.hnadsg(elapsedRealtime);
                    break;
                }
                break;
            case 20:
                if (aVar != null) {
                    aVar.hnadsc(elapsedRealtime);
                    break;
                }
                break;
            case 21:
                if (aVar != null) {
                    aVar.hnadsd(elapsedRealtime);
                    break;
                }
                break;
        }
    }

    public void hnadsb(String str, String str2, String str3, int i, int i2, int i3) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "reportForMediation enter.clientReqId: " + str2, new Object[0]);
        com.hihonor.adsdk.base.net.o.a hnadsa = hnadsa().hnadsa(str2);
        if (hnadsa == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "requestCostTime is null.", new Object[0]);
        } else {
            new c0(str, com.hihonor.adsdk.base.g.j.g.b.hnadsa(str2, str3, i, i2, "-1", AdnConfig.a.hnadsd), hnadsa.h(), hnadsa.hnadsp() - hnadsa.hnadso(), hnadsa.hnadsf(), hnadsa.hnadsr(), hnadsa.g(), hnadsa.hnadsh(), hnadsa.hnadsx(), hnadsa.hnadsu(), hnadsa.d(), hnadsa.a(), hnadsa.hnadsk(), hnadsa.hnadsc()).hnadsa(com.hihonor.adsdk.base.g.j.e.a.hnadsd, String.valueOf(i3)).hnadse();
        }
    }

    @Nullable
    public com.hihonor.adsdk.base.net.o.a hnadsa(@NonNull String str) {
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsb, (Object) ("getCostTime clientReqId: " + str));
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.hnadsa.get(str);
    }

    public void hnadsa(String str, String str2, String str3, int i, int i2, int i3) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "report enter.clientReqId: " + str2, new Object[0]);
        com.hihonor.adsdk.base.net.o.a hnadsa = hnadsa().hnadsa(str2);
        if (hnadsa == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "requestCostTime is null.", new Object[0]);
        } else {
            new c0(str, com.hihonor.adsdk.base.g.j.g.b.hnadsa(str2, str3, i, i2, "1000", AdnConfig.a.hnadsa), hnadsa.h(), hnadsa.hnadsg(), hnadsa.hnadsf(), hnadsa.hnadsr(), hnadsa.g(), hnadsa.hnadsh(), hnadsa.hnadsx(), hnadsa.hnadsu(), hnadsa.d(), hnadsa.a(), hnadsa.hnadsk(), hnadsa.hnadsc()).hnadsa(com.hihonor.adsdk.base.g.j.e.a.hnadsd, String.valueOf(i3)).hnadse();
        }
    }
}
