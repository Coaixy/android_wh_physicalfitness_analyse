package com.tianmu.c.l.g;

import android.os.Handler;
import android.text.TextUtils;
import com.tianmu.biz.utils.k0;
import com.tianmu.biz.utils.s;
import com.tianmu.c.j.l;
import com.tianmu.config.ErrorConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class c extends d {
    private String b;
    private String c;
    private String d;
    private Handler e;
    private int f = 1;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final int f10697a;
        final String b;
        final c c;

        public a(c cVar, int i, String str) {
            this.c = cVar;
            this.f10697a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.a(this.f10697a, this.b);
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final l f10698a;
        final c b;

        public b(c cVar, l lVar) {
            this.b = cVar;
            this.f10698a = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = this.f10698a;
            if (lVar != null) {
                lVar.u();
                this.f10698a.t();
                this.f10698a.q();
                this.f10698a.r();
                com.tianmu.c.p.b.a().b(this.b.d, this.f10698a.d());
                this.f10698a.s();
                this.b.a(this.f10698a);
            }
        }
    }

    /* renamed from: com.tianmu.c.l.g.c$c, reason: collision with other inner class name */
    public class C1092c implements com.tianmu.c.h.e.e {

        /* renamed from: a, reason: collision with root package name */
        final l f10699a;
        final c b;

        public C1092c(c cVar, l lVar) {
            this.b = cVar;
            this.f10699a = lVar;
        }

        @Override // com.tianmu.c.h.e.e
        public void a() {
            l lVar = this.f10699a;
            if (lVar != null) {
                this.b.b(lVar);
            }
        }

        @Override // com.tianmu.c.h.e.e
        public void a(List<com.tianmu.c.j.c> list) {
            l lVar = this.f10699a;
            if (lVar != null) {
                lVar.a(list);
                this.b.b(this.f10699a);
            }
        }
    }

    public c(String str, String str2, String str3, Handler handler) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(l lVar) {
        Handler handler = this.e;
        if (handler == null || lVar == null) {
            return;
        }
        handler.post(new b(this, lVar));
    }

    public abstract void a(l lVar);

    public abstract void b(int i, String str);

    @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
    public final void onRequestFailed(int i, String str) {
        if (k0.e()) {
            a(i, str);
            return;
        }
        Handler handler = this.e;
        if (handler != null) {
            handler.post(new a(this, i, str));
        }
    }

    public void a(int i, String str) {
        if (i != -1003 || this.f <= 0 || TextUtils.isEmpty(this.b)) {
            b(i, str);
        } else {
            this.f--;
            com.tianmu.c.c.a.a(this.b, this.c, this.d, this, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0033 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:28:0x0002, B:30:0x000d, B:32:0x0013, B:3:0x001e, B:5:0x0033, B:8:0x0037, B:11:0x0041, B:13:0x0047, B:14:0x004a, B:16:0x0054, B:18:0x005a, B:20:0x0060, B:21:0x0063, B:23:0x006f, B:25:0x0078), top: B:27:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037 A[Catch: Exception -> 0x001b, TRY_LEAVE, TryCatch #0 {Exception -> 0x001b, blocks: (B:28:0x0002, B:30:0x000d, B:32:0x0013, B:3:0x001e, B:5:0x0033, B:8:0x0037, B:11:0x0041, B:13:0x0047, B:14:0x004a, B:16:0x0054, B:18:0x005a, B:20:0x0060, B:21:0x0063, B:23:0x006f, B:25:0x0078), top: B:27:0x0002 }] */
    @Override // com.tianmu.c.l.g.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r3, java.lang.String r4, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r5) {
        /*
            r2 = this;
            if (r5 == 0) goto L1d
            java.lang.String r4 = "x-tm-traceid"
            java.lang.Object r4 = r5.get(r4)     // Catch: java.lang.Exception -> L1b
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Exception -> L1b
            if (r4 == 0) goto L1d
            boolean r5 = r4.isEmpty()     // Catch: java.lang.Exception -> L1b
            if (r5 != 0) goto L1d
            r5 = 0
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Exception -> L1b
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L1b
            goto L1e
        L1b:
            r3 = move-exception
            goto L8a
        L1d:
            r4 = 0
        L1e:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1b
            r5.<init>(r3)     // Catch: java.lang.Exception -> L1b
            java.lang.String r3 = "code"
            int r3 = r5.optInt(r3)     // Catch: java.lang.Exception -> L1b
            java.lang.String r0 = "message"
            java.lang.String r0 = r5.optString(r0)     // Catch: java.lang.Exception -> L1b
            r1 = 200(0xc8, float:2.8E-43)
            if (r1 == r3) goto L37
            r2.onRequestFailed(r3, r0)     // Catch: java.lang.Exception -> L1b
            goto L95
        L37:
            java.lang.String r3 = "data"
            org.json.JSONObject r3 = r5.optJSONObject(r3)     // Catch: java.lang.Exception -> L1b
            java.lang.String r5 = "traceid"
            if (r3 == 0) goto L4a
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L1b
            if (r0 != 0) goto L4a
            r3.putOpt(r5, r4)     // Catch: java.lang.Exception -> L1b
        L4a:
            com.tianmu.c.p.r r0 = com.tianmu.c.p.r.L()     // Catch: java.lang.Exception -> L1b
            boolean r0 = r0.y()     // Catch: java.lang.Exception -> L1b
            if (r0 == 0) goto L63
            org.json.JSONObject r3 = com.tianmu.biz.utils.i.a()     // Catch: java.lang.Exception -> L1b
            if (r3 == 0) goto L63
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L1b
            if (r0 != 0) goto L63
            r3.putOpt(r5, r4)     // Catch: java.lang.Exception -> L1b
        L63:
            com.tianmu.c.p.a r4 = com.tianmu.c.p.a.d()     // Catch: java.lang.Exception -> L1b
            java.lang.String r5 = r2.c     // Catch: java.lang.Exception -> L1b
            boolean r4 = r4.d(r5)     // Catch: java.lang.Exception -> L1b
            if (r3 != 0) goto L78
            java.lang.String r3 = "返回的广告数据为空"
            r4 = -2110(0xfffffffffffff7c2, float:NaN)
            r2.onRequestFailed(r4, r3)     // Catch: java.lang.Exception -> L1b
            goto L95
        L78:
            com.tianmu.c.p.r r5 = com.tianmu.c.p.r.L()     // Catch: java.lang.Exception -> L1b
            java.lang.String r0 = r2.b     // Catch: java.lang.Exception -> L1b
            com.tianmu.c.j.f r5 = r5.a(r0)     // Catch: java.lang.Exception -> L1b
            boolean r5 = r5.m()     // Catch: java.lang.Exception -> L1b
            r2.a(r3, r4, r5)     // Catch: java.lang.Exception -> L1b
            goto L95
        L8a:
            r3.printStackTrace()
            r3 = -2012(0xfffffffffffff824, float:NaN)
            java.lang.String r4 = "获取广告时发生未知异常"
            r2.onRequestFailed(r3, r4)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.l.g.c.a(java.lang.String, java.lang.String, java.util.Map):void");
    }

    private void a(JSONObject jSONObject, boolean z, boolean z2) {
        JSONArray optJSONArray;
        JSONArray jSONArray;
        String str;
        String str2;
        double d;
        com.tianmu.c.j.c g;
        if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray("winAdIds")) != null && optJSONArray.length() != 0) {
            boolean optBoolean = jSONObject.optBoolean("combine");
            ArrayList arrayList = new ArrayList();
            try {
                if (optBoolean) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        arrayList.add(optJSONArray.getString(i));
                    }
                } else {
                    arrayList.add(optJSONArray.getString(0));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            String optString = jSONObject.optString("version");
            com.tianmu.c.p.a.d().e(optString);
            int optInt = jSONObject.optInt("combineBidPrice");
            String optString2 = jSONObject.optString("combineInfo");
            String optString3 = jSONObject.optString("combineId");
            double optDouble = jSONObject.optDouble("firstDisplayTime");
            String optString4 = jSONObject.optString("traceid");
            JSONArray optJSONArray2 = jSONObject.optJSONArray("realTimeAdStrategies");
            HashMap hashMap = new HashMap();
            if (optJSONArray2 != null) {
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    com.tianmu.c.j.e h = s.h(optJSONArray2.optJSONObject(i2));
                    if (h != null) {
                        hashMap.put(h.a(), h);
                    }
                }
            }
            JSONArray optJSONArray3 = jSONObject.optJSONArray("ads");
            HashMap hashMap2 = new HashMap();
            if (optJSONArray3 != null) {
                int i3 = 0;
                while (i3 < optJSONArray3.length()) {
                    JSONObject optJSONObject = optJSONArray3.optJSONObject(i3);
                    if (optJSONObject == null || (g = s.g(optJSONObject)) == null) {
                        jSONArray = optJSONArray3;
                        str = optString2;
                        str2 = optString3;
                        d = optDouble;
                    } else {
                        jSONArray = optJSONArray3;
                        String e2 = g.e();
                        g.m(optString4);
                        d = optDouble;
                        if (z2) {
                            str = optString2;
                            str2 = optString3;
                            g.b(g.x() - 600);
                        } else {
                            str = optString2;
                            str2 = optString3;
                        }
                        if (g.x() <= 0) {
                            g.b(600L);
                        } else if (z) {
                            g.b(true);
                            com.tianmu.c.p.a.d().a(this.b, optJSONObject.toString(), this.c, g.x(), e2, g.c(), g.o(), g.d(), g.F(), g.g0(), g.f0());
                        }
                        hashMap2.put(e2, g);
                    }
                    i3++;
                    optJSONArray3 = jSONArray;
                    optDouble = d;
                    optString2 = str;
                    optString3 = str2;
                }
            }
            l lVar = new l(hashMap2, hashMap, arrayList);
            lVar.e(optString);
            lVar.a(optBoolean);
            lVar.b(optInt);
            lVar.d(optString2);
            lVar.c(optString3);
            lVar.a(optDouble);
            com.tianmu.c.p.c.a().a(lVar.f(), new C1092c(this, lVar));
            return;
        }
        onRequestFailed(ErrorConfig.AD_FAILED_AD_IS_EMPTY, "返回的广告数据为空");
    }
}
