package com.opos.mobad.cmn.func.b.a;

import android.text.TextUtils;
import com.opos.acs.st.STManager;
import com.opos.cmn.an.c.c;
import com.opos.cmn.i.h;
import com.opos.mobad.b;
import com.opos.mobad.cmn.func.b.g;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.service.d.a;
import com.opos.mobad.service.e.d;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    public static Map<String, String> a(b bVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("appId", bVar.d());
        hashMap.put("phBrand", com.opos.cmn.an.c.a.a(bVar.b()));
        hashMap.put("phMaker", c.e());
        hashMap.put("aid", com.opos.mobad.service.e.b.n().f());
        hashMap.put("ua", g.h());
        String g = bVar.h().g();
        if (TextUtils.isEmpty(g)) {
            g = "";
        }
        hashMap.put("ouId", g);
        String h = bVar.h().h();
        hashMap.put("duId", TextUtils.isEmpty(h) ? "" : h);
        hashMap.put("ouidStatus", bVar.h().k() ? "1" : "0");
        hashMap.put("appOuidStatus", bVar.h().e() ? "1" : "0");
        a.C0965a l = bVar.h().l();
        if (l != null) {
            hashMap.put("imei", l.f8685a);
            hashMap.put("imeiType", String.valueOf(1));
        }
        return hashMap;
    }

    public static void b(String str, Map<String, String> map) {
        h.a(map, "respId", str);
    }

    public static void c(String str, Map<String, String> map) {
        h.a(map, "sdkReqId", str);
        h.a(map, "reqId", str);
    }

    public static void a(AdItemData adItemData, MaterialData materialData, Map<String, String> map) {
        if (map != null) {
            map.put("adSource", adItemData.b());
            map.put("adId", adItemData.f());
            map.put("cache", adItemData.N() ? "1" : "0");
            map.put("planId", adItemData.h());
            b(adItemData.c(), map);
            map.put("mtId", materialData.c());
            map.put("traceId", materialData.o());
            c(adItemData.a(), map);
            map.put("classifyByAge", adItemData.aa() != null ? adItemData.aa() : "");
            a(adItemData, map);
            map.put("tInteractiveMode", String.valueOf(materialData.af()));
        }
    }

    public static void b(Map<String, String> map) {
        h.a(map, "turnX", "-1");
        h.a(map, "turnY", "-1");
        h.a(map, "turnZ", "-1");
        h.a(map, "turnTime", "-1");
    }

    public static void a(AdItemData adItemData, Map<String, String> map) {
        if (map == null || adItemData == null) {
            return;
        }
        if (TextUtils.isEmpty(adItemData.H())) {
            map.put("isFallback", "2");
        } else {
            map.put("isFallback", "1");
            map.put("errorReqId", adItemData.H());
        }
    }

    public static void b(Map<String, String> map, float f) {
        a(map, "coverRatio", String.valueOf(f));
    }

    public static void a(String str, Map<String, String> map) {
        h.a(map, STManager.KEY_AD_POS_ID, str);
        h.a(map, "newPosId", str);
    }

    public static void a(Map<String, String> map) {
        map.put("uSdkVC", g.g() + "");
        map.put("bizSdkVer", g.g() + "");
        map.put("InstVer", d.a().d());
        map.put("InstSdkVer", d.a().b());
    }

    public static void a(Map<String, String> map, float f) {
        a(map, "transparency", String.valueOf(f));
    }

    public static void a(Map<String, String> map, String str) {
        h.a(map, "dataType", str);
        h.a(map, "oriDatatype", str);
    }

    public static void a(Map<String, String> map, String str, String str2) {
        String str3;
        if (map != null) {
            String a2 = h.a(map, "cTransport");
            if (TextUtils.isEmpty(a2)) {
                str3 = "";
            } else {
                str3 = a2 + ";";
            }
            h.a(map, "cTransport", str3 + str + "-" + str2);
        }
    }
}
