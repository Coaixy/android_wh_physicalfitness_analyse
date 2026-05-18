package com.opos.mobad.m;

import android.content.Context;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {
    private static List<String> a(String str, MaterialData materialData) {
        str.hashCode();
        switch (str) {
            case "25":
                return materialData.w();
            case "50":
                return materialData.x();
            case "75":
                return materialData.y();
            default:
                return null;
        }
    }

    private static void b(com.opos.mobad.b bVar, View view, String str, int i, AdItemData adItemData, MaterialData materialData, int i2, long j, Map<String, String> map) {
        boolean a2 = a(j, adItemData.S(), adItemData.r());
        map.put("clientTemplateId", String.valueOf(i2));
        com.opos.mobad.cmn.func.b.e.b(bVar, view, str, adItemData, materialData, a2, i, map);
    }

    private static Map<String, String> a(String str, long j, long j2) {
        HashMap hashMap = new HashMap();
        try {
            return !com.opos.cmn.an.d.a.a(str) ? com.opos.mobad.cmn.func.b.e.a(str, j, j2) : hashMap;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("AdReportHelper", "getExposeExtraMap", e);
            return hashMap;
        }
    }

    public static void b(com.opos.mobad.b bVar, String str, int i, AdItemData adItemData, MaterialData materialData, int i2, long j, View view, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (view != null) {
            com.opos.mobad.cmn.func.b.e.a(view, hashMap);
        }
        if (map != null && !map.isEmpty()) {
            String valueOf = String.valueOf(materialData.af());
            String str2 = map.get("template_interactive_mode");
            if (map.containsKey("template_interactive_mode")) {
                hashMap.put("aInteractiveMode", str2);
            }
            if (valueOf != null && !valueOf.equals(str2)) {
                bVar.i().a(i2, valueOf, str2);
            }
            if (map.containsKey("isVisibleRect")) {
                hashMap.put("isVisibleRect", map.get("isVisibleRect"));
            }
            if (map.containsKey("isAttached")) {
                hashMap.put("isAttached", map.get("isAttached"));
            }
        }
        b(bVar, view, str, i, adItemData, materialData, i2, j, hashMap);
    }

    public static void a(Context context, String str, String str2, int i, boolean z) {
        com.opos.mobad.cmn.func.b.e.a(context, str, str2, com.opos.mobad.cmn.func.b.b.c.a(i), z);
    }

    public static void b(com.opos.mobad.b bVar, String str, AdItemData adItemData, MaterialData materialData, boolean z, long j) {
        try {
            a(bVar, str, adItemData, materialData, z, "0", 0, j);
            a(bVar, materialData.v(), 0L);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("AdReportHelper", "", (Throwable) e);
        }
    }

    private static void a(com.opos.mobad.b bVar, View view, String str, int i, AdItemData adItemData, MaterialData materialData, int i2, long j, Map<String, String> map) {
        boolean a2 = a(j, adItemData.S(), adItemData.r());
        map.put("clientTemplateId", String.valueOf(i2));
        com.opos.mobad.cmn.func.b.e.a(bVar, view, str, adItemData, materialData, a2, i, map);
        com.opos.mobad.service.f.c.a(bVar.b(), materialData.l());
    }

    public static void b(com.opos.mobad.b bVar, String str, AdItemData adItemData, MaterialData materialData, boolean z, int[] iArr, Map<String, String> map) {
        com.opos.mobad.cmn.func.b.e.a(bVar, str, adItemData, materialData, iArr, z, map);
        a(bVar, materialData);
    }

    public static void a(com.opos.mobad.b bVar, AdItemData adItemData, int i) {
        if (adItemData != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("clientTemplateId", String.valueOf(i));
            com.opos.mobad.cmn.func.b.e.a(bVar, adItemData.b(), adItemData.g(), "3", adItemData.c(), adItemData.a(), hashMap);
        }
    }

    private static void a(com.opos.mobad.b bVar, MaterialData materialData) {
        if (materialData != null) {
            com.opos.mobad.service.f.c.a(bVar.b(), materialData.m());
        } else {
            com.opos.cmn.an.f.a.c("AdReportHelper", "close with null data");
        }
    }

    public static void a(com.opos.mobad.b bVar, String str, int i, AdItemData adItemData, MaterialData materialData, int i2, long j, View view, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (view != null) {
            com.opos.mobad.cmn.func.b.e.a(view, hashMap);
        }
        if (map != null && !map.isEmpty()) {
            String valueOf = String.valueOf(materialData.af());
            String str2 = map.get("template_interactive_mode");
            if (map.containsKey("template_interactive_mode")) {
                hashMap.put("aInteractiveMode", str2);
            }
            if (valueOf != null && !valueOf.equals(str2)) {
                bVar.i().a(i2, valueOf, str2);
            }
            if (map.containsKey("isShowCoupons")) {
                hashMap.put("isShowCoupons", map.get("isShowCoupons"));
            }
        }
        a(bVar, view, str, i, adItemData, materialData, i2, j, hashMap);
    }

    public static void a(com.opos.mobad.b bVar, String str, AdItemData adItemData, int i, String str2, int i2, String str3) {
        String b;
        String c;
        String a2;
        com.opos.mobad.b bVar2;
        String str4;
        String str5;
        HashMap hashMap = new HashMap();
        hashMap.put("rsCode", "" + i2);
        hashMap.put("clientTemplateId", String.valueOf(i));
        if (adItemData == null) {
            b = "";
            c = "";
            bVar2 = bVar;
            str4 = str;
            str5 = str2;
            a2 = str3;
        } else {
            b = adItemData.b();
            c = adItemData.c();
            a2 = adItemData.a();
            bVar2 = bVar;
            str4 = str;
            str5 = str2;
        }
        com.opos.mobad.cmn.func.b.e.a(bVar2, b, str4, str5, c, a2, hashMap);
    }

    public static void a(com.opos.mobad.b bVar, String str, AdItemData adItemData, MaterialData materialData, boolean z, long j) {
        a(bVar, str, adItemData, materialData, z, "100", (int) j, j);
        a(bVar, materialData.z(), j);
    }

    private static void a(com.opos.mobad.b bVar, String str, AdItemData adItemData, MaterialData materialData, boolean z, String str2, int i, long j) {
        Map<String, String> a2 = a(str2, i, j);
        a2.put(NotificationCompat.CATEGORY_PROGRESS, String.valueOf(i));
        if (com.opos.mobad.j.b.c.a()) {
            a2.put("vPlyRet", String.valueOf(10413));
        }
        com.opos.mobad.cmn.func.b.e.a(bVar, str, adItemData, materialData, z, a2);
    }

    public static void a(com.opos.mobad.b bVar, String str, AdItemData adItemData, MaterialData materialData, boolean z, String str2, long j, long j2) {
        try {
            a(bVar, str, adItemData, materialData, z, str2, (int) j, j2);
            a(bVar, a(str2, materialData), j);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("AdReportHelper", "", (Throwable) e);
        }
    }

    public static void a(com.opos.mobad.b bVar, String str, AdItemData adItemData, MaterialData materialData, boolean z, int[] iArr, Map<String, String> map) {
        com.opos.mobad.cmn.func.b.e.a(bVar, str, z, adItemData, materialData, map, iArr);
        a(bVar, materialData);
    }

    private static void a(com.opos.mobad.b bVar, List<String> list, long j) {
        if (list == null || list.size() <= 0) {
            return;
        }
        com.opos.mobad.service.f.c.a().a(list).a(j).a(bVar.b());
    }

    private static boolean a(long j, long j2, int i) {
        boolean z = j2 < j && j - j2 <= ((long) (i * 60000));
        com.opos.cmn.an.f.a.b("AdReportHelper", "isValidExpose=" + z);
        return z;
    }
}
