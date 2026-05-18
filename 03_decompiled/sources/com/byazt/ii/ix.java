package com.byazt.ii;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.iv.uh;
import com.byazt.pq.dm;
import com.byazt.pq.mi;
import com.byazt.sv.k;
import com.byazt.tmb.g;
import com.byazt.tmb.id;
import com.byazt.tmb.iy;
import com.byazt.tmb.mp;
import com.byazt.tmb.re;
import com.byazt.tmb.zw;
import com.hihonor.adsdk.base.g.j.e.a;
import com.tencent.open.SocialConstants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 791, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements k {
    public final l ix;
    public boolean l;
    public com.byazt.sv.st re;
    public final zw st;
    public final Map<String, com.byazt.sv.k> k = new HashMap();
    public boolean eb = true;
    public boolean mi = false;
    public boolean dm = false;

    private ix(l lVar, zw zwVar, boolean z) {
        this.ix = lVar;
        this.st = zwVar;
        this.l = z;
    }

    @Override // com.byazt.ii.k
    public void l() {
        ix();
        for (com.byazt.sv.k kVar : this.k.values()) {
            if (kVar != null) {
                kVar.l();
            }
        }
        this.k.clear();
    }

    public static ix st(l lVar, zw zwVar, boolean z) {
        return new ix(lVar, zwVar, z);
    }

    @Override // com.byazt.ii.k
    public void ix() {
        Iterator<com.byazt.sv.k> it = this.k.values().iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.byazt.ii.k
    public void ix(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || this.ix == null || (optJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        com.byazt.sv.k kVar = this.k.get(st(this.st, optJSONObject, (String) null).iv().ix());
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // com.byazt.ii.k
    public void st() {
        for (com.byazt.sv.k kVar : this.k.values()) {
            if (kVar != null) {
                kVar.ix();
            }
        }
    }

    public static zw st(zw zwVar, JSONObject jSONObject, String str) {
        String str2;
        boolean z;
        zw st2;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        if (jSONObject != null) {
            str2 = jSONObject.optString("download_url");
            z = true;
        } else {
            str2 = "";
            z = false;
        }
        if (TextUtils.isEmpty(str2)) {
            z = false;
        }
        boolean z2 = (zwVar.iv() == null || zwVar.iv().ix() == null || !zwVar.iv().ix().equals(str2)) ? z : false;
        if (jSONObject != null && (optJSONObject2 = jSONObject.optJSONObject("download_config_json")) != null && !optJSONObject2.optBoolean("has_valid_download_url", true)) {
            z2 = true;
        }
        if (z2) {
            st2 = new zw();
            st2.eb(zwVar.dm());
            st2.ab(zwVar.pr());
            st2.z(zwVar.fi());
            st2.ab(jSONObject.optInt("lp_down_rule"));
            st2.vr(4);
            st2.i(jSONObject.optString("id"));
            st2.ek(jSONObject.optString("source"));
            com.byazt.tmb.eb ebVar = new com.byazt.tmb.eb();
            ebVar.k(jSONObject.optString("pkg_name"));
            ebVar.l(jSONObject.optString("name"));
            ebVar.ix(str2);
            st2.st(ebVar);
            JSONObject optJSONObject3 = jSONObject.optJSONObject("download_config_json");
            if (optJSONObject3 != null) {
                st2.st(new g(optJSONObject3));
                if (!optJSONObject3.optBoolean("has_valid_download_url", true)) {
                    st2.m(true);
                }
            }
            JSONObject optJSONObject4 = jSONObject.optJSONObject("app_manage_json");
            if (optJSONObject4 != null) {
                re yx = st2.yx();
                if (yx == null) {
                    yx = new re();
                }
                yx.st(optJSONObject4.optInt("score"));
                yx.st(optJSONObject4.optJSONArray("creative_tags"));
                st2.st(yx);
                st2.ax(optJSONObject4.toString());
                mp nx = st2.nx();
                if (nx == null) {
                    nx = new mp();
                }
                nx.st(optJSONObject4.optString("icon_url"));
                st2.st(nx);
                st2.g(optJSONObject4.optString(SocialConstants.PARAM_APP_DESC));
            }
            JSONObject optJSONObject5 = jSONObject.optJSONObject("app_manage_type_json");
            if (optJSONObject5 != null) {
                st2.z(optJSONObject5.optInt("app_manage_type"));
            }
            int optInt = jSONObject.optInt("live_interaction_type");
            String optString = jSONObject.optString("live_room_id");
            if (optInt > 0 && !TextUtils.isEmpty(optString)) {
                st2.px(optInt);
                st2.ut(optString);
            }
            st2.sp(jSONObject.optInt(a.hnadsc));
            id st3 = id.st(jSONObject.optJSONObject("wc_miniapp_info"));
            if (st3 != null) {
                st2.st(st3);
            }
            String optString2 = jSONObject.optString("quick_app_url");
            if (!TextUtils.isEmpty(optString2)) {
                com.byazt.tmb.eb iv = st2.iv() != null ? st2.iv() : new com.byazt.tmb.eb();
                iv.st(optString2);
                st2.st(iv);
            }
        } else {
            st2 = com.byazt.hv.st.st(zwVar.cb());
        }
        if (!TextUtils.isEmpty(str)) {
            st2.p(str);
        }
        if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject("deep_link")) != null) {
            iy iyVar = new iy();
            if (zwVar.ps() != null) {
                iyVar.st(zwVar.ps());
            }
            iyVar.st(new iy(optJSONObject));
            st2.st(iyVar);
        }
        return st2;
    }

    @Override // com.byazt.ii.k
    public void l(boolean z) {
        this.dm = z;
    }

    @com.byazt.od.st(st = {0, 1, 791, 29})
    public static class st {
        public static ConcurrentHashMap<String, JSONObject> st = new ConcurrentHashMap<>();

        public static synchronized JSONObject st(String str) {
            synchronized (st.class) {
                if (TextUtils.isEmpty(str)) {
                    return new JSONObject();
                }
                ConcurrentHashMap<String, JSONObject> concurrentHashMap = st;
                if (concurrentHashMap == null) {
                    return new JSONObject();
                }
                JSONObject jSONObject = concurrentHashMap.get(str);
                if (jSONObject != null) {
                    return jSONObject;
                }
                return new JSONObject();
            }
        }

        public static synchronized void st(String str, int i, int i2) {
            synchronized (st.class) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (st == null) {
                        st = new ConcurrentHashMap<>();
                    }
                    JSONObject jSONObject = st.get(str);
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                        st.put(str, jSONObject);
                    }
                    try {
                        jSONObject.put("downloadStatus", i);
                        jSONObject.put("downloadProcessRate", i2);
                        jSONObject.put("code", 0);
                        jSONObject.put("codeMsg", "get ad_down_load_id success");
                    } catch (Exception e) {
                        ax.st(e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.byazt.ii.k
    public void ix(boolean z) {
        this.mi = z;
    }

    @Override // com.byazt.ii.k
    public void st(Context context, JSONObject jSONObject, String str, int i, boolean z, boolean z2) {
        JSONObject optJSONObject;
        if (context == null || jSONObject == null || (optJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        zw st2 = st(this.st, optJSONObject, st(optJSONObject, str));
        st(context, st2, optJSONObject, i, z ? dm.st(st2) : 0, z2);
    }

    private void st(Context context, zw zwVar, JSONObject jSONObject, int i, int i2, boolean z) {
        if (context == null || zwVar == null || zwVar.iv() == null || jSONObject == null || this.ix == null) {
            return;
        }
        com.byazt.sv.k kVar = this.k.get(zwVar.iv().ix());
        if (kVar != null) {
            kVar.st(i2);
            return;
        }
        String st2 = uh.st(i);
        if (TextUtils.isEmpty(st2)) {
            return;
        }
        com.byazt.sv.k st3 = st(context, zwVar, jSONObject, st2);
        st3.st(i2);
        if (st3 instanceof com.byazt.pq.k) {
            ((com.byazt.pq.k) st3).re(z);
        }
        this.k.put(zwVar.iv().ix(), st3);
    }

    @Override // com.byazt.ii.k
    public void st(Context context, JSONObject jSONObject, String str, String str2) {
        JSONObject optJSONObject;
        if (context == null || jSONObject == null || (optJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        st(context, st(this.st, optJSONObject, st(optJSONObject, str2)), str);
    }

    private String st(JSONObject jSONObject, String str) {
        String optString = jSONObject != null ? jSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND) : null;
        return TextUtils.isEmpty(optString) ? str : optString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void st(Context context, zw zwVar, String str) {
        if (context == 0 || zwVar == null) {
            return;
        }
        if (zwVar.iv() == null) {
            com.byazt.sv.l ix = com.byazt.ln.dm.ix(context, zwVar, str);
            if (ix instanceof com.byazt.pq.st) {
                ((com.byazt.pq.st) ix).re(this.l);
                ix.k(this.dm);
            }
            ix.st(zwVar, false);
        } else {
            final String yj = zwVar.yj();
            com.byazt.sv.l lVar = (com.byazt.sv.k) this.k.get(zwVar.iv().ix());
            if (lVar != null) {
                lVar.ix(this.mi);
                lVar.k(this.dm);
                if (lVar instanceof com.byazt.pq.st) {
                    ((com.byazt.pq.st) lVar).dm().st(this.eb);
                } else if (lVar instanceof mi) {
                    ((mi) lVar).dm().st(this.eb);
                }
                lVar.st(zwVar, false);
                lVar.st(new com.byazt.sv.st() { // from class: com.byazt.ii.ix.1
                    @Override // com.byazt.sv.st
                    public void ix(long j, long j2, String str2, String str3) {
                        com.byazt.ii.st.ix(yj, j, j2);
                    }

                    @Override // com.byazt.sv.st
                    public void l(long j, long j2, String str2, String str3) {
                        com.byazt.ii.st.l(yj, j, j2);
                    }

                    @Override // com.byazt.sv.st
                    public void st() {
                        com.byazt.ii.st.st(yj);
                    }

                    @Override // com.byazt.sv.st
                    public void st(long j, long j2, String str2, String str3) {
                        com.byazt.ii.st.st(yj, j, j2);
                    }

                    @Override // com.byazt.sv.st
                    public void st(long j, String str2, String str3) {
                        com.byazt.ii.st.ix(yj);
                    }

                    @Override // com.byazt.sv.st
                    public void st(String str2, String str3) {
                        com.byazt.ii.st.l(yj);
                    }
                });
            }
        }
        if (context instanceof com.byazt.pv.ix) {
            ((com.byazt.pv.ix) context).st(1);
        }
    }

    @Override // com.byazt.ii.k
    public void st(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        st(st(this.st, optJSONObject, (String) null), optJSONObject);
    }

    private void st(zw zwVar, JSONObject jSONObject) {
        if (this.ix == null || zwVar == null || zwVar.iv() == null) {
            return;
        }
        String ix = zwVar.iv().ix();
        if (this.k.containsKey(ix)) {
            com.byazt.sv.k remove = this.k.remove(ix);
            if (remove != null) {
                try {
                    remove.l();
                } catch (JSONException e) {
                    ax.st(e);
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("message", "success");
            jSONObject2.put("status", "unsubscribed");
            jSONObject2.put("appad", jSONObject);
            this.ix.ix("app_ad_event", jSONObject2);
        }
    }

    @Override // com.byazt.ii.k
    public void st(boolean z) {
        this.eb = z;
    }

    @Override // com.byazt.ii.k
    public void st(String str, boolean z) {
        com.byazt.sv.k kVar;
        if (TextUtils.isEmpty(str) || (kVar = this.k.get(str)) == null) {
            return;
        }
        kVar.st(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.byazt.sv.k st(Context context, zw zwVar, final JSONObject jSONObject, String str) {
        com.byazt.sv.k ix = com.byazt.ln.dm.ix(context, zwVar, str);
        if (ix instanceof com.byazt.pq.st) {
            ((com.byazt.pq.st) ix).re(this.l);
        }
        final String yj = zwVar.yj();
        ix.st(new com.byazt.sv.st() { // from class: com.byazt.ii.ix.2
            @Override // com.byazt.sv.st
            public void ix(long j, long j2, String str2, String str3) {
                com.byazt.ii.st.ix(yj, j, j2);
                st("status", "download_paused", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
                if (ix.this.re == null) {
                    return;
                }
                ix.this.re.ix(j, j2, str2, str3);
            }

            @Override // com.byazt.sv.st
            public void l(long j, long j2, String str2, String str3) {
                com.byazt.ii.st.l(yj, j, j2);
                st("status", "download_failed", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
                if (ix.this.re == null) {
                    return;
                }
                ix.this.re.l(j, j2, str2, str3);
            }

            @Override // com.byazt.sv.st
            public void st() {
                com.byazt.ii.st.st(yj);
                st("status", "idle");
                if (ix.this.re == null) {
                    return;
                }
                ix.this.re.st();
            }

            @Override // com.byazt.sv.st
            public void st(long j, long j2, String str2, String str3) {
                com.byazt.ii.st.st(yj, j, j2);
                st("status", "download_active", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
                if (ix.this.re == null) {
                    return;
                }
                ix.this.re.st(j, j2, str2, str3);
            }

            @Override // com.byazt.sv.st
            public void st(long j, String str2, String str3) {
                com.byazt.ii.st.ix(yj);
                st("status", "download_finished", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j));
                if (ix.this.re == null) {
                    return;
                }
                ix.this.re.st(j, str2, str3);
            }

            @Override // com.byazt.sv.st
            public void st(String str2, String str3) {
                com.byazt.ii.st.l(yj);
                st("status", "installed");
                if (ix.this.re == null) {
                    return;
                }
                ix.this.re.st(str2, str3);
            }

            private void st(String... strArr) {
                if (strArr == null || strArr.length % 2 != 0) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("message", "success");
                    jSONObject2.put("appad", jSONObject);
                    for (int i = 0; i < strArr.length; i += 2) {
                        jSONObject2.put(strArr[i], strArr[i + 1]);
                    }
                    ix.this.ix.ix("app_ad_event", jSONObject2);
                } catch (JSONException unused) {
                }
            }
        });
        ix.st(new k.st() { // from class: com.byazt.ii.ix.3
        });
        return ix;
    }
}
