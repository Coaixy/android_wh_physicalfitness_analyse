package com.tianmu.c.c;

import android.content.Context;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.k0;
import com.tianmu.c.p.j;
import com.tianmu.c.p.x;
import com.tianmu.c.p.y.h;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: com.tianmu.c.c.a$a, reason: collision with other inner class name */
    public class C1081a implements com.tianmu.c.p.y.a {

        /* renamed from: a, reason: collision with root package name */
        final String f10559a;
        final boolean b;
        final boolean c;
        final String d;
        final String e;
        final com.tianmu.c.l.g.d f;
        final boolean g;

        /* renamed from: com.tianmu.c.c.a$a$a, reason: collision with other inner class name */
        public class C1082a implements com.tianmu.c.h.e.b {

            /* renamed from: a, reason: collision with root package name */
            final com.tianmu.c.p.y.f f10560a;
            final C1081a b;

            public C1082a(C1081a c1081a, com.tianmu.c.p.y.f fVar) {
                this.b = c1081a;
                this.f10560a = fVar;
            }

            @Override // com.tianmu.c.h.e.b
            public void a() {
                C1081a c1081a = this.b;
                a.b(c1081a.f10559a, c1081a.e, c1081a.b, null, c1081a.f, c1081a.g);
                com.tianmu.c.p.y.f fVar = this.f10560a;
                if (fVar != null) {
                    fVar.a(this.b.f10559a, "taskId : " + this.b.d + ", 执行成功 未获取到 adCacheInfos 数据");
                }
            }

            @Override // com.tianmu.c.h.e.b
            public void a(JSONArray jSONArray) {
                C1081a c1081a = this.b;
                a.b(c1081a.f10559a, c1081a.e, c1081a.b, jSONArray, c1081a.f, c1081a.g);
                com.tianmu.c.p.y.f fVar = this.f10560a;
                if (fVar != null) {
                    fVar.a(this.b.f10559a, "taskId : " + this.b.d + ", 执行成功 获取到 adCacheInfos 数据 size : " + jSONArray.length());
                }
            }
        }

        public C1081a(String str, boolean z, boolean z2, String str2, String str3, com.tianmu.c.l.g.d dVar, boolean z3) {
            this.f10559a = str;
            this.b = z;
            this.c = z2;
            this.d = str2;
            this.e = str3;
            this.f = dVar;
            this.g = z3;
        }

        @Override // com.tianmu.c.p.y.a
        public void a(com.tianmu.c.p.y.f fVar) {
            com.tianmu.c.p.a.d().a(this.f10559a, this.b, this.c, this.d, new C1082a(this, fVar));
        }
    }

    public class b extends com.tianmu.c.p.y.e {
        @Override // com.tianmu.c.p.y.d
        public void a(String str) {
            f0.e("广告缓存异步任务完成: " + str);
        }

        @Override // com.tianmu.c.p.y.d
        public void b(String str) {
            f0.e("广告缓存准备执行异步任务: " + str);
        }

        @Override // com.tianmu.c.p.y.d
        public void a(String str, Object obj) {
            f0.e("广告缓存异步任务执行成功: " + str + ", 结果: " + obj);
        }
    }

    public static void a(String str, String str2, String str3, com.tianmu.c.l.g.d dVar, boolean z) {
        j.L().w();
        h.a().a(str, str3, new C1081a(str, com.tianmu.c.p.a.f(str2), com.tianmu.c.p.a.d().d(str2), str3, str2, dVar, z), new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, String str2, boolean z, JSONArray jSONArray, com.tianmu.c.l.g.d dVar, boolean z2) {
        HashMap hashMap = new HashMap();
        hashMap.put("adPositionId", str);
        Context context = TianmuSDK.getInstance().getContext();
        JSONArray jSONArray2 = new JSONArray();
        if (context != null) {
            jSONArray2 = k0.a(context);
            hashMap.put("installApps", jSONArray2);
        }
        String str3 = TianmuSDK.isPersonalizedAds() ? "1" : "0";
        hashMap.put("personalAdsType", str3);
        boolean b2 = x.d().b();
        hashMap.put("supportWechat", Boolean.valueOf(b2));
        hashMap.put("supportMultiAd", Boolean.valueOf(z));
        hashMap.put("autoRefresh", Boolean.valueOf(z2));
        if (jSONArray != null && jSONArray.length() > 0) {
            hashMap.put("adCacheInfos", jSONArray);
        }
        if (f0.b()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adType", str2);
                jSONObject.put("adPositionId", str);
                jSONObject.put("installApps", jSONArray2);
                jSONObject.put("personalAdsType", str3);
                jSONObject.put("supportWechat", b2);
                jSONObject.put("supportMultiAd", z);
                jSONObject.put("autoRefresh", z2);
                if (jSONArray == null || jSONArray.length() <= 0) {
                    jSONObject.put("adCacheInfos", 0);
                } else {
                    jSONObject.put("adCacheInfos", jSONArray.length());
                }
                f0.a("-------------- " + jSONObject.toString() + " --------------");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        com.tianmu.c.l.f.e().a(d.w, hashMap, dVar);
    }
}
