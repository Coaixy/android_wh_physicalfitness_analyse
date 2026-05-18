package com.igexin.push.core.a.b;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.push.c.a;
import com.igexin.push.config.SDKUrlConfig;
import com.tianmu.http.constant.HttpConstant;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class h extends a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6074a = com.igexin.push.config.c.f6050a + "_RedirectServerAction";

    private static void a(String str, JSONArray jSONArray) {
        try {
            com.igexin.c.a.c.a.a(f6074a + "|start fetch idc config, url : " + str, new Object[0]);
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) new com.igexin.push.f.a.f(new com.igexin.push.core.h.c(str, jSONArray)), false, true);
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(f6074a + e.toString(), new Object[0]);
        }
    }

    private static void b(JSONObject jSONObject) {
        if (jSONObject.has("loc") && jSONObject.has("conf")) {
            try {
                SDKUrlConfig.setLocation(jSONObject.getString("loc"));
                String str = com.igexin.push.core.e.f;
                StringBuilder sb = new StringBuilder();
                String str2 = f6074a;
                sb.append(str2);
                sb.append(" set group id : ");
                sb.append(com.igexin.push.core.e.f);
                com.igexin.c.a.c.a.a(sb.toString(), new Object[0]);
                JSONArray jSONArray = jSONObject.getJSONArray("conf");
                String[] a2 = a(jSONArray);
                if (a2 == null || a2.length <= 1) {
                    return;
                }
                String[] idcConfigUrl = SDKUrlConfig.getIdcConfigUrl();
                if (idcConfigUrl != null && (idcConfigUrl.length <= 1 || a2[1].equals(idcConfigUrl[1]))) {
                    com.igexin.c.a.c.a.a(str2 + "|current idc config url == new idc config url, return", new Object[0]);
                    return;
                }
                if (com.igexin.push.core.e.ao == 0) {
                    a(a2[1], jSONArray);
                    return;
                }
                if (System.currentTimeMillis() - com.igexin.push.core.e.ao > com.heytap.mcssdk.constant.a.n) {
                    a(a2[1], jSONArray);
                    return;
                }
                com.igexin.c.a.c.a.a(str2 + "|get idc cfg last time less than 2 hours return", new Object[0]);
            } catch (Exception e) {
                com.igexin.c.a.c.a.a(f6074a + e.toString(), new Object[0]);
            }
        }
    }

    private static void a(JSONObject jSONObject) {
        long optLong = jSONObject.optLong("delay");
        if (optLong >= 0) {
            com.igexin.push.core.e.a(f6074a, optLong);
        }
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("address_list");
        com.igexin.c.a.c.a.a("redirect|" + optLong + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + optJSONArray.toString(), new Object[0]);
        for (int i = 0; i < optJSONArray.length(); i++) {
            String optString = optJSONArray.optString(i);
            int indexOf = optString.indexOf(44);
            if (indexOf > 0) {
                String substring = optString.substring(0, indexOf);
                String substring2 = optString.substring(indexOf + 1);
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    long parseLong = Long.parseLong(substring2);
                    a.b bVar = new a.b();
                    bVar.f6026a = "socket://".concat(String.valueOf(substring));
                    bVar.b = currentTimeMillis + (parseLong * 1000);
                    arrayList.add(bVar);
                } catch (NumberFormatException e) {
                    com.igexin.c.a.c.a.a(e);
                }
            }
        }
        com.igexin.push.c.c.a().d().a(arrayList);
    }

    @Override // com.igexin.push.core.a.b.a
    public final boolean a(Object obj, JSONObject jSONObject) {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = f6074a;
        sb.append(str2);
        sb.append("|redirect server resp data : ");
        sb.append(jSONObject);
        com.igexin.c.a.c.a.a(sb.toString(), new Object[0]);
        try {
            a(jSONObject);
            com.igexin.c.a.b.a.a.d.a().g();
            if (jSONObject.has("loc") && jSONObject.has("conf")) {
                try {
                    SDKUrlConfig.setLocation(jSONObject.getString("loc"));
                    String str3 = com.igexin.push.core.e.f;
                    com.igexin.c.a.c.a.a(str2 + " set group id : " + com.igexin.push.core.e.f, new Object[0]);
                    JSONArray jSONArray = jSONObject.getJSONArray("conf");
                    String[] a2 = a(jSONArray);
                    if (a2 != null && a2.length > 1) {
                        String[] idcConfigUrl = SDKUrlConfig.getIdcConfigUrl();
                        if (idcConfigUrl != null && (idcConfigUrl.length <= 1 || a2[1].equals(idcConfigUrl[1]))) {
                            com.igexin.c.a.c.a.a(str2 + "|current idc config url == new idc config url, return", new Object[0]);
                        }
                        if (com.igexin.push.core.e.ao == 0) {
                            str = a2[1];
                        } else if (System.currentTimeMillis() - com.igexin.push.core.e.ao > com.heytap.mcssdk.constant.a.n) {
                            str = a2[1];
                        } else {
                            com.igexin.c.a.c.a.a(str2 + "|get idc cfg last time less than 2 hours return", new Object[0]);
                        }
                        a(str, jSONArray);
                    }
                } catch (Exception e) {
                    com.igexin.c.a.c.a.a(f6074a + e.toString(), new Object[0]);
                }
            }
            if (com.igexin.push.g.g.a()) {
                com.igexin.c.a.c.a.a(f6074a + "|redirect reInit so ~~~~~", new Object[0]);
                com.igexin.push.g.g.d();
            }
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(f6074a + e2.toString(), new Object[0]);
        }
        return true;
    }

    public static String[] a(JSONArray jSONArray) {
        String[] strArr = null;
        try {
            strArr = new String[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                strArr[i] = HttpConstant.HTTPS + jSONArray.getString(i);
            }
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(f6074a + "|parseIDCConfigURL exception" + e.toString(), new Object[0]);
        }
        return strArr;
    }
}
