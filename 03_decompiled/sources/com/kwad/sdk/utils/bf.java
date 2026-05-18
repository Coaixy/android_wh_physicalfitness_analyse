package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.app.AppPackageInfo;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.cf;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bf {
    public static String bpd = "";

    public static /* synthetic */ String A(Context context, boolean z) {
        return dZ(context);
    }

    public static com.kwad.sdk.k.a.b Ts() {
        return com.kwad.sdk.k.a.b.Ts();
    }

    public static com.kwad.sdk.k.a.f Tt() {
        return com.kwad.sdk.k.a.f.Tt();
    }

    private static String VY() {
        com.kwad.sdk.k.a.f Tt = com.kwad.sdk.k.a.f.Tt();
        int i = Tt != null ? Tt.blH : -1;
        return i >= 0 ? com.kwad.sdk.e.b.a(false, String.valueOf(i), 0) : !((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).FE() ? com.kwad.sdk.e.b.a(false, String.valueOf(i), 1) : com.kwad.sdk.e.b.a(false, String.valueOf(i), 2);
    }

    private static String VZ() {
        com.kwad.sdk.k.a.b Ts = com.kwad.sdk.k.a.b.Ts();
        return Ts != null ? com.kwad.sdk.e.b.a(false, Ts.toJson(), 0) : !((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).FG() ? com.kwad.sdk.e.b.a(false, "", 1) : com.kwad.sdk.e.b.a(false, "", 2);
    }

    private static String Wa() {
        return com.kwad.sdk.e.b.a(false, "1", 0);
    }

    private static String Wb() {
        return com.kwad.sdk.e.b.a(false, String.valueOf(getSdkVersion()), 0);
    }

    private static String Wc() {
        return com.kwad.sdk.e.b.a(false, String.valueOf(getAppId()), 0);
    }

    public static /* synthetic */ String cA(boolean z) {
        return cv(true);
    }

    public static /* synthetic */ String cB(boolean z) {
        return Wa();
    }

    public static /* synthetic */ String cC(boolean z) {
        return Wb();
    }

    public static /* synthetic */ String cD(boolean z) {
        return Wc();
    }

    private static String ct(boolean z) {
        String cE = bt.cE(z);
        if (!z) {
            return TextUtils.isEmpty(cE) ? "" : cE;
        }
        if (TextUtils.isEmpty(cE)) {
            return (be.useOaidDisable() || !t.Uz()) ? com.kwad.sdk.e.b.a(false, cE, 1) : com.kwad.sdk.e.b.a(false, cE, 5);
        }
        return com.kwad.sdk.e.b.a(be.useOaidDisable() && !TextUtils.isEmpty(be.getDevOaid()), cE, 0);
    }

    private static String cu(boolean z) {
        if (com.kwad.framework.a.a.oF.booleanValue() && !TextUtils.isEmpty(bu.getDeviceId())) {
            return bu.getDeviceId();
        }
        String deviceId = bt.getDeviceId();
        if (!z) {
            return TextUtils.isEmpty(deviceId) ? "" : deviceId;
        }
        if (TextUtils.isEmpty(deviceId)) {
            return (be.usePhoneStateDisable() || !t.Ux()) ? com.kwad.sdk.e.b.a(false, deviceId, 1) : com.kwad.sdk.e.b.a(false, deviceId, 5);
        }
        return com.kwad.sdk.e.b.a(be.usePhoneStateDisable() && !TextUtils.isEmpty(be.getDevAndroidId()), deviceId, 0);
    }

    private static String cv(boolean z) {
        String WP = bt.WP();
        return !z ? TextUtils.isEmpty(WP) ? "" : WP : !TextUtils.isEmpty(WP) ? com.kwad.sdk.e.b.a(be.useNetworkStateDisable(), WP, 0) : (be.useNetworkStateDisable() || ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(8L)) ? com.kwad.sdk.e.b.a(false, WP, 1) : com.kwad.sdk.e.b.a(false, WP, 2);
    }

    public static /* synthetic */ String cw(boolean z) {
        return ct(true);
    }

    public static /* synthetic */ String cx(boolean z) {
        return VY();
    }

    public static /* synthetic */ String cy(boolean z) {
        return VZ();
    }

    public static /* synthetic */ String cz(boolean z) {
        return cu(true);
    }

    public static String dN(Context context) {
        return j(context, false);
    }

    public static String dO(Context context) {
        return k(context, false);
    }

    public static String dP(Context context) {
        return l(context, false);
    }

    public static String dQ(Context context) {
        return m(context, false);
    }

    public static String dR(Context context) {
        return n(context, false);
    }

    public static String dS(Context context) {
        return o(context, false);
    }

    public static String dT(Context context) {
        return p(context, false);
    }

    public static int dU(Context context) {
        return bt.ew(context);
    }

    private static String dV(Context context) {
        int ew = bt.ew(context);
        return ew > 0 ? com.kwad.sdk.e.b.a(false, String.valueOf(ew), 0) : com.kwad.sdk.e.b.a(false, String.valueOf(ew), 3);
    }

    public static int dW(Context context) {
        return bt.ex(context);
    }

    private static String dX(Context context) {
        List<cf.a> o = o(context, 15);
        if (o != null && o.size() > 0) {
            return com.kwad.sdk.e.b.a(be.useNetworkStateDisable(), ac.Y(o), 0);
        }
        if (be.useNetworkStateDisable() || ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(32L)) {
            return com.kwad.sdk.e.b.a(false, "", 1);
        }
        return com.kwad.sdk.e.b.a(false, "", cf.eF(context) ? 1 : 3);
    }

    private static Map<String, AppPackageInfo> dY(Context context) {
        com.kwad.sdk.components.p pVar = (com.kwad.sdk.components.p) com.kwad.sdk.components.d.f(com.kwad.sdk.components.p.class);
        return (pVar == null || !t.UB()) ? new HashMap() : pVar.P(context);
    }

    private static String dZ(Context context) {
        com.kwad.sdk.core.c.b.LQ();
        if (!com.kwad.sdk.core.c.b.isAppOnForeground()) {
            return com.kwad.sdk.e.b.a(false, "", 5);
        }
        Map<String, AppPackageInfo> dY = dY(context);
        if (dY.size() > 0) {
            boolean z = be.readInstalledPackagesDisable() && be.getDevInstalledPackages() != null;
            com.kwad.sdk.components.p pVar = (com.kwad.sdk.components.p) com.kwad.sdk.components.d.f(com.kwad.sdk.components.p.class);
            if (pVar != null && t.UB()) {
                return com.kwad.sdk.e.b.a(z, pVar.c(dY), 0);
            }
        }
        if (be.readInstalledPackagesDisable() || !t.UB()) {
            return com.kwad.sdk.e.b.a(false, "", 1);
        }
        return com.kwad.sdk.e.b.a(false, "", bt.eD(context) ? 3 : 1);
    }

    public static com.kwad.sdk.utils.c.a df(Context context) {
        return z.df(context);
    }

    private static String ea(Context context) {
        com.kwad.sdk.utils.c.a df = z.df(context);
        if (df == null || df.brL == null) {
            if (be.readLocationDisable() || ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).al(64L)) {
                return com.kwad.sdk.e.b.a(false, "", 1);
            }
            return com.kwad.sdk.e.b.a(false, "", ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0 ? 3 : 1);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("latitude", String.valueOf(df.brL.getLatitude()));
        hashMap.put("longitude", String.valueOf(df.brL.getLongitude()));
        return com.kwad.sdk.e.b.a(be.readLocationDisable() && be.VW() != null, ac.parseMap2JSON(hashMap), 0);
    }

    @NonNull
    private static com.kwad.sdk.e.c eb(final Context context) {
        return new com.kwad.sdk.e.c() { // from class: com.kwad.sdk.utils.bf.1
            @Override // com.kwad.sdk.e.a
            public final String QE() {
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getAndroidID:" + bf.r(context, true));
                return bf.r(context, true);
            }

            @Override // com.kwad.sdk.e.a
            public final String QF() {
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getIMEI2:" + bf.t(context, true));
                return bf.t(context, true);
            }

            @Override // com.kwad.sdk.e.a
            public final String QG() {
                String u = bf.u(context, true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getIMEI2:" + u);
                return u;
            }

            @Override // com.kwad.sdk.e.a
            public final String QH() {
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getIMSI:" + bf.v(context, true));
                return bf.v(context, true);
            }

            @Override // com.kwad.sdk.e.a
            public final String QI() {
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getSimCardPhoneCount:" + bf.x(context, true));
                return bf.x(context, true);
            }

            @Override // com.kwad.sdk.e.a
            public final String QJ() {
                String cx = bf.cx(true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getSimCardActivePhoneCount:" + cx);
                return cx;
            }

            @Override // com.kwad.sdk.e.a
            public final String QK() {
                String cy = bf.cy(true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getBaseStationInfo:" + cy);
                return cy;
            }

            @Override // com.kwad.sdk.e.a
            public final String QL() {
                String y = bf.y(context, true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getWifiList:" + y);
                return y;
            }

            @Override // com.kwad.sdk.e.a
            public final String QM() {
                String A = bf.A(context, true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getAppList:" + A);
                return A;
            }

            @Override // com.kwad.sdk.e.a
            public final String QN() {
                String cB = bf.cB(true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getSdkType:" + cB);
                return cB;
            }

            @Override // com.kwad.sdk.e.a
            public final String getAppId() {
                String cD = bf.cD(true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getAppId:" + cD);
                return cD;
            }

            @Override // com.kwad.sdk.e.a
            public final String getDeviceId() {
                String cz = bf.cz(true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getDeviceId:" + cz);
                return cz;
            }

            @Override // com.kwad.sdk.e.a
            public final String getIMEI() {
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getIMEI:" + bf.q(context, true));
                return bf.q(context, true);
            }

            @Override // com.kwad.sdk.e.a
            public final String getIccId() {
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getIccId:" + bf.w(context, true));
                return bf.w(context, true);
            }

            @Override // com.kwad.sdk.e.a
            public final String getIp() {
                String cA = bf.cA(true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getIp:" + cA);
                return cA;
            }

            @Override // com.kwad.sdk.e.a
            public final String getLocation() {
                String z = bf.z(context, true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getLocation:" + z);
                return z;
            }

            @Override // com.kwad.sdk.e.a
            public final String getMac() {
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getMac:" + bf.s(context, true));
                return bf.s(context, true);
            }

            @Override // com.kwad.sdk.e.a
            public final String getOaid() {
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getOaid:" + bf.cw(true));
                return bf.cw(true);
            }

            @Override // com.kwad.sdk.e.a
            public final String getSdkVersion() {
                String cC = bf.cC(true);
                com.kwad.sdk.core.d.c.d("SDKPrivateSafetyDataUtil", "getSdkVersion:" + cC);
                return cC;
            }
        };
    }

    private static String getAppId() {
        return ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).getAppId();
    }

    public static String getDeviceId() {
        return cu(false);
    }

    public static String getOaid() {
        return ct(false);
    }

    private static String getSdkVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public static void init(Context context) {
        com.kwad.sdk.e.b.a(eb(context));
    }

    private static String j(Context context, boolean z) {
        String B = bt.B(context, z);
        if (!z) {
            return TextUtils.isEmpty(B) ? "" : B;
        }
        if (!TextUtils.isEmpty(B)) {
            return com.kwad.sdk.e.b.a(be.usePhoneStateDisable() && !TextUtils.isEmpty(be.getDevImei()), B, 0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return com.kwad.sdk.e.b.a(false, B, 4);
        }
        if (be.usePhoneStateDisable() || !t.UD()) {
            return com.kwad.sdk.e.b.a(false, B, 1);
        }
        return com.kwad.sdk.e.b.a(false, B, SystemUtil.en(context) ? 3 : 1);
    }

    private static String k(Context context, boolean z) {
        String dO = bt.dO(context);
        if (!z) {
            return TextUtils.isEmpty(dO) ? "" : dO;
        }
        if (TextUtils.isEmpty(dO)) {
            return (be.usePhoneStateDisable() || !t.Ux()) ? com.kwad.sdk.e.b.a(false, dO, 1) : com.kwad.sdk.e.b.a(false, dO, 5);
        }
        return com.kwad.sdk.e.b.a(be.usePhoneStateDisable() && !TextUtils.isEmpty(be.getDevAndroidId()), dO, 0);
    }

    private static String l(Context context, boolean z) {
        String eB = bt.eB(context);
        if (!z) {
            return TextUtils.isEmpty(eB) ? "" : eB;
        }
        if (!TextUtils.isEmpty(eB)) {
            return com.kwad.sdk.e.b.a(be.useMacAddressDisable() && !TextUtils.isEmpty(be.getDevMacAddress()), eB.toLowerCase(), 0);
        }
        if (be.useMacAddressDisable() || !t.Uy()) {
            return com.kwad.sdk.e.b.a(false, eB, 0);
        }
        return com.kwad.sdk.e.b.a(false, eB, aw.aA(context, com.kuaishou.weapon.p0.g.d) == 0 ? 3 : 1);
    }

    private static String m(Context context, boolean z) {
        String[] ev = bt.ev(context);
        String str = (ev == null || ev.length <= 0) ? null : ev[0];
        if (!z) {
            return TextUtils.isEmpty(str) ? "" : str;
        }
        if (!TextUtils.isEmpty(str)) {
            return com.kwad.sdk.e.b.a(be.usePhoneStateDisable() && !TextUtils.isEmpty(be.getDevImei()), str, 0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return com.kwad.sdk.e.b.a(false, str, 4);
        }
        if (be.usePhoneStateDisable() || !t.UD()) {
            return com.kwad.sdk.e.b.a(false, str, 1);
        }
        return com.kwad.sdk.e.b.a(false, str, SystemUtil.en(context) ? 3 : 1);
    }

    private static String n(Context context, boolean z) {
        String[] ev = bt.ev(context);
        String str = (ev == null || ev.length <= 1) ? null : ev[1];
        if (!z) {
            return TextUtils.isEmpty(str) ? "" : str;
        }
        if (!TextUtils.isEmpty(str)) {
            return com.kwad.sdk.e.b.a(be.usePhoneStateDisable() && !TextUtils.isEmpty(be.getDevImei()), str, 0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return com.kwad.sdk.e.b.a(false, str, 4);
        }
        if (be.usePhoneStateDisable() || !t.UD()) {
            return com.kwad.sdk.e.b.a(false, str, 1);
        }
        return com.kwad.sdk.e.b.a(false, str, SystemUtil.en(context) ? 3 : 1);
    }

    private static String o(Context context, boolean z) {
        String dS = bt.dS(context);
        if (!z) {
            return TextUtils.isEmpty(dS) ? "" : dS;
        }
        if (!TextUtils.isEmpty(dS)) {
            return com.kwad.sdk.e.b.a(be.usePhoneStateDisable(), dS, 0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return com.kwad.sdk.e.b.a(false, dS, 4);
        }
        if (be.usePhoneStateDisable() || !t.UE()) {
            return com.kwad.sdk.e.b.a(false, dS, 1);
        }
        return com.kwad.sdk.e.b.a(false, dS, SystemUtil.en(context) ? 3 : 1);
    }

    private static String p(Context context, boolean z) {
        String ey = bt.ey(context);
        if (!z) {
            return TextUtils.isEmpty(ey) ? "" : ey;
        }
        if (!TextUtils.isEmpty(ey)) {
            return com.kwad.sdk.e.b.a(be.usePhoneStateDisable(), ey, 0);
        }
        if (be.usePhoneStateDisable() || !t.UF()) {
            return com.kwad.sdk.e.b.a(false, ey, 1);
        }
        return com.kwad.sdk.e.b.a(false, ey, SystemUtil.en(context) ? 3 : 1);
    }

    public static /* synthetic */ String q(Context context, boolean z) {
        return j(context, true);
    }

    public static /* synthetic */ String r(Context context, boolean z) {
        return k(context, true);
    }

    public static /* synthetic */ String s(Context context, boolean z) {
        return l(context, true);
    }

    public static /* synthetic */ String t(Context context, boolean z) {
        return m(context, true);
    }

    public static /* synthetic */ String u(Context context, boolean z) {
        return n(context, true);
    }

    public static /* synthetic */ String v(Context context, boolean z) {
        return o(context, true);
    }

    public static /* synthetic */ String w(Context context, boolean z) {
        return p(context, true);
    }

    public static /* synthetic */ String x(Context context, boolean z) {
        return dV(context);
    }

    public static /* synthetic */ String y(Context context, boolean z) {
        return dX(context);
    }

    public static /* synthetic */ String z(Context context, boolean z) {
        return ea(context);
    }

    public static List<cf.a> o(Context context, int i) {
        return cf.o(context, 15);
    }
}
