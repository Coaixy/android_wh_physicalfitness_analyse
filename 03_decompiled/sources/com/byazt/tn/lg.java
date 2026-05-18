package com.byazt.tn;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.ut;
import com.byazt.pw.BaseConstants;
import com.byazt.tmb.g;
import com.byazt.tmb.zw;
import com.huawei.openalliance.ad.constant.ai;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 290, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {

    @com.byazt.od.st(st = {0, 1, 290, ai.s})
    public static class st extends com.byazt.id.lg {
        public Function<SparseArray<Object>, Object> eb;
        public com.byazt.uo.ix ix;
        public boolean k;
        public zw l;
        public dm st;

        private st(dm dmVar, boolean z) {
            super("LogTask");
            JSONObject k;
            JSONObject eb;
            zw zwVar;
            this.st = dmVar;
            this.k = z;
            this.eb = com.byazt.hv.dm.iy().j();
            dm dmVar2 = this.st;
            if (dmVar2 == null || dmVar2.k() == null || (k = this.st.k()) == null) {
                return;
            }
            String optString = k.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            try {
                JSONObject optJSONObject = new JSONObject(optString).optJSONObject(com.byazt.vy.v.EXTRA_DOWN_INFO_KEY);
                com.byazt.uo.ix st = com.byazt.uo.ix.st(optJSONObject);
                this.ix = st;
                if (st == null) {
                    return;
                }
                st.st(dmVar.ix());
                this.ix.ix(this.st.l());
                this.l = this.ix.st;
                if (z.k < 4400 || (eb = dmVar.eb()) == null || (zwVar = this.l) == null || st(eb, zwVar.iz())) {
                    return;
                }
                this.l.p(eb.toString());
                this.l.i(String.valueOf(eb.optLong("creative_id")));
                JSONObject cb = this.l.cb();
                optJSONObject.put("material_meta", cb);
                com.byazt.uo.ix st2 = com.byazt.uo.ix.st(optJSONObject);
                if (st2 == null) {
                    return;
                }
                this.ix = st2;
                st2.ix(dmVar.l());
                this.st = dm.st().st(dmVar.ix()).ix(dmVar.l()).st(cb).ix(k);
                this.l = this.ix.st;
            } catch (Exception unused) {
            }
        }

        private Context getContext() {
            return jf.getContext();
        }

        public static st st(dm dmVar, boolean z) {
            return new st(dmVar, z);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                dm dmVar = this.st;
                if (dmVar == null) {
                    return;
                }
                String ix = dmVar.ix();
                com.byazt.hd.ax.st(com.byazt.vy.mi.TAG, "label: " + this.st.l() + " tag: " + ix);
                com.byazt.uo.ix ixVar = this.ix;
                if (ixVar != null && !TextUtils.isEmpty(ixVar.ix)) {
                    ix = this.ix.ix;
                }
                if (this.eb != null) {
                    Object apply = this.eb.apply(com.byazt.kz.k.st().st(2).st(Boolean.class).st(0, new ut().st("tagIntercept", ix).st("label", this.st.l()).st("meta", this.l.cb().toString())).ix());
                    if (apply != null && ((Boolean) apply).booleanValue()) {
                        return;
                    }
                }
                if (this.ix != null && this.l != null && !TextUtils.isEmpty(this.st.ix()) && !TextUtils.isEmpty(this.st.l())) {
                    JSONObject st = lg.st(this.st.k());
                    String str = this.ix.ix;
                    if (!st(this.st.ix()) || "click".equals(this.st.l())) {
                        return;
                    }
                    st.remove(com.byazt.vy.v.EXTRA_DOWN_INFO_KEY);
                    st.putOpt("obm_convert", g.k(this.l));
                    com.byazt.zc.k.ix(this.l, str, this.st.l(), st);
                }
            } catch (Throwable unused) {
            }
        }

        private boolean st(JSONObject jSONObject, JSONObject jSONObject2) {
            if (jSONObject != null && jSONObject2 != null) {
                long optLong = jSONObject.optLong("ad_id");
                long optLong2 = jSONObject2.optLong("ad_id");
                String optString = jSONObject.optString("req_id");
                String optString2 = jSONObject2.optString("req_id");
                long optLong3 = jSONObject.optLong("creative_id");
                long optLong4 = jSONObject2.optLong("creative_id");
                String optString3 = jSONObject.optString("origin_req_id");
                String optString4 = jSONObject2.optString("origin_req_id");
                if (optLong != 0 && optLong == optLong2 && optLong3 != 0 && optLong3 == optLong4) {
                    return (TextUtils.isEmpty(optString3) || TextUtils.isEmpty(optString4)) ? TextUtils.equals(optString, optString2) : TextUtils.equals(optString3, optString4);
                }
            }
            return false;
        }

        private boolean st(String str) {
            return this.k || lg.l(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return "embeded_ad".equals(str) || "draw_ad".equals(str) || "draw_ad_landingpage".equals(str) || "banner_ad".equals(str) || "banner_call".equals(str) || "banner_ad_landingpage".equals(str) || "feed_call".equals(str) || "embeded_ad_landingpage".equals(str) || "interaction".equals(str) || "interaction_call".equals(str) || "interaction_landingpage".equals(str) || "slide_banner_ad".equals(str) || "splash_ad".equals(str) || "fullscreen_interstitial_ad".equals(str) || "splash_ad_landingpage".equals(str) || "rewarded_video".equals(str) || "rewarded_video_landingpage".equals(str) || "openad_sdk_download_complete_tag".equals(str) || "fullscreen_interstitial_ad_landingpage".equals(str) || "stream".equals(str);
    }

    public static JSONObject st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        try {
            return new JSONObject(optString);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(com.byazt.vy.v.EXTRA_DOWN_INFO_KEY);
    }
}
