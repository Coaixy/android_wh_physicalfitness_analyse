package com.opos.mobad.service.h;

import android.content.Context;
import android.text.TextUtils;
import com.opos.acs.st.STManager;
import com.opos.cmn.i.o;
import com.opos.mobad.provider.statistic.StatisticModelIdentify;
import com.opos.mobad.service.d.a;
import com.opos.mobad.service.h.f;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.net.URLEncoder;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private Context f8711a;
    private String b;
    private int c;
    private int d;
    private String e;
    private com.opos.mobad.provider.statistic.a f;
    private com.opos.mobad.provider.record.a g;
    private long h = 0;

    public abstract String a();

    public abstract String b();

    public f.a d() {
        JSONObject jSONObject;
        try {
            jSONObject = e();
            try {
                jSONObject.put("uSdkVC", this.c + "");
                jSONObject.put("pkgName", this.f8711a.getPackageName());
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            jSONObject = null;
        }
        return new f.a(this, jSONObject);
    }

    private static String b(String str) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(o.a(str));
        }
        String sb2 = sb.toString();
        return TextUtils.isEmpty(sb2) ? "" : o.a(sb2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", this.b);
        jSONObject.put("phBrand", com.opos.cmn.an.c.a.a(this.f8711a));
        jSONObject.put("phMaker", com.opos.cmn.an.c.c.e());
        jSONObject.put("aid", com.opos.mobad.service.e.b.n().f());
        jSONObject.put("ua", com.opos.cmn.i.e.a());
        jSONObject.put("coverVc", this.d);
        jSONObject.put(com.alipay.sdk.sys.a.m, !TextUtils.isEmpty(this.e) ? this.e : "");
        jSONObject.put("classifyByAge", b());
        jSONObject.put("ouId", com.opos.mobad.service.d.a.a().g());
        jSONObject.put("duId", com.opos.mobad.service.d.a.a().h());
        jSONObject.put("ouidStatus", com.opos.mobad.service.d.a.a().k() ? "1" : "0");
        jSONObject.put("appOuidStatus", com.opos.mobad.service.d.a.a().e() ? "1" : "0");
        a.C0965a l = com.opos.mobad.service.d.a.a().l();
        if (l != null) {
            jSONObject.put("imei", l.f8685a);
            jSONObject.put("imeiType", String.valueOf(1));
        }
        return jSONObject;
    }

    public void c() {
        if (this.h + 86400000 > System.currentTimeMillis()) {
            return;
        }
        try {
            final JSONObject e = e();
            e.put("dataType", "lm-c-ps");
            com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.service.h.a.2
                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.g == null) {
                        com.opos.cmn.an.f.a.b("StatisticManager", "do but client null");
                        return;
                    }
                    try {
                        if (a.this.h <= 0) {
                            a aVar = a.this;
                            aVar.h = aVar.g.e();
                        }
                        if (a.this.h + 86400000 > System.currentTimeMillis()) {
                            return;
                        }
                        if (a.this.f == null) {
                            com.opos.cmn.an.f.a.b("StatisticManager", "do but client null");
                            return;
                        }
                        a.this.f.a(e.toString());
                        a.this.h = System.currentTimeMillis();
                    } catch (Exception unused) {
                        com.opos.cmn.an.f.a.b("StatisticManager", "do fail");
                    }
                }
            });
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("StatisticManager", "error:", e2);
        }
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                jSONObject.put("sdkReqId", str != null ? str : "");
                if (str == null) {
                    str = "";
                }
                jSONObject.put("reqId", str);
            } catch (JSONException e) {
                com.opos.cmn.an.f.a.a("StatisticManager", "", (Throwable) e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                jSONObject.put(STManager.KEY_AD_POS_ID, str);
                jSONObject.put("newPosId", str);
            } catch (JSONException e) {
                com.opos.cmn.an.f.a.a("StatisticManager", "", (Throwable) e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                jSONObject.put("dataType", str);
                jSONObject.put("oriDatatype", str);
            } catch (JSONException e) {
                com.opos.cmn.an.f.a.a("StatisticManager", "", (Throwable) e);
            }
        }
    }

    public void b(String str, String str2, int i, long j, String str3, long j2, String str4) {
        a(str, "sdk_serial", str2, i, j, str3, j2, str4);
    }

    public static JSONObject a(JSONObject jSONObject, Map<String, String> map) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (map == null) {
            return jSONObject;
        }
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("StatisticManager", "", (Throwable) e);
        }
        return jSONObject;
    }

    public void b(String str, String str2, int i, long j, String str3, String str4, long j2, String str5) {
        a(str, str4, str2, i, j, str3, j2, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("uSdkVC", this.c + "");
                jSONObject.put("bizSdkVer", this.c + "");
            } catch (JSONException e) {
                com.opos.cmn.an.f.a.a("StatisticManager", "", (Throwable) e);
            }
        }
    }

    public void a(Context context, String str, int i, int i2) {
        this.f8711a = context;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.f = new com.opos.mobad.provider.statistic.a(context, new StatisticModelIdentify(i + "", com.opos.cmn.a.a.a(), com.opos.cmn.a.a.b()));
        this.g = new com.opos.mobad.provider.record.a(context);
    }

    public void a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            com.opos.cmn.an.f.a.b("StatisticManager", "report null");
            return;
        }
        try {
            JSONObject e = e();
            e.put("dataType", "lm-count");
            e.put(STManager.KEY_AD_POS_ID, str);
            e.put("event", "1:1");
            e.put("uCount", String.valueOf(i));
            e.put("uSdkVC", this.c + "");
            a(e);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("StatisticManager", "error:", e2);
        }
    }

    public void a(String str, String str2) {
        try {
            JSONObject e = e();
            e(e, "lm-reward");
            e.put("uSdkVC", this.c + "");
            e.put(STManager.KEY_AD_POS_ID, str);
            e.put("sdkReqId", str2);
            e.put("rewardSource", 2);
            a(e);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("StatisticManager", "", e2);
        }
    }

    public void a(String str, String str2, int i, int i2) {
        try {
            JSONObject e = e();
            e(e, "lm-bid-call");
            e.put(STManager.KEY_AD_POS_ID, str);
            e.put("appId", this.b);
            e.put("uSdkVC", this.c + "");
            e.put("accType", 1);
            e.put("sdkReqId", str2);
            e.put("bidResult", -1);
            e.put("returnPrice", i);
            e.put("adSource", i2);
            a(e);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("StatisticManager", "", e2);
        }
    }

    public void a(String str, String str2, int i, int i2, int i3) {
        try {
            JSONObject e = e();
            e(e, "lm-bid-call");
            e.put(STManager.KEY_AD_POS_ID, str);
            e.put("appId", this.b);
            e.put("uSdkVC", this.c + "");
            e.put("accType", 1);
            e.put("sdkReqId", str2);
            e.put("bidResult", 0);
            e.put("returnPrice", i2);
            e.put("sspWinPrice", i3);
            e.put("adSource", i);
            a(e);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("StatisticManager", "", e2);
        }
    }

    public void a(String str, String str2, int i, long j, String str3, long j2, String str4) {
        try {
            JSONObject e = e();
            e.put("dataType", "lm-show");
            e.put(STManager.KEY_AD_POS_ID, str);
            e.put("rt", j);
            e.put("adSource", "sdk_serial");
            e.put("uSdkVC", this.c + "");
            e.put("hitSource", i);
            if (str3 == null) {
                str3 = "";
            }
            e.put(UMModuleRegister.PROCESS, a(str3));
            if (str2 == null) {
                str2 = "";
            }
            e.put("sdkReqId", str2);
            e.put("ret", "1");
            e.put("stgVC", j2);
            e.put("cTransport", b(str4));
            a(e);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("StatisticManager", "error:", e2);
        }
    }

    public void a(String str, String str2, int i, long j, String str3, String str4, long j2, String str5) {
        try {
            JSONObject e = e();
            e.put("dataType", "lm-show");
            e.put(STManager.KEY_AD_POS_ID, str);
            e.put("rt", j);
            e.put("adSource", str4);
            e.put("hitSource", i);
            e.put("uSdkVC", this.c + "");
            if (str3 == null) {
                str3 = "";
            }
            e.put(UMModuleRegister.PROCESS, a(str3));
            if (str2 == null) {
                str2 = "";
            }
            e.put("sdkReqId", str2);
            e.put("ret", "1");
            e.put("stgVC", j2);
            e.put("cTransport", b(str5));
            a(e);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("StatisticManager", "error:", e2);
        }
    }

    public void a(String str, String str2, int i, String str3, int i2, int i3, int i4) {
        try {
            JSONObject e = e();
            e(e, "lm-bid-call");
            e.put(STManager.KEY_AD_POS_ID, str);
            e.put("appId", this.b);
            e.put("uSdkVC", this.c + "");
            e.put("accType", 1);
            e.put("sdkReqId", str2);
            e.put("bidResult", i);
            e.put("returnPrice", i3);
            e.put("adSource", i2);
            a(e);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("StatisticManager", "", e2);
        }
    }

    private void a(String str, String str2, String str3, int i, long j, String str4, long j2, String str5) {
        try {
            JSONObject e = e();
            e.put("dataType", "lm-show");
            e.put(STManager.KEY_AD_POS_ID, str);
            e.put("rt", j);
            e.put("adSource", str2);
            e.put("uSdkVC", this.c + "");
            if (str3 == null) {
                str3 = "";
            }
            e.put("sdkReqId", str3);
            e.put("ret", "2");
            e.put("rsCode", "" + i);
            if (str4 == null) {
                str4 = "";
            }
            e.put(UMModuleRegister.PROCESS, a(str4));
            e.put("stgVC", j2);
            e.put("cTransport", b(str5));
            a(e);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("StatisticManager", "error:", e2);
        }
    }

    public void a(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.service.h.a.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject e = a.this.e();
                    a.this.e(e, "lm-vip-callback");
                    a.d(e, str);
                    e.put("adSource", str3);
                    e.put("adId", str2);
                    e.put("pTraceId", str4);
                    e.put("platformPkg", a.this.f8711a.getPackageName());
                    a.c(e, str5);
                    a.this.b(e);
                    e.put("token", str7);
                    com.opos.cmn.an.f.a.b("StatisticManager", "recordVIP map=", e);
                    a.this.f.a(str6, e.toString());
                } catch (Exception e2) {
                    com.opos.cmn.an.f.a.a("StatisticManager", "", (Throwable) e2);
                }
            }
        });
    }

    public void a(String str, Map<String, String> map) {
        try {
            JSONObject e = e();
            e.put("dataType", str);
            b(e);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null) {
                        e.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            a(e);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.b("StatisticManager", "report fail", e2);
        }
    }

    public void a(final Map<String, String> map) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.service.h.a.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject e = a.this.e();
                    a.this.e(e, "lm-show");
                    a.this.b(e);
                    e.put("ret", "6");
                    a.a(e, (Map<String, String>) map);
                    a.this.a(e);
                    com.opos.cmn.an.f.a.b("StatisticManager", "reportAdShow() json=", e);
                } catch (Exception e2) {
                    com.opos.cmn.an.f.a.d("StatisticManager", "reportAdShow() fail", e2);
                }
            }
        });
    }

    public void a(final JSONObject jSONObject) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.service.h.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f == null) {
                    com.opos.cmn.an.f.a.b("StatisticManager", "do but client null");
                    return;
                }
                try {
                    a.this.f.a(a.this.a(), jSONObject.toString());
                } catch (Exception unused) {
                    com.opos.cmn.an.f.a.b("StatisticManager", "do fail");
                }
            }
        });
    }

    public void a(boolean z, long j, String str) {
        try {
            JSONObject e = e();
            e(e, "lm-fetch");
            e.put("uSdkVC", this.c + "");
            e.put("type", "3");
            e.put("rsCode", z ? "1" : "0");
            e.put("rt", String.valueOf(j));
            if (str == null) {
                str = "";
            }
            e.put("st", str);
            a(e);
            com.opos.cmn.an.f.a.b("StatisticManager", "reportInitSdkResult json=", e);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.d("StatisticManager", "reportInitSdkResult", e2);
        }
    }
}
