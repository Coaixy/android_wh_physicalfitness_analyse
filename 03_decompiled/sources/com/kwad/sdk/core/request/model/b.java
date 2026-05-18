package com.kwad.sdk.core.request.model;

import android.content.Context;
import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.components.p;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.h;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.ao;
import com.kwad.sdk.utils.ba;
import com.kwad.sdk.utils.bf;
import com.kwad.sdk.utils.bt;
import com.kwad.sdk.utils.n;
import com.kwad.sdk.utils.t;
import org.json.JSONArray;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    private static boolean aWb;
    private static JSONArray aWc;
    public String MI;
    public String MJ;
    public String MK;
    public String ML;
    public String MM;
    public int RB;
    public int RC;
    public String aQl;
    public String aQm;
    public String aWd;
    public String aWe;
    public String aWf;
    public String aWg;
    public String aWh;
    public int aWi;
    public int aWj;
    public String aWk;
    public String aWl;
    public String aWm;
    public String aWn;
    public JSONArray aWo;
    public String aWp;
    public String aWq;
    public String aWs;
    public String aWt;
    public String aWu;

    @Deprecated
    public String aWw;
    public String aWx;
    public int aWy;
    public int aow;
    public int apR;
    public int apT;
    public String apU;
    public String uaid;
    public int aWr = 0;
    public long aWv = 0;

    private static boolean FL() {
        return ((h) ServiceProvider.get(h.class)).FL();
    }

    private static boolean FM() {
        return ((h) ServiceProvider.get(h.class)).FM();
    }

    public static b Nk() {
        b bVar = new b();
        try {
            bVar.aQm = bf.getOaid();
            bVar.MM = bf.getDeviceId();
            bVar.MI = bt.WB();
            bVar.apR = 1;
            bVar.apT = bt.WO();
            bVar.MK = bt.getOsVersion();
            bVar.aWn = ai.getEGid();
            if (ai.Vi()) {
                bVar.aWp = ai.Vh();
            }
            if (ai.Vj() && !TextUtils.isEmpty(ai.Vg())) {
                bVar.uaid = ai.Vg();
            }
            com.kwad.sdk.components.h hVar = (com.kwad.sdk.components.h) com.kwad.sdk.components.d.f(com.kwad.sdk.components.h.class);
            if (hVar != null) {
                bVar.aWm = hVar.qC();
            }
            if (((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)) != null) {
                bVar.aQl = bf.dN(ServiceProvider.TU());
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return bVar;
    }

    private static String a(com.kwad.sdk.service.a.f fVar, b bVar, Context context) {
        StringBuilder sb = new StringBuilder("i=");
        sb.append(fVar.getAppId());
        sb.append(",n=");
        sb.append(fVar.getAppName());
        sb.append(",external:");
        sb.append(fVar.Ft());
        sb.append(",v1:");
        sb.append(fVar.getApiVersion());
        sb.append(",v2:5.1.20.1");
        sb.append(",d:");
        sb.append(bVar.MM);
        sb.append(",dh:");
        String str = bVar.MM;
        sb.append(str != null ? Integer.valueOf(str.hashCode()) : "");
        sb.append(",b:360");
        sb.append(",p:");
        sb.append(ba.isInMainProcess(context));
        sb.append(",dy:");
        sb.append(com.kwad.framework.a.a.ayi);
        String sb2 = sb.toString();
        if (FM()) {
            return sb2;
        }
        return sb2 + ",o:" + bVar.aQm;
    }

    private static synchronized JSONArray bZ(Context context) {
        synchronized (b.class) {
            try {
                if (!aWb) {
                    aWb = true;
                    p pVar = (p) com.kwad.sdk.components.d.f(p.class);
                    com.kwad.sdk.core.d.c.d("DeviceInfo", "getAppList: OptDataFetchComponent: " + pVar);
                    if (pVar != null && t.UB()) {
                        pVar.a(context, new com.kwad.sdk.g.a<JSONArray>() { // from class: com.kwad.sdk.core.request.model.b.1
                            private static void g(JSONArray jSONArray) {
                                JSONArray unused = b.aWc = jSONArray;
                            }

                            @Override // com.kwad.sdk.g.a
                            public final /* synthetic */ void accept(JSONArray jSONArray) {
                                g(jSONArray);
                            }
                        });
                    }
                }
                JSONArray jSONArray = aWc;
                if (jSONArray == null) {
                    return null;
                }
                aWc = null;
                return jSONArray;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static b h(boolean z, int i) {
        b bVar = new b();
        try {
            Context TU = ServiceProvider.TU();
            bVar.aQl = bf.dN(TU);
            bVar.aWd = bf.dQ(TU);
            bVar.aWe = bf.dR(TU);
            bVar.aWf = bt.eu(TU);
            bVar.aQm = bf.getOaid();
            bVar.MI = bt.WB();
            bVar.MJ = bt.WD();
            bVar.apR = 1;
            bVar.apT = bt.WO();
            bVar.MK = bt.getOsVersion();
            bVar.apU = n.getLanguage();
            bVar.RB = n.getScreenHeight(TU);
            bVar.RC = n.getScreenWidth(TU);
            bVar.aWi = n.dc(TU);
            bVar.aWj = n.dd(TU);
            bVar.aWk = bf.dO(TU);
            if (z) {
                bVar.aWo = bZ(TU);
            }
            bVar.aWy = ((h) ServiceProvider.get(h.class)).Gk();
            bVar.aWq = bt.WN();
            if (ai.Vi()) {
                bVar.aWp = ai.Vh();
            }
            if (ai.Vj() && !TextUtils.isEmpty(ai.Vg())) {
                bVar.uaid = ai.Vg();
            }
            bVar.MM = bf.getDeviceId();
            bVar.aWv = bt.WC();
            bVar.aWl = bt.WL();
            bVar.aWn = ai.getEGid();
            com.kwad.sdk.components.h hVar = (com.kwad.sdk.components.h) com.kwad.sdk.components.d.f(com.kwad.sdk.components.h.class);
            if (hVar != null) {
                bVar.aWm = hVar.qC();
            }
            bVar.aow = bt.WM();
            try {
                com.kwad.sdk.core.d.c.V("DeviceInfo", a((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class), bVar, TU));
            } catch (Exception unused) {
            }
            bVar.aWq = bt.WN();
            bVar.aWr = i;
            if (FL() && com.kwad.sdk.app.b.HK() != null) {
                bVar.aWs = com.kwad.sdk.app.b.HK().getVersion(TU, "com.smile.gifmaker");
                bVar.aWt = com.kwad.sdk.app.b.HK().getVersion(TU, "com.kuaishou.nebula");
                bVar.aWu = com.kwad.sdk.app.b.HK().getVersion(TU, "com.tencent.mm");
            }
            bVar.ML = bt.WJ();
            bVar.aWh = ao.dw(TU);
            bVar.aWx = bt.ip("/data/data");
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return bVar;
    }
}
