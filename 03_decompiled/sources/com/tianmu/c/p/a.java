package com.tianmu.c.p;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.opos.mobad.activity.VideoActivity;
import com.tencent.connect.common.Constants;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.bean.AdType;
import com.tianmu.biz.utils.c1;
import com.tianmu.biz.utils.t0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static a c = null;
    private static int d = 100;
    private static final String[] e;
    private static List<String> f;
    private static String[] g;
    private static List<String> h;

    /* renamed from: a, reason: collision with root package name */
    private boolean f10733a;
    private String b = "KEY_AD_CATCH_VERSION";

    /* renamed from: com.tianmu.c.p.a$a, reason: collision with other inner class name */
    public class C1097a implements com.tianmu.c.h.e.h {

        /* renamed from: a, reason: collision with root package name */
        final List f10734a;
        final com.tianmu.c.h.e.c b;

        public C1097a(a aVar, List list, com.tianmu.c.h.e.c cVar) {
            this.f10734a = list;
            this.b = cVar;
        }

        @Override // com.tianmu.c.h.e.h
        public void a() {
            if (this.b == null) {
                return;
            }
            List list = this.f10734a;
            if (list == null || list.size() <= 0) {
                this.b.a();
            } else {
                this.b.a(this.f10734a);
            }
        }

        @Override // com.tianmu.c.h.e.h
        public void b() {
        }

        @Override // com.tianmu.c.h.e.h
        public void a(Cursor cursor) {
            com.tianmu.c.h.d.a a2 = com.tianmu.c.h.d.a.a(cursor);
            List list = this.f10734a;
            if (list == null || a2 == null) {
                return;
            }
            list.add(a2);
        }
    }

    public class b implements com.tianmu.c.h.e.c {

        /* renamed from: a, reason: collision with root package name */
        final String f10735a;
        final com.tianmu.c.h.e.b b;
        final a c;

        public b(a aVar, String str, com.tianmu.c.h.e.b bVar) {
            this.c = aVar;
            this.f10735a = str;
            this.b = bVar;
        }

        @Override // com.tianmu.c.h.e.c
        public void a() {
            com.tianmu.c.h.e.b bVar = this.b;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // com.tianmu.c.h.e.c
        public void a(List<com.tianmu.c.h.d.a> list) {
            List<com.tianmu.c.h.d.a> a2 = com.tianmu.biz.utils.a.a(list);
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < a2.size(); i++) {
                com.tianmu.c.h.d.a aVar = a2.get(i);
                JSONObject a3 = this.c.a(aVar);
                if (a3 != null && a3.length() > 0) {
                    arrayList.add(aVar.b());
                    jSONArray.put(a3);
                }
            }
            a.d().b(arrayList, 0);
            com.tianmu.c.p.b.a().a(this.f10735a, arrayList);
            com.tianmu.c.h.e.b bVar = this.b;
            if (bVar != null) {
                bVar.a(jSONArray);
            }
        }
    }

    public class c implements com.tianmu.c.h.e.c {

        /* renamed from: a, reason: collision with root package name */
        final String f10736a;
        final com.tianmu.c.h.e.b b;
        final a c;

        public c(a aVar, String str, com.tianmu.c.h.e.b bVar) {
            this.c = aVar;
            this.f10736a = str;
            this.b = bVar;
        }

        @Override // com.tianmu.c.h.e.c
        public void a() {
            com.tianmu.c.h.e.b bVar = this.b;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // com.tianmu.c.h.e.c
        public void a(List<com.tianmu.c.h.d.a> list) {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                com.tianmu.c.h.d.a aVar = list.get(i);
                JSONObject a2 = this.c.a(aVar);
                if (a2 != null && a2.length() > 0) {
                    arrayList.add(aVar.b());
                    jSONArray.put(a2);
                }
            }
            a.d().b(arrayList, 0);
            com.tianmu.c.p.b.a().a(this.f10736a, arrayList);
            com.tianmu.c.h.e.b bVar = this.b;
            if (bVar != null) {
                bVar.a(jSONArray);
            }
        }
    }

    public class d implements com.tianmu.c.h.e.c {

        /* renamed from: a, reason: collision with root package name */
        final String f10737a;
        final String[] b;
        final String c;
        final long d;
        final com.tianmu.c.h.e.c e;
        final a f;

        public d(a aVar, String str, String[] strArr, String str2, long j, com.tianmu.c.h.e.c cVar) {
            this.f = aVar;
            this.f10737a = str;
            this.b = strArr;
            this.c = str2;
            this.d = j;
            this.e = cVar;
        }

        @Override // com.tianmu.c.h.e.c
        public void a() {
            this.f.a(this.f10737a, this.b, this.c, this.d, null, this.e);
        }

        @Override // com.tianmu.c.h.e.c
        public void a(List<com.tianmu.c.h.d.a> list) {
            this.f.a(this.f10737a, this.b, this.c, this.d, list, this.e);
        }
    }

    public class e implements com.tianmu.c.h.e.c {

        /* renamed from: a, reason: collision with root package name */
        final List f10738a;
        final com.tianmu.c.h.e.c b;

        public e(a aVar, List list, com.tianmu.c.h.e.c cVar) {
            this.f10738a = list;
            this.b = cVar;
        }

        @Override // com.tianmu.c.h.e.c
        public void a() {
            if (this.b != null) {
                List list = this.f10738a;
                if (list == null || list.size() <= 0) {
                    this.b.a();
                } else {
                    this.b.a(this.f10738a);
                }
            }
        }

        @Override // com.tianmu.c.h.e.c
        public void a(List<com.tianmu.c.h.d.a> list) {
            ArrayList arrayList = new ArrayList();
            List list2 = this.f10738a;
            if (list2 != null && list2.size() > 0) {
                arrayList.addAll(this.f10738a);
            }
            if (list != null && list.size() > 0) {
                arrayList.addAll(list);
            }
            if (this.b != null) {
                if (arrayList.size() > 0) {
                    this.b.a(arrayList);
                } else {
                    this.b.a();
                }
            }
        }
    }

    public class f implements com.tianmu.c.h.e.d {

        /* renamed from: a, reason: collision with root package name */
        final String f10739a;
        final com.tianmu.c.h.e.a b;

        public f(a aVar, String str, com.tianmu.c.h.e.a aVar2) {
            this.f10739a = str;
            this.b = aVar2;
        }

        @Override // com.tianmu.c.h.e.d
        public void a() {
            com.tianmu.c.h.e.a aVar = this.b;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.tianmu.c.h.e.d
        public void b() {
            a.d().c(this.f10739a);
            com.tianmu.c.h.e.a aVar = this.b;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public class g implements com.tianmu.c.h.e.d {

        /* renamed from: a, reason: collision with root package name */
        final String f10740a;
        final com.tianmu.c.h.e.a b;

        public g(a aVar, String str, com.tianmu.c.h.e.a aVar2) {
            this.f10740a = str;
            this.b = aVar2;
        }

        @Override // com.tianmu.c.h.e.d
        public void a() {
            com.tianmu.c.h.e.a aVar = this.b;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.tianmu.c.h.e.d
        public void b() {
            a.d().b(this.f10740a);
            com.tianmu.c.h.e.a aVar = this.b;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public class h implements com.tianmu.c.h.e.c {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.c.h.e.d f10741a;

        public h(a aVar, com.tianmu.c.h.e.d dVar) {
            this.f10741a = dVar;
        }

        @Override // com.tianmu.c.h.e.c
        public void a() {
            com.tianmu.c.h.e.d dVar = this.f10741a;
            if (dVar != null) {
                dVar.a();
            }
        }

        @Override // com.tianmu.c.h.e.c
        public void a(List<com.tianmu.c.h.d.a> list) {
            com.tianmu.c.h.d.a aVar;
            for (int i = 0; i < list.size() && (aVar = list.get(i)) != null; i++) {
                aVar.i();
            }
            com.tianmu.c.h.e.d dVar = this.f10741a;
            if (dVar != null) {
                dVar.b();
            }
        }
    }

    static {
        String[] strArr = {"splash", "interstitial"};
        e = strArr;
        f = Arrays.asList(strArr);
        String[] strArr2 = {"splash", "interstitial", AdType.TYPE_FLOW, "banner", AdType.TYPE_REWARD_VOD};
        g = strArr2;
        h = Arrays.asList(strArr2);
    }

    private a() {
    }

    private void c() {
        com.tianmu.c.h.a.b().a("ad_cache_info", null, null);
    }

    public static a d() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static boolean f(String str) {
        return f.contains(str);
    }

    public String a() {
        Context context = TianmuSDK.getInstance().getContext();
        return context != null ? t0.a(context, this.b) : "";
    }

    public void b() {
        if (this.f10733a) {
            return;
        }
        this.f10733a = true;
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, (Integer) 1);
        com.tianmu.c.h.a.b().a("ad_cache_info", (String) null, (String[]) null, contentValues);
    }

    public void e(String str) {
        Context context = TianmuSDK.getInstance().getContext();
        if (context == null || str.equals(t0.a(context, this.b))) {
            return;
        }
        c();
        t0.b(context, this.b, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(com.tianmu.c.h.d.a aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adId", aVar.b());
            jSONObject.put("adExtraInfo", aVar.a());
            jSONObject.put(VideoActivity.EXTRA_KEY_BID_PRICE, aVar.c());
            jSONObject.put("version", d().a());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void b(String str) {
        com.tianmu.c.h.a.b().a("ad_cache_info", "pos_id =? and expires_time <? ", new String[]{str, String.valueOf(c1.a())});
    }

    public void c(String str) {
        com.tianmu.c.h.a.b().a("DELETE FROM ad_cache_info WHERE ad_id IN (   SELECT ad_id FROM (       SELECT ad_id       FROM ad_cache_info       WHERE pos_id = ?       AND state = ?       ORDER BY bid_price DESC       LIMIT -1 OFFSET ?   ))", new String[]{str, String.valueOf(1), String.valueOf(d)});
    }

    public boolean d(String str) {
        return h.contains(str);
    }

    public void b(String str, String str2, com.tianmu.c.h.e.b bVar) {
        a(str, new String[]{"ad_id", "ad_extra_info", "bid_price", "tag", "support_combine", "support_az"}, "pos_id=? and state=? and support_az=? and expires_time>? ", c1.a(), new c(this, str2, bVar));
    }

    public void a(String str) {
        com.tianmu.c.h.a.b().a("ad_cache_info", "ad_id=?", new String[]{String.valueOf(str)});
    }

    public void b(String str, boolean z, com.tianmu.c.h.e.a aVar) {
        if (!z) {
            d().c(str);
            if (aVar != null) {
                aVar.a();
                return;
            }
            return;
        }
        a(new String[]{"loss_price", "loss_url", "bid_price", Constants.PARAM_EXPIRES_TIME}, "pos_id = ? and state = ?", new String[]{str, String.valueOf(1)}, "bid_price DESC" + PPSLabelView.Code + ("LIMIT -1 OFFSET " + d), new f(this, str, aVar));
    }

    public void a(String str, String str2, com.tianmu.c.h.e.b bVar) {
        long a2 = c1.a();
        a(new String[]{"ad_id", "ad_extra_info", "bid_price", "tag", "support_combine"}, "pos_id=? and state=? and expires_time>? ", new String[]{str, String.valueOf(1), String.valueOf(a2)}, "bid_price DESC", new b(this, str2, bVar));
    }

    public void b(List<String> list, int i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String join = TextUtils.join(",", Collections.nCopies(list.size(), "?"));
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, Integer.valueOf(i));
        com.tianmu.c.h.a.b().a("ad_cache_info", "ad_id IN (" + join + ")", (String[]) list.toArray(new String[0]), contentValues);
    }

    public void a(String str, String str2, String str3, long j, String str4, Map<String, String> map, int i, String str5, String str6, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        ContentValues contentValues = new ContentValues();
        contentValues.put("pos_id", str);
        contentValues.put("material", com.tianmu.c.e.a.b(str2, "9345uu876nbs82s8"));
        contentValues.put(com.hihonor.adsdk.base.g.j.e.a.hnadsc, str3);
        long c2 = o.h().c() / 1000;
        contentValues.put(Constants.PARAM_EXPIRES_TIME, Long.valueOf(c2 + j));
        contentValues.put("create_time", Long.valueOf(c2));
        contentValues.put("ad_id", str4);
        contentValues.put("loss_url", str6);
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        contentValues.put("tag", jSONObject.toString());
        contentValues.put("bid_price", Integer.valueOf(i));
        contentValues.put("loss_price", (Integer) 0);
        contentValues.put("ad_extra_info", str5);
        contentValues.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, (Integer) 0);
        contentValues.put("support_combine", Integer.valueOf(z ? 1 : 0));
        contentValues.put("support_az", Integer.valueOf(z2 ? 1 : 0));
        arrayList.add(contentValues);
        com.tianmu.c.h.a.b().a("ad_cache_info", arrayList);
    }

    public void a(String str, boolean z, com.tianmu.c.h.e.a aVar) {
        if (z) {
            long a2 = c1.a();
            a(new String[]{"loss_price", "loss_url", "bid_price", Constants.PARAM_EXPIRES_TIME}, "pos_id=? AND state=? AND (loss_url IS NOT NULL AND loss_url <> '') AND expires_time<?", new String[]{str, String.valueOf(1), String.valueOf(a2)}, (String) null, new g(this, str, aVar));
        } else {
            d().b(str);
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public void a(String str, boolean z, boolean z2, String str2, com.tianmu.c.h.e.b bVar) {
        if (z) {
            a(str, str2, bVar);
        } else if (z2) {
            b(str, str2, bVar);
        } else {
            bVar.a();
        }
    }

    public void a(String str, String[] strArr, String str2, long j, com.tianmu.c.h.e.c cVar) {
        a(strArr, str2, new String[]{str, String.valueOf(1), String.valueOf(1), String.valueOf(j)}, "bid_price DESC LIMIT 1 ", new d(this, str, strArr, str2, j, cVar));
    }

    public void a(String str, String[] strArr, String str2, long j, List<com.tianmu.c.h.d.a> list, com.tianmu.c.h.e.c cVar) {
        a(strArr, str2, new String[]{str, String.valueOf(1), String.valueOf(0), String.valueOf(j)}, "bid_price DESC LIMIT 1 ", new e(this, list, cVar));
    }

    public void a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String join = TextUtils.join(",", Collections.nCopies(list.size(), "?"));
        String[] strArr = (String[]) list.toArray(new String[0]);
        com.tianmu.c.h.a.b().a("ad_cache_info", "ad_id IN (" + join + ")", strArr);
    }

    public void a(List<String> list, int i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String join = TextUtils.join(",", Collections.nCopies(list.size(), "?"));
        ContentValues contentValues = new ContentValues();
        contentValues.put("loss_price", Integer.valueOf(i));
        contentValues.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, (Integer) 1);
        com.tianmu.c.h.a.b().a("ad_cache_info", "ad_id IN (" + join + ")", (String[]) list.toArray(new String[0]), contentValues);
    }

    public void a(String[] strArr, String str, String[] strArr2, String str2, com.tianmu.c.h.e.c cVar) {
        com.tianmu.c.h.a.b().a("ad_cache_info", strArr, str, strArr2, str2, new C1097a(this, new ArrayList(), cVar));
    }

    private void a(String[] strArr, String str, String[] strArr2, String str2, com.tianmu.c.h.e.d dVar) {
        a(strArr, str, strArr2, str2, new h(this, dVar));
    }
}
