package com.kwad.sdk.e;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b implements a {
    private static volatile b bfv;
    private static c bfw;

    private b() {
    }

    public static synchronized b QO() {
        b bVar;
        synchronized (b.class) {
            try {
                if (bfv == null) {
                    synchronized (b.class) {
                        try {
                            if (bfv == null) {
                                bfv = new b();
                            }
                        } finally {
                        }
                    }
                }
                bVar = bfv;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    private static String QP() {
        return a(false, "", 2);
    }

    public static void a(c cVar) {
        bfw = cVar;
    }

    @Override // com.kwad.sdk.e.a
    public final String QE() {
        c cVar = bfw;
        return cVar != null ? cVar.QE() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String QF() {
        c cVar = bfw;
        return cVar != null ? cVar.QF() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String QG() {
        c cVar = bfw;
        return cVar != null ? cVar.QG() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String QH() {
        c cVar = bfw;
        return cVar != null ? cVar.QH() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String QI() {
        c cVar = bfw;
        return cVar != null ? cVar.QI() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String QJ() {
        c cVar = bfw;
        return cVar != null ? cVar.QJ() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String QK() {
        c cVar = bfw;
        return cVar != null ? cVar.QK() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String QL() {
        c cVar = bfw;
        return cVar != null ? cVar.QL() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String QM() {
        c cVar = bfw;
        return cVar != null ? cVar.QM() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String QN() {
        c cVar = bfw;
        return cVar != null ? cVar.QN() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String getAppId() {
        c cVar = bfw;
        return cVar != null ? cVar.getAppId() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String getDeviceId() {
        c cVar = bfw;
        return cVar != null ? cVar.getDeviceId() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String getIMEI() {
        c cVar = bfw;
        return cVar != null ? cVar.getIMEI() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String getIccId() {
        c cVar = bfw;
        return cVar != null ? cVar.getIccId() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String getIp() {
        c cVar = bfw;
        return cVar != null ? cVar.getIp() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String getLocation() {
        c cVar = bfw;
        return cVar != null ? cVar.getLocation() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String getMac() {
        c cVar = bfw;
        return cVar != null ? cVar.getMac() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String getOaid() {
        c cVar = bfw;
        return cVar != null ? cVar.getOaid() : QP();
    }

    @Override // com.kwad.sdk.e.a
    public final String getSdkVersion() {
        c cVar = bfw;
        return cVar != null ? cVar.getSdkVersion() : QP();
    }

    public static String a(boolean z, Object obj, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userSet", String.valueOf(z));
        hashMap.put("value", obj);
        hashMap.put("errorCode", String.valueOf(i));
        return new JSONObject(hashMap).toString();
    }
}
