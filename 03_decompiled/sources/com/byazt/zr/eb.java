package com.byazt.zr;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.iv.uh;
import com.byazt.tmb.iy;
import com.byazt.tmb.zw;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.common.SocializeConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 118, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends st {
    @Override // com.byazt.zr.k
    public int b_(zw zwVar) {
        if (this.st != null) {
            long ix = ix(zwVar);
            if (ix == 0) {
                return 1;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putLong("room_id", ix);
                Object apply = this.st.apply(com.byazt.kz.k.st().st(3).st(Object.class).st(0, 2).st(1, bundle).ix());
                if (apply instanceof Integer) {
                    return ((Integer) apply).intValue();
                }
            } catch (Throwable th) {
                ax.ix("TTLiveSDkBridge", th);
            }
        }
        return 0;
    }

    @Override // com.byazt.zr.k
    public JSONObject dm() {
        return this.l;
    }

    @Override // com.byazt.zr.k
    public int eb() {
        boolean z = false;
        if (this.st != null) {
            try {
                Object apply = this.st.apply(com.byazt.kz.k.st().st(3).st(Object.class).st(0, 3).ix());
                if (apply instanceof Boolean) {
                    z = ((Boolean) apply).booleanValue();
                }
            } catch (Throwable th) {
                ax.ix("TTLiveSDkBridge", th);
            }
        }
        return z ? 2 : 1;
    }

    @Override // com.byazt.zr.k
    public int ix(Context context, zw zwVar, Map<String, Object> map) {
        return -1;
    }

    @Override // com.byazt.zr.k
    public void k() {
    }

    @Override // com.byazt.zr.k
    public String mi() {
        if (this.st == null) {
            return null;
        }
        try {
            Object apply = this.st.apply(com.byazt.kz.k.st().st(3).st(Object.class).st(0, 4).ix());
            if (apply instanceof String) {
                return (String) apply;
            }
            return null;
        } catch (Throwable th) {
            ax.ix("TTLiveSDkBridge", th);
            return null;
        }
    }

    @Override // com.byazt.zr.k
    public boolean re() {
        return ix() == 2;
    }

    @Override // com.byazt.zr.k
    public int st(com.byazt.qyb.ix ixVar, boolean z) {
        return 0;
    }

    @Override // com.byazt.zr.st
    public boolean x_() {
        return true;
    }

    private String ix(zw zwVar, Map<String, Object> map) {
        if (zwVar == null) {
            return "";
        }
        try {
            Uri st = com.byazt.qd.l.st(Uri.parse("sslocal://webcast_room"), st(zwVar, map));
            ax.st("TTLiveSDkBridge", "link: " + st.toString());
            return st.toString();
        } catch (Throwable th) {
            ax.st(th);
            ax.k("TTLiveSDkBridge", "link: null");
            return "";
        }
    }

    @Override // com.byazt.zr.k
    public void st(com.byazt.hmk.k kVar) {
    }

    @Override // com.byazt.zr.k
    public void st(String str, boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    @Override // com.byazt.zr.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int st(android.content.Context r10, com.byazt.tmb.zw r11, java.util.Map<java.lang.String, java.lang.Object> r12) {
        /*
            r9 = this;
            r0 = -1
            if (r10 == 0) goto Laf
            if (r11 != 0) goto L7
            goto Laf
        L7:
            boolean r1 = r9.a_(r11)
            java.lang.String r2 = "TTLiveSDkBridge"
            if (r1 != 0) goto L15
            java.lang.String r10 = "mata has not le property"
            com.byazt.hd.ax.st(r2, r10)
            return r0
        L15:
            if (r12 == 0) goto L21
            java.lang.String r0 = "event_tag"
            java.lang.Object r0 = r12.get(r0)
            java.lang.String r0 = (java.lang.String) r0
        L1f:
            r5 = r0
            goto L24
        L21:
            java.lang.String r0 = ""
            goto L1f
        L24:
            int r7 = r11.tj()
            boolean r0 = r9.re()
            r1 = 1
            if (r0 != 0) goto L3f
            r10 = 7
            if (r7 != r10) goto L34
            r8 = r1
            goto L36
        L34:
            r10 = 2
            r8 = r10
        L36:
            r10 = 1
            r3 = r9
            r4 = r11
            r6 = r7
            r7 = r10
            r3.st(r4, r5, r6, r7, r8)
            return r1
        L3f:
            java.util.function.Function<android.util.SparseArray<java.lang.Object>, java.lang.Object> r0 = r9.st
            if (r0 == 0) goto La7
            java.util.function.Function<android.util.SparseArray<java.lang.Object>, java.lang.Object> r0 = r9.st
            com.byazt.kz.k r1 = com.byazt.kz.k.st()
            r3 = 0
            com.byazt.kz.k r1 = r1.st(r3)
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            com.byazt.kz.k r1 = r1.st(r4)
            java.lang.String r12 = r9.ix(r11, r12)
            com.byazt.kz.k r12 = r1.st(r3, r12)
            android.util.SparseArray r12 = r12.ix()
            java.lang.Object r12 = r0.apply(r12)
            if (r12 == 0) goto L6e
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r1 = r12
            goto L6f
        L6e:
            r1 = r3
        L6f:
            if (r1 != 0) goto L8e
            boolean r12 = r9.st(r11, r3)
            if (r12 == 0) goto L8f
            int r3 = r9.l(r11)
            if (r3 != 0) goto L8f
            com.byazt.pt.st r12 = new com.byazt.pt.st     // Catch: java.lang.Exception -> L8a
            r12.<init>()     // Catch: java.lang.Exception -> L8a
            com.byazt.pt.st r12 = r12.st(r5)     // Catch: java.lang.Exception -> L8a
            r12.st(r10, r11)     // Catch: java.lang.Exception -> L8a
            goto L8f
        L8a:
            r10 = move-exception
            com.byazt.hd.ax.st(r10)
        L8e:
            r3 = 3
        L8f:
            if (r1 != 0) goto L94
            java.lang.String r10 = "le openliv succ"
            goto La2
        L94:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r12 = "callR: "
            r10.<init>(r12)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
        La2:
            com.byazt.hd.ax.st(r2, r10)
            r8 = r3
            goto La8
        La7:
            r8 = r1
        La8:
            r3 = r9
            r4 = r11
            r6 = r7
            r3.st(r4, r5, r6, r7, r8)
            return r1
        Laf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zr.eb.st(android.content.Context, com.byazt.tmb.zw, java.util.Map):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(String str, zw zwVar, long j) {
        try {
            if (this.st == null) {
                return;
            }
            Map<String, String> st = st(zwVar, (Map<String, Object>) null);
            Map<String, String> st2 = com.byazt.sqp.st.st(jf.getContext());
            st2.put("room_id", st.get("room_id"));
            st2.put("anchor_id", st.get("owner_open_id"));
            st2.put("enter_from_merge", st.get("enter_from_merge"));
            st2.put("enter_method", st.get("enter_method"));
            st2.put("action_type", "click");
            st2.put("request_id", st.get("request_id"));
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            st2.put("duration", sb.toString());
            st2.put("is_other_channel", "union_ad");
            st2.put("IESLiveEffectAdTrackExtraServiceKey", st.get("IESLiveEffectAdTrackExtraServiceKey"));
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : st2.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            this.st.apply(com.byazt.kz.k.st().st(4).st(Void.class).st(0, str).st(1, jSONObject).ix());
        } catch (Throwable th) {
            if (ax.l()) {
                ax.l("TTInnerLiveHelper", "Throwable : ", th);
            }
        }
    }

    public Map<String, String> st(zw zwVar, Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (zwVar == null) {
            return hashMap;
        }
        hashMap.put("room_id", zwVar.ld());
        if (this.st != null) {
            int v = uh.v(zwVar);
            String str = (String) this.st.apply(com.byazt.kz.k.st().st(1).st(String.class).st(0, Integer.valueOf(v)).ix());
            String str2 = (String) this.st.apply(com.byazt.kz.k.st().st(2).st(String.class).st(0, Integer.valueOf(v)).st(1, Boolean.valueOf(com.byazt.sqp.st.st(zwVar))).ix());
            hashMap.put("enter_from_merge", str);
            hashMap.put("enter_method", str2);
        }
        hashMap.put("host", "aweme");
        hashMap.put("is_other_channel", "union_ad");
        String st = st(zwVar, zwVar.mm(), map);
        if (!TextUtils.isEmpty(st)) {
            hashMap.put("ecom_live_params", st);
        }
        iy ps = zwVar.ps();
        if (ps != null && !TextUtils.isEmpty(ps.ix())) {
            try {
                Uri parse = Uri.parse(ps.ix());
                JSONObject jSONObject = new JSONObject(parse.getQueryParameter("ad_data_params"));
                String optString = jSONObject.optString("log_extra");
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(optString)) {
                    JSONObject jSONObject3 = new JSONObject(optString);
                    jSONObject3.put("ad_event_aid", jSONObject.optString("aid"));
                    jSONObject3.put("ad_event_source", com.byazt.qd.l.st(parse, "source"));
                    jSONObject3.put("ad_event_gd_label", com.byazt.qd.l.st(parse, "gd_label"));
                    jSONObject3.put("ad_event_union_user_id", com.byazt.qd.l.st(parse, "union_user_id"));
                    jSONObject3.put("ad_event_app_siteid", dm.iy().i());
                    jSONObject3.put("ad_event_live_type", "1");
                    hashMap.put("log_extra", jSONObject3.toString());
                    jSONObject2.put("log_extra", jSONObject3.toString());
                }
                String optString2 = jSONObject.optString(ba.D);
                jSONObject2.put("creativeID", optString2);
                hashMap.put("creative_id", optString2);
                hashMap.put("IESLiveEffectAdTrackExtraServiceKey", jSONObject2.toString());
                String st2 = com.byazt.qd.l.st(parse, "owner_open_id");
                if (TextUtils.isEmpty(st2)) {
                    st2 = com.byazt.qd.l.st(parse, SocializeConstants.TENCENT_UID);
                }
                hashMap.put("owner_open_id", st2);
                String st3 = com.byazt.qd.l.st(parse, "pangle_live_room_data");
                if (!TextUtils.isEmpty(st3)) {
                    hashMap.put("pangle_live_room_data", st3);
                }
                hashMap.put("request_id", com.byazt.qd.l.st(parse, "request_id"));
            } catch (Exception e) {
                ax.st(e);
            }
        }
        return hashMap;
    }

    @Override // com.byazt.zr.k
    public int ix() {
        if (this.st != null) {
            try {
                Object apply = this.st.apply(com.byazt.kz.k.st().st(3).st(Object.class).st(0, 1).ix());
                if (apply instanceof Integer) {
                    return ((Integer) apply).intValue();
                }
            } catch (Throwable th) {
                ax.ix("TTLiveSDkBridge", th);
            }
        }
        return 0;
    }

    @Override // com.byazt.zr.k
    public boolean st(zw zwVar) {
        return a_(zwVar) && this.st != null;
    }

    @Override // com.byazt.zr.st, com.byazt.zr.k
    public void st(final String str, final zw zwVar, final long j) {
        com.byazt.nf.mi.ix(new lg("csj_live_log_event_v2") { // from class: com.byazt.zr.eb.1
            @Override // java.lang.Runnable
            public void run() {
                eb.this.ix(str, zwVar, j);
            }
        });
    }

    @Override // com.byazt.zr.k
    public int st(zw zwVar, l lVar, String str) {
        Object apply;
        if (zwVar == null || TextUtils.isEmpty(zwVar.s()) || this.st == null) {
            return -1;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("schema", zwVar.s());
            apply = this.st.apply(com.byazt.kz.k.st().st(3).st(Object.class).st(0, 5).st(1, bundle).ix());
        } catch (Throwable unused) {
        }
        if (apply == null) {
            return 4;
        }
        if (apply instanceof Integer) {
            return ((Integer) apply).intValue();
        }
        return -1;
    }

    @Override // com.byazt.zr.k
    public int st(String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("schema", str);
            Object apply = this.st.apply(com.byazt.kz.k.st().st(3).st(Object.class).st(0, 6).st(1, bundle).ix());
            if (apply instanceof Integer) {
                return ((Integer) apply).intValue();
            }
        } catch (Throwable unused) {
        }
        return 0;
    }
}
