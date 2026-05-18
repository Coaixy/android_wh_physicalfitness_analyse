package com.hihonor.adsdk.common.f;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.huawei.openalliance.ad.constant.as;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class o {
    private static final String hnadsa = "NetWorkUtil";
    public static final int hnadsb = 0;
    public static final int hnadsc = 1;
    public static final int hnadsd = 2;
    public static final int hnadse = 4;
    public static final int hnadsf = 5;
    public static final int hnadsg = 6;
    public static final int hnadsh = 7;
    public static String hnadsi = "China Mobile";
    public static String hnadsj = "China Telecom";
    public static String hnadsk = "China Unicom";
    public static String hnadsl = "Unknown";

    private o() {
    }

    private static NetworkInfo hnadsa(Context context) {
        try {
            return ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getActiveNetworkInfo, Exception: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int hnadsb(android.content.Context r4) {
        /*
            android.net.NetworkInfo r4 = hnadsa(r4)
            r0 = 0
            if (r4 == 0) goto L86
            boolean r1 = r4.isAvailable()
            if (r1 == 0) goto L86
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "getNetworkType type: "
            r1.append(r2)
            int r2 = r4.getType()
            r1.append(r2)
            java.lang.String r2 = ", subtype: "
            r1.append(r2)
            int r2 = r4.getSubtype()
            r1.append(r2)
            java.lang.String r2 = ", SubtypeName: "
            r1.append(r2)
            java.lang.String r2 = r4.getSubtypeName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r3 = "NetWorkUtil"
            com.hihonor.adsdk.common.b.b.hnadsc(r3, r1, r2)
            int r1 = r4.getType()
            r2 = 1
            if (r1 != r2) goto L4a
            r0 = 2
            goto L86
        L4a:
            int r1 = r4.getType()
            if (r1 != 0) goto L7c
            int r1 = r4.getSubtype()
            switch(r1) {
                case 1: goto L7a;
                case 2: goto L7a;
                case 3: goto L78;
                case 4: goto L7a;
                case 5: goto L78;
                case 6: goto L78;
                case 7: goto L7a;
                case 8: goto L78;
                case 9: goto L78;
                case 10: goto L78;
                case 11: goto L7a;
                case 12: goto L78;
                case 13: goto L76;
                case 14: goto L78;
                case 15: goto L78;
                case 16: goto L7a;
                case 17: goto L78;
                case 18: goto L76;
                case 19: goto L57;
                case 20: goto L74;
                default: goto L57;
            }
        L57:
            java.lang.String r4 = r4.getSubtypeName()
            java.lang.String r1 = "TD-SCDMA"
            boolean r1 = r1.equalsIgnoreCase(r4)
            if (r1 != 0) goto L78
            java.lang.String r1 = "WCDMA"
            boolean r1 = r1.equalsIgnoreCase(r4)
            if (r1 != 0) goto L78
            java.lang.String r1 = "CDMA2000"
            boolean r4 = r1.equalsIgnoreCase(r4)
            if (r4 == 0) goto L86
            goto L78
        L74:
            r0 = 7
            goto L86
        L76:
            r0 = 6
            goto L86
        L78:
            r0 = 5
            goto L86
        L7a:
            r0 = 4
            goto L86
        L7c:
            int r4 = r4.getType()
            r1 = 9
            if (r4 != r1) goto L86
            r0 = r2
        L86:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.adsdk.common.f.o.hnadsb(android.content.Context):int");
    }

    public static String hnadsc(Context context) {
        try {
            String simOperator = ((TelephonyManager) context.getApplicationContext().getSystemService("phone")).getSimOperator();
            return ("46000".equalsIgnoreCase(simOperator) || "46002".equalsIgnoreCase(simOperator) || "46004".equalsIgnoreCase(simOperator) || "46007".equalsIgnoreCase(simOperator) || "46008".equalsIgnoreCase(simOperator)) ? hnadsi : ("46001".equalsIgnoreCase(simOperator) || "46006".equalsIgnoreCase(simOperator) || "46009".equalsIgnoreCase(simOperator)) ? hnadsk : ("46003".equalsIgnoreCase(simOperator) || "46005".equalsIgnoreCase(simOperator) || "46011".equalsIgnoreCase(simOperator)) ? hnadsj : hnadsl;
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getSimOperator, Exception: " + e.getMessage(), new Object[0]);
            return "";
        }
    }

    public static boolean hnadsd(Context context) {
        return hnadsb(context) > 2;
    }

    public static boolean hnadse(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "context is null", new Object[0]);
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        boolean z = true;
        if (!r.hnadsa(applicationContext, com.kuaishou.weapon.p0.g.b)) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, as.C, new Object[0]);
            return true;
        }
        try {
            connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "isNetWorkEnable, Exception: " + e.getMessage(), new Object[0]);
        }
        if (connectivityManager == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "connectivity is null", new Object[0]);
            return false;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            AtomicReference atomicReference = new AtomicReference(Boolean.FALSE);
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null || !networkCapabilities.hasCapability(12)) {
                z = false;
            }
            atomicReference.set(Boolean.valueOf(z));
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        return false;
    }

    public static boolean hnadsf(Context context) {
        NetworkInfo hnadsa2 = hnadsa(context);
        return hnadsa2 != null && hnadsa2.getType() == 1;
    }
}
