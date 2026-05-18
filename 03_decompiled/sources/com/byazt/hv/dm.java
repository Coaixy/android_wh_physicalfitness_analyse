package com.byazt.hv;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.cy.k;
import com.byazt.cy.l;
import com.byazt.iv.st;
import com.byazt.iv.uh;
import com.byazt.nt.PluginConstants;
import com.tencent.smtt.sdk.TbsListener;
import com.yfanads.android.qapp.Val;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static final com.byazt.cy.k st = new st();
    public int ab;
    public volatile com.byazt.iv.st ax;
    public volatile boolean by;
    public boolean c;
    public volatile com.byazt.lds.st dm;
    public boolean dw;
    public String e;
    public volatile String eb;
    public volatile com.byazt.cy.k ek;
    public volatile boolean f;
    public Function<SparseArray<Object>, Object> g;
    public volatile Function<SparseArray<Object>, Object> gi;
    public volatile int i;
    public volatile String ix;
    public String iy;
    public Map<String, Object> j;
    public volatile boolean jf;
    public volatile boolean k;
    public volatile String l;
    public volatile int lg;
    public volatile boolean m;
    public volatile String mi;
    public eb mp;
    public volatile JSONObject p;
    public volatile boolean q;
    public int qj;
    public volatile String re;
    public volatile boolean sl;
    public Bitmap t;
    public com.byazt.xj.k tp;
    public boolean uh;
    public k ut;
    public final Set<Integer> v;
    public volatile String vr;
    public long wy;
    public HashMap<String, Object> x;
    public boolean y;
    public boolean yq;
    public int z;
    public String zw;

    @com.byazt.od.st(st = {0, 1, 26, 889})
    public static class ix {
        public static dm st = new dm();
    }

    @com.byazt.od.st(st = {0, 1, 26, 1768})
    public static class k {
        public String ix;
        public Map<String, Object> st;

        public k(Map<String, Object> map, String str) {
            this.st = map;
            this.ix = str;
        }

        public void st(JSONObject jSONObject) throws JSONException {
            Map<String, Object> map;
            if (jSONObject == null || (map = this.st) == null || map.size() == 0 || TextUtils.isEmpty(this.ix)) {
                return;
            }
            for (Map.Entry<String, Object> entry : this.st.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put("preview_ads", new JSONObject(this.ix));
        }
    }

    @com.byazt.od.st(st = {0, 1, 26, 1766})
    public static class l {
        public static final com.byazt.yk.l st = com.byazt.iv.vr.st("sp_global_info");
    }

    @com.byazt.od.st(st = {0, 1, 26, 109})
    public static final class st extends com.byazt.cy.k {
        public st() {
            super(null);
        }

        @Override // com.byazt.cy.k
        public boolean dm() {
            return "1".equals(com.byazt.br.l.st(24, "1"));
        }

        @Override // com.byazt.cy.k
        public boolean eb() {
            return "1".equals(com.byazt.br.l.st(12, "1"));
        }

        @Override // com.byazt.cy.k
        public boolean ix() {
            return "1".equals(com.byazt.br.l.st(17, "1"));
        }

        @Override // com.byazt.cy.k
        public boolean k() {
            return "1".equals(com.byazt.br.l.st(11, "1"));
        }

        @Override // com.byazt.cy.k
        public boolean l() {
            return "1".equals(com.byazt.br.l.st(9, "1"));
        }

        @Override // com.byazt.cy.k
        public com.byazt.cy.l lg() {
            String[] split;
            String st = com.byazt.br.l.st(8, "");
            if (TextUtils.isEmpty(st) || (split = st.split(",")) == null) {
                return null;
            }
            String str = split.length > 0 ? split[0] : "";
            String str2 = split.length > 1 ? split[1] : "";
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                return null;
            }
            return new l.st().st(Double.valueOf(str).doubleValue()).ix(Double.valueOf(str2).doubleValue()).st();
        }

        @Override // com.byazt.cy.k
        public String m() {
            return com.byazt.br.l.st(10, "");
        }

        @Override // com.byazt.cy.k
        public boolean mi() {
            return false;
        }

        @Override // com.byazt.cy.k
        public boolean re() {
            return "1".equals(com.byazt.br.l.st(22, "1"));
        }

        @Override // com.byazt.cy.k
        public String sl() {
            return com.byazt.br.l.st(13, "");
        }

        @Override // com.byazt.cy.k
        public boolean st() {
            return "1".equals(com.byazt.br.l.st(7, "1"));
        }

        @Override // com.byazt.cy.k
        public boolean t() {
            return true;
        }

        @Override // com.byazt.cy.k
        public String v() {
            return com.byazt.br.l.st(18, "");
        }
    }

    public static dm iy() {
        return ix.st;
    }

    private static com.byazt.cy.k vu() {
        return new k.st().ix(true).st(true).st((com.byazt.cy.l) null).l(true).st((String) null).k(true).ix((String) null).eb(true).l((String) null).re(true).k((String) null).mi(false).st();
    }

    public static Object wg() {
        Map map;
        try {
            Class<?> cls = Class.forName(Val.AT);
            Object invoke = cls.getMethod(Val.CAT, null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            map = (Map) declaredField.get(invoke);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("isTopResumedActivity");
                declaredField2.setAccessible(true);
                if (declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    return declaredField3.get(obj);
                }
            }
            return null;
        }
        return null;
    }

    public boolean a() {
        return this.q;
    }

    public String aa() {
        return l.st.get("toolsAdPreviewUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.4/html/ad_preview.html");
    }

    public boolean ab() {
        return com.byazt.zq.ix.l() ? l.st.get("allow_show_notify", true) : this.m;
    }

    public Function<SparseArray<Object>, Object> an() {
        return this.gi;
    }

    public String au() {
        try {
            if ((jf.ix().fi() & 1) == 1) {
                return com.byazt.eb.eb.st().eb();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean ax() {
        return com.byazt.hmk.l.st().l();
    }

    public String b() {
        if (!TextUtils.isEmpty(this.iy)) {
            return this.iy;
        }
        com.byazt.yk.l st2 = com.byazt.hv.ix.st();
        String str = st2.get("any_door_id", (String) null);
        this.iy = str;
        if (!TextUtils.isEmpty(str)) {
            return this.iy;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        st2.put("any_door_id", valueOf);
        this.iy = valueOf;
        return valueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void by() {
        /*
            r8 = this;
            java.lang.String r0 = "gdt_version"
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r2 = com.byazt.hh.eb.mi()     // Catch: org.json.JSONException -> L16
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: org.json.JSONException -> L16
            if (r3 == 0) goto L13
            java.lang.String r2 = "2.0.0"
        L13:
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L16
        L16:
            java.lang.String r2 = "2.0.0.0"
            com.byazt.nf.sl.st()
            int r3 = com.byazt.hh.eb.lg()
            r4 = 1
            if (r3 == 0) goto L5f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r6 = 0
        L34:
            int r7 = r3.length()
            if (r6 >= r7) goto L50
            char r7 = r3.charAt(r6)
            r5.append(r7)
            int r7 = r3.length()
            int r7 = r7 - r4
            if (r6 == r7) goto L4d
            java.lang.String r7 = "."
            r5.append(r7)
        L4d:
            int r6 = r6 + 1
            goto L34
        L50:
            java.lang.String r3 = r5.toString()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L5f
            java.lang.String r3 = r5.toString()
            goto L61
        L5f:
            java.lang.String r3 = "0.0.0.0"
        L61:
            boolean r0 = r1.has(r0)
            if (r0 == 0) goto L8b
            java.lang.String r0 = "dex_status"
            com.byazt.hh.eb.st(r0, r4)     // Catch: org.json.JSONException -> L8b
            java.lang.String r0 = "app_id"
            java.lang.String r4 = r8.ix     // Catch: org.json.JSONException -> L8b
            r1.put(r0, r4)     // Catch: org.json.JSONException -> L8b
            java.lang.String r0 = "plugin_version"
            r1.put(r0, r3)     // Catch: org.json.JSONException -> L8b
            java.lang.String r0 = "sdk_version"
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L8b
            java.lang.String r0 = "plugin_update_network"
            java.lang.String r2 = "2"
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L8b
            org.json.JSONObject r0 = r8.p     // Catch: org.json.JSONException -> L8b
            java.lang.String r2 = "com.byted.mixed"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L8b
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hv.dm.by():void");
    }

    public String c() {
        return !TextUtils.isEmpty(this.eb) ? this.eb : com.byazt.eb.k.st().re("");
    }

    public boolean d() {
        com.byazt.yk.l lVar = l.st;
        if (lVar.get("update_advance_preview_mode", false)) {
            long j = lVar.get("update_advance_preview_mode_time", -1L);
            if (j != -1) {
                if (System.currentTimeMillis() - j <= 3600000) {
                    return true;
                }
                v(false);
            }
        }
        return false;
    }

    public boolean dm() {
        return com.byazt.hmk.l.st().mi();
    }

    public Object ds() {
        WeakReference<Activity> st2 = this.ax.st();
        if (st2 != null) {
            return st2.get();
        }
        Object apply = this.gi != null ? this.gi.apply(com.byazt.kz.k.st().st(14).st(Activity.class).ix()) : null;
        return apply == null ? wg() : apply;
    }

    public com.byazt.lds.st dw() {
        return this.dm;
    }

    public void e() {
        this.by = com.byazt.kb.st.ix();
    }

    public boolean eb() {
        return com.byazt.hmk.l.st().re();
    }

    public void ek() {
        e();
        Context context = jf.getContext();
        if (context != null) {
            com.byazt.k.st.st(context);
        }
        this.v.add(4);
        l(context);
    }

    public com.byazt.cy.k f() {
        return new dw(g());
    }

    public com.byazt.cy.k g() {
        if (this.ek == null || this.ek.t()) {
            this.ek = rt() ? st : vu();
        }
        return this.ek;
    }

    public String gi() {
        return !TextUtils.isEmpty(this.re) ? this.re : com.byazt.eb.k.st().dm("");
    }

    public String gu() {
        if (!com.byazt.eb.l.st().ix()) {
            return TextUtils.isEmpty(this.e) ? "" : this.e;
        }
        String str = l.st.get("tob_ab_sdk_version", "");
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public String i() {
        return !TextUtils.isEmpty(this.ix) ? this.ix : com.byazt.eb.k.st().k();
    }

    public String ix() {
        if (TextUtils.isEmpty(this.vr)) {
            this.vr = com.byazt.ln.lg.st();
        }
        return this.vr;
    }

    public Function<SparseArray<Object>, Object> j() {
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            return function;
        }
        if (com.byazt.th.k.ix(z.k)) {
            this.g = com.byazt.tn.e.st(jf.getContext());
        } else {
            this.g = re(3);
        }
        return this.g;
    }

    public int ja() {
        return com.byazt.eb.k.st().k(0);
    }

    public boolean jf() {
        return l.st.get("sdk_activate_init", true);
    }

    public boolean jz() {
        try {
            if ("com.union_test.toutiao".equals(jf.getContext().getPackageName()) && "5001121".equals(this.ix)) {
                return true;
            }
            if ("com.pangolin_demo.toutiao".equals(jf.getContext().getPackageName()) && "5001121".equals(this.ix)) {
                return true;
            }
            if ("com.bytedance.mediation_demo".equals(jf.getContext().getPackageName()) && "5001121".equals(this.ix)) {
                return true;
            }
            if ("com.msdk.qa.monkey".equals(jf.getContext().getPackageName()) && "5001121".equals(this.ix)) {
                return true;
            }
            if (jf.getContext().getPackageName().contains("com.bytedance.mediation_demo_csj")) {
                return "5001121".equals(this.ix);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public com.byazt.iv.st k() {
        if (this.ax == null) {
            l(jf.getContext());
        }
        return this.ax;
    }

    public boolean l() {
        if (!this.dw) {
            this.dw = true;
            try {
                ShortcutManager shortcutManager = (ShortcutManager) jf.getContext().getSystemService(ShortcutManager.class);
                if (shortcutManager != null) {
                    this.c = shortcutManager.isRequestPinShortcutSupported();
                }
            } catch (Throwable unused) {
            }
        }
        return this.c;
    }

    public boolean lg() {
        return m() && com.byazt.kb.st.l();
    }

    public boolean m() {
        return !v() && dm();
    }

    public boolean mi() {
        return this.by;
    }

    public void mp() {
        com.byazt.eb.k.st().ix(this.i);
        com.byazt.eb.k.st().st(this.ix);
        com.byazt.eb.k.st().ix(this.l);
        com.byazt.eb.k.st().ix(this.k);
        com.byazt.eb.k.st().eb(this.eb);
        com.byazt.eb.k.st().mi(this.re);
        com.byazt.eb.k.st().lg(st(this.x));
        com.byazt.yk.l lVar = l.st;
        lVar.put("title_bar_theme", this.lg);
        lVar.put("allow_show_notify", this.m);
        com.byazt.eb.k.st().k(this.sl);
        Set<Integer> set = this.v;
        if (set == null || set.isEmpty()) {
            lVar.remove("network_state");
            return;
        }
        Iterator<Integer> it = this.v.iterator();
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(",");
        }
        l.st.put("network_state", sb.toString());
    }

    public String n() {
        return l.st.get("toolsBasicInfUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.4/html/basic_info.html");
    }

    public boolean nh() {
        return this.y;
    }

    public String o() {
        return l.st.get("toolsQueryHost", "api-access.pangolin-sdk-toutiao.com");
    }

    public boolean oj() {
        return "5001121".equals(this.ix);
    }

    public String oy() {
        return l.st.get("ritDetailUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.4/html/rit_detail.html");
    }

    public String p() {
        return !TextUtils.isEmpty(this.l) ? this.l : com.byazt.eb.k.st().eb();
    }

    public long px() {
        return this.wy;
    }

    public String q() {
        return this.zw;
    }

    public Map<String, Object> qj() {
        if (!this.x.isEmpty()) {
            return this.x;
        }
        String m = com.byazt.eb.k.st().m("");
        this.x.putAll(TextUtils.isEmpty(m) ? ek(m) : new HashMap<>());
        return this.x;
    }

    public String qm() {
        return l.st.get("codeidDetailUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.4/html/codeid_detail.html");
    }

    public String re() {
        return com.byazt.hmk.l.st().ix();
    }

    public boolean rt() {
        return "5001121".equals(this.ix) && "com.union_test.toutiao".equals(uh.m());
    }

    public String s() {
        return this.mi;
    }

    public boolean sl() {
        return com.byazt.hmk.l.st().lg();
    }

    public int sp() {
        return this.ab;
    }

    public void t() {
        com.byazt.hmk.l.st().eb();
    }

    public String tf() {
        return l.st.get("adnDetailUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.4/html/adn_detail.html");
    }

    public Bitmap tp() {
        return com.byazt.zq.ix.l() ? com.byazt.hd.k.st(l.st.get("pause_icon", "")) : this.t;
    }

    public boolean uh() {
        return com.byazt.eb.l.st().ix() ? com.byazt.eb.k.st().l(false) : this.sl;
    }

    public JSONObject ut() {
        return this.p;
    }

    public boolean v() {
        return com.byazt.hmk.l.st().dm();
    }

    public boolean vr() {
        return this.uh;
    }

    public k vz() {
        return this.ut;
    }

    public boolean wy() {
        return this.f;
    }

    public boolean x() {
        return com.byazt.eb.l.st().ix() ? com.byazt.eb.k.st().st(this.k) : this.k;
    }

    public boolean y() {
        return this.yq;
    }

    public com.byazt.xj.k yq() {
        if (this.tp == null) {
            this.tp = new com.byazt.xj.k(10, 8);
        }
        return this.tp;
    }

    public int z() {
        return com.byazt.zq.ix.l() ? l.st.get("title_bar_theme", 0) : this.lg;
    }

    public int zw() {
        int re;
        return (!com.byazt.eb.l.st().ix() || (re = com.byazt.eb.k.st().re()) == Integer.MIN_VALUE) ? this.i : re;
    }

    private dm() {
        this.dm = new com.byazt.lds.st(2);
        this.lg = 0;
        this.m = true;
        this.v = Collections.synchronizedSet(new HashSet());
        this.sl = false;
        this.t = null;
        this.f = false;
        this.q = true;
        this.jf = true;
        this.i = 0;
        this.p = new JSONObject();
        this.x = new HashMap<>();
        this.c = false;
        this.dw = false;
        this.gi = null;
        this.qj = -1;
        this.z = -1;
        this.ab = -1;
        this.wy = -1L;
        this.yq = false;
        this.uh = false;
        this.zw = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(String str) {
        JSONArray jSONArray;
        try {
            jSONArray = TextUtils.isEmpty(str) ? new JSONArray() : new JSONArray(str);
        } catch (Exception unused) {
            jSONArray = new JSONArray();
        }
        HashMap hashMap = new HashMap();
        JSONArray jSONArray2 = new JSONArray();
        boolean z = false;
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                if (!optJSONObject.isNull("__name__")) {
                    String optString = optJSONObject.optString("__name__");
                    String optString2 = optJSONObject.optString("value");
                    if (!TextUtils.isEmpty(optString)) {
                        hashMap.put(optString, optString2);
                    }
                } else if ("csj_rit_list".equals(optJSONObject.optString("name"))) {
                    m(optJSONObject.optString("value"));
                    jSONArray.remove(i);
                    z = true;
                } else {
                    jSONArray2.put(optJSONObject);
                }
            }
        }
        if (z) {
            this.re = jSONArray.toString();
        } else {
            this.re = str;
        }
        if ((jSONArray2.length() == 0 && hashMap.isEmpty()) || jSONArray2.length() != 0) {
            this.re = jSONArray2.toString();
        }
        if (hashMap.isEmpty()) {
            return;
        }
        this.x.putAll(hashMap);
    }

    private static void e(String str) {
        com.byazt.hd.f.st(str, "appid不能为空");
    }

    private static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.hd.f.st(str.length() <= 1000, "keyword超长, 最长为1000");
    }

    private static void iy(String str) {
        com.byazt.hd.f.st(str, "name不能为空");
    }

    private static void q(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.hd.f.st(str.length() <= 20000, "data超长, 最长为20000");
    }

    public void dm(String str) {
        eb(str);
        com.byazt.eb.k.st().eb(str);
    }

    public void eb(String str) {
        f(str);
        this.eb = str;
    }

    public boolean lg(String str) {
        Map<String, Object> map = this.j;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return false;
        }
        return this.j.containsKey(str);
    }

    public void mi(String str) {
        re(str);
        if (com.byazt.zq.ix.l()) {
            com.byazt.eb.k.st().mi(str);
            com.byazt.eb.k.st().lg(st(this.x));
        }
    }

    public void re(final String str) {
        q(str);
        com.byazt.id.mi.ix(new com.byazt.id.lg("setUserData") { // from class: com.byazt.hv.dm.1
            @Override // java.lang.Runnable
            public void run() {
                dm.this.ax(str);
            }
        });
    }

    public void sl(String str) {
        l.st.put("toolsAdPreviewUrl", str);
    }

    public boolean st() {
        return this.ax != null && this.ax.ix();
    }

    public void t(String str) {
        l.st.put("toolsBasicInfUrl", str);
    }

    public void v(boolean z) {
        com.byazt.yk.l lVar = l.st;
        lVar.put("update_advance_preview_mode", z);
        lVar.put("update_advance_preview_mode_time", System.currentTimeMillis());
    }

    public void m(boolean z) {
        this.y = z;
    }

    public boolean st(boolean z) {
        return this.ax != null && this.ax.st(z);
    }

    public void dm(boolean z) {
        z.lg = z;
        this.sl = z;
    }

    public void eb(boolean z) {
        l(z);
        com.byazt.eb.k.st().ix(z);
    }

    public void ix(String str) {
        this.zw = str;
    }

    public void k(String str) {
        iy(str);
        this.l = str;
    }

    public void lg(boolean z) {
        this.q = z;
    }

    public void m(String str) {
        this.mi = str;
        com.byazt.kl.dm.st((com.byazt.kl.eb) null).st(true);
    }

    public void re(boolean z) {
        this.yq = z;
    }

    public void st(String str) {
        this.vr = str;
    }

    public void v(String str) {
        l.st.put("toolsQueryHost", str);
    }

    public void ix(boolean z) {
        l.st.put("sdk_activate_init", z);
    }

    public Function<SparseArray<Object>, Object> re(int i) {
        if (this.gi == null) {
            return null;
        }
        return (Function) this.gi.apply(com.byazt.kz.k.st().st(10).st(Object.class).st(0, Integer.valueOf(i)).ix());
    }

    public boolean st(Activity activity) {
        return this.ax != null && this.ax.st(activity);
    }

    private static final HashMap<String, Object> ek(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!TextUtils.isEmpty(next)) {
                    hashMap.put(next, jSONObject.opt(next));
                }
            }
            return hashMap;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    private void l(Context context) {
        if (this.ax != null) {
            return;
        }
        this.ax = new com.byazt.iv.st();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this.ax);
        } else {
            if (context == null || context.getApplicationContext() == null) {
                return;
            }
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this.ax);
        }
    }

    public void eb(int i) {
        com.byazt.eb.k.st().l(i);
    }

    public void ix(int i) {
        this.lg = i;
    }

    public void k(boolean z) {
        this.m = z;
    }

    public void mi(boolean z) {
        this.uh = z;
    }

    public void st(com.byazt.cy.k kVar) {
        this.ek = kVar;
    }

    public boolean ix(Context context) {
        if (com.byazt.bq.st.st().eb()) {
            this.z = 2;
        } else {
            this.z = 1;
        }
        return this.z == 1;
    }

    public void k(int i) {
        if (i < 0 || i > 2) {
            i = 0;
        }
        try {
            this.i = i;
        } catch (Throwable unused) {
        }
    }

    public void mi(int i) {
        this.ab = i;
    }

    public void st(int i) {
        this.dm = new com.byazt.lds.st(i, true);
    }

    public void st(boolean z, SparseArray<Object> sparseArray) {
        com.byazt.hd.ax.k("bstsdk", "bst(true) stat-quit, run new pl");
        this.f = z;
        com.byazt.kb.st.st(true);
        com.byazt.hd.ax.st("bstsdk", "setQuitWork, resultValues: " + sparseArray);
        Object obj = sparseArray == null ? null : sparseArray.get(23);
        if (obj instanceof Map) {
            this.j = (Map) obj;
        }
        com.byazt.kb.l.st();
    }

    public void l(String str) {
        e(str);
        this.ix = str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", str);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
            jSONObject.put("sdk_version", z.eb);
            this.p.put("com.byted.pangle", jSONObject);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public void st(String str, String str2) {
        try {
            JSONObject optJSONObject = this.p.optJSONObject(str);
            if (optJSONObject != null) {
                optJSONObject.putOpt(PluginConstants.KEY_PLUGIN_VERSION, str2);
            }
        } catch (JSONException unused) {
            com.byazt.hd.ax.k("GlobalInfo", "JSONObject not found for name " + str + " when update plugin config.");
        }
    }

    public void st(String str, String str2, String str3, String str4) {
        try {
            JSONObject optJSONObject = this.p.optJSONObject(str);
            if (TextUtils.isEmpty(str4)) {
                str4 = this.ix;
            }
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            }
            optJSONObject.put("app_id", str4);
            optJSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, str3);
            optJSONObject.put("sdk_version", str2);
            this.p.put(str, optJSONObject);
        } catch (JSONException e) {
            com.byazt.hd.ax.ix("GlobalInfo", "addPluginConfig for " + str + " failed: " + e.getMessage());
        }
    }

    public void l(boolean z) {
        this.k = z;
    }

    public boolean l(int i) {
        if (com.byazt.zq.ix.l()) {
            String str = l.st.get("network_state", "");
            if (!TextUtils.isEmpty(str)) {
                String[] split = str.split(",");
                if (split.length > 0) {
                    for (String str2 : split) {
                        if (!TextUtils.isEmpty(str2) && String.valueOf(i).equals(str2)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        Set<Integer> set = this.v;
        return set != null && set.contains(Integer.valueOf(i));
    }

    public void st(Bundle bundle) {
        if (bundle == null || bundle.keySet().size() <= 0) {
            return;
        }
        for (String str : bundle.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    Bundle bundle2 = bundle.getBundle(str);
                    if (bundle2 == null) {
                        return;
                    }
                    String string = bundle2.getString("app_id", this.ix);
                    st(str, bundle2.getString("sdk_version"), bundle2.getString(PluginConstants.KEY_PLUGIN_VERSION), string);
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        }
    }

    public void st(int... iArr) {
        if (iArr == null) {
            return;
        }
        try {
            this.v.clear();
            for (int i : iArr) {
                this.v.add(Integer.valueOf(i));
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private static final String st(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    try {
                        jSONObject.putOpt(entry.getKey(), entry.getValue());
                    } catch (Exception e) {
                        com.byazt.hd.ax.st(e);
                    }
                }
            }
            return jSONObject.toString();
        }
        return "";
    }

    public void st(Bitmap bitmap) {
        if (com.byazt.zq.ix.l()) {
            String st2 = com.byazt.hd.k.st(bitmap);
            if (!TextUtils.isEmpty(st2)) {
                l.st.put("pause_icon", st2);
            }
        }
        this.t = bitmap;
    }

    public void st(Function<SparseArray<Object>, Object> function) {
        if (this.gi != null) {
            return;
        }
        this.gi = function;
    }

    public boolean st(Context context) {
        if (com.byazt.bq.st.st().eb()) {
            this.qj = 2;
        } else {
            this.qj = 1;
        }
        return this.qj == 1;
    }

    public void st(long j) {
        this.wy = j;
    }

    public void st(st.ix ixVar) {
        if (this.gi != null) {
            if (this.mp == null) {
                eb ebVar = new eb();
                this.mp = ebVar;
                ebVar.st(this.gi);
            }
            this.mp.st(ixVar);
        }
    }

    public void st(k kVar) {
        this.ut = kVar;
    }
}
