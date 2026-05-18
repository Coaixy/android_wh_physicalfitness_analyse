package com.byazt.zc;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.packet.e;
import com.byazt.hd.ax;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.hv.z;
import com.byazt.iv.ab;
import com.byazt.iv.dw;
import com.byazt.iv.qj;
import com.byazt.iv.sl;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.pw.BaseConstants;
import com.byazt.tmb.an;
import com.byazt.tmb.g;
import com.byazt.tmb.id;
import com.byazt.tmb.iy;
import com.byazt.tmb.px;
import com.byazt.tmb.zw;
import com.byazt.zc.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.android.metrics.LiveMetrics;
import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.constant.dd;
import com.huawei.openalliance.ad.constant.x;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static int st;

    public static void dm(zw zwVar, String str, String str2, Map<String, Object> map) {
        id xv = zwVar.xv();
        if (map == null) {
            map = new HashMap<>();
        }
        if (xv != null) {
            map.put("wc_type", Integer.valueOf(xv.eb()));
        }
        map.put("rom_new_version", qj.ek());
        map.put("is_background", Boolean.valueOf(com.byazt.hv.dm.iy().st()));
        map.put("interaction_type", Integer.valueOf(zwVar.hb()));
        map.put("can_query", Boolean.valueOf(uh.gi()));
        st(zwVar, str, str2, map);
    }

    public static void ix(final zw zwVar, final String str, final Map<String, Object> map, final Double d) {
        if (zwVar == null) {
            return;
        }
        com.byazt.hv.qj.ix();
        final float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - uh.ek(zwVar)).floatValue();
        final String st2 = dw.st(str, sl.ix(), uh.sl(zwVar), com.byazt.zq.ix.l());
        zwVar.bg().l();
        st++;
        st(zwVar, str, br.b.V, new com.byazt.ao.st() { // from class: com.byazt.zc.k.37
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(e.n, com.byazt.eb.st.st(jf.getContext(), com.byazt.aji.lg.st(str)).toString());
                jSONObject2.put("is_cache", zwVar.pg() ? 1 : 0);
                jSONObject2.put("cache_type", zwVar.bn());
                jSONObject2.put("correct_action_code", zwVar.aq());
                jSONObject2.put("correct_result_code", zwVar.mr());
                Map map2 = map;
                if (map2 != null) {
                    if (!map2.containsKey("show_send_type")) {
                        map.put("show_send_type", 0);
                    }
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject2.put((String) entry.getKey(), entry.getValue());
                    }
                }
                jSONObject2.put("start2req_time", SystemClock.elapsedRealtime() - q.eb);
                jSONObject2.put(a.j1, !q.ix.get() ? 1 : 0);
                jSONObject2.put("show_count", k.st);
                if (g.l(zwVar) == 0) {
                    jSONObject2.put("error_code", -1);
                } else {
                    jSONObject2.put("error_code", -2);
                }
                String re = com.byazt.hv.dm.iy().re();
                if (!TextUtils.isEmpty(re)) {
                    jSONObject2.put("can_use_sensor", re);
                }
                if (!com.byazt.hv.dm.iy().v()) {
                    jSONObject2.put("mcod", "0");
                }
                if (!com.byazt.hv.dm.iy().dm()) {
                    jSONObject2.put("od", "0");
                }
                jSONObject2.put("is_shake_ads", com.byazt.hv.dm.iy().q());
                jSONObject2.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, com.byazt.bq.st.st().re());
                k.re(zwVar, str, jSONObject2);
                String str2 = st2;
                if (str2 != null) {
                    tp.st(jSONObject2, str2);
                }
                jSONObject2.put("live_sdk_status", com.byazt.qd.ix.st().l());
                com.byazt.agh.st.st(jSONObject2, zwVar);
                jSONObject2.put("shakeLiSize", com.byazt.hd.eb.st(jf.getContext()).st());
                k.st(jSONObject2);
                zwVar.bg().st(jSONObject2, true);
                JSONObject ot = zwVar.ot();
                if (ot != null) {
                    uh.st(zwVar, ot);
                    jSONObject2.putOpt("applist_info", ot);
                }
                com.byazt.ad.sl.st(zwVar);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                float f = floatValue;
                if (f <= 0.0f) {
                    f = 0.0f;
                }
                jSONObject.putOpt(a.U0, Float.valueOf(f));
                com.byazt.ox.l.eb().st(zwVar, floatValue);
                String cr = zwVar.cr();
                if (!TextUtils.isEmpty(cr)) {
                    try {
                        double parseDouble = Double.parseDouble(cr);
                        if (parseDouble <= 0.0d) {
                            jSONObject.put("ttdsp_price", 0);
                            return;
                        } else {
                            if (z.k < 4400) {
                                parseDouble *= 100000.0d;
                            }
                            jSONObject.put("ttdsp_price", parseDouble);
                        }
                    } catch (Throwable th) {
                        jSONObject.put("ttdsp_price", 0);
                        ax.st(th);
                    }
                }
                st(zwVar, d, jSONObject);
            }

            public void st(zw zwVar2, Double d2, JSONObject jSONObject) {
                Object obj;
                Object obj2;
                try {
                    Map<String, Object> hn = zwVar2.hn();
                    if (hn == null || (obj = hn.get("sdk_bidding_type")) == null || Integer.parseInt(obj.toString()) != 2) {
                        return;
                    }
                    if (d2 != null) {
                        jSONObject.put("ttdsp_price", d2);
                    } else if (zwVar2.yb() && (obj2 = hn.get(OapsKey.KEY_PRICE)) != null) {
                        jSONObject.put("ttdsp_price", Double.parseDouble(obj2.toString()));
                    }
                } catch (Throwable unused) {
                }
            }
        });
        String l = f.l();
        List<String> jm = zwVar.jm();
        if (!TextUtils.isEmpty(l)) {
            HashMap hashMap = new HashMap();
            hashMap.put("aid", zwVar.bq());
            hashMap.put(ba.D, zwVar.yj());
            hashMap.put("req_id", zwVar.kr());
            hashMap.put("customer_id", uh.ax(zwVar));
            com.byazt.vl.ix.st(l, jm, true, hashMap, st(zwVar, str, br.b.V));
        } else if (jm != null && jm.size() != 0) {
            st(zwVar, jm, str, "no did", br.b.V);
        }
        if (st % 5 == 0 && com.byazt.mw.st.st() != null) {
            com.byazt.mw.st.st().ix("AdShow" + System.currentTimeMillis());
        }
        if (com.byazt.qd.ix.st().re(zwVar)) {
            com.byazt.sqp.st.st(LiveMetrics.EVENT_LIVESDK_LIVE_SHOW, zwVar, 0L);
        }
        uh.l();
        com.byazt.hmk.ix.l();
        com.byazt.qd.ix.st().k();
        com.byazt.hv.dm.iy().k().k();
        dw.st(st, 1);
        com.byazt.hv.k.st().l(zwVar.hx());
        com.byazt.ox.l.eb().dm();
    }

    public static void k(zw zwVar, String str, String str2, Map<String, Object> map) {
        st(zwVar, str, str2, map);
    }

    public static void l(zw zwVar, String str, String str2, Map<String, Object> map) {
        st(zwVar, str, str2, map);
    }

    public static void mi(zw zwVar, String str, String str2, Map<String, Object> map) {
        st(zwVar, str, str2, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void re(zw zwVar, String str, JSONObject jSONObject) throws JSONException {
        com.byazt.cy.ix tf;
        if (z.dm() && (tf = zwVar.tf()) != null) {
            String t = tf.t();
            if (TextUtils.isEmpty(t)) {
                return;
            }
            jSONObject.putOpt("media_extra", t);
        }
    }

    public static void st(zw zwVar) {
    }

    public static void eb(zw zwVar, String str, String str2, Map<String, Object> map) {
        st(zwVar, str, str2, map);
    }

    public static void k(zw zwVar, String str, final long j) {
        st(zwVar, str, "render_live_picture_success", new com.byazt.ao.st() { // from class: com.byazt.zc.k.21
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                jSONObject.put("duration", j);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, new JSONObject().toString());
            }
        });
    }

    public static void l(final zw zwVar, String str, String str2, final long j, final JSONObject jSONObject) {
        if (zwVar == null) {
            return;
        }
        st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.13
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put("duration", j);
                com.byazt.agh.st.st(jSONObject, zwVar);
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
            }
        });
    }

    public static void st(String str, String str2, String str3, String str4, com.byazt.ao.st stVar) {
        new st.C0327st().eb(str3).k(str4).st(str).ix(str2).st(stVar);
    }

    public static void k(zw zwVar, String str, final JSONObject jSONObject) {
        if (zwVar == null || jSONObject == null) {
            return;
        }
        st(zwVar, str, "splash_ad_showstat", new com.byazt.ao.st() { // from class: com.byazt.zc.k.35
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
            }
        });
    }

    public static void l(zw zwVar, String str, String str2) {
        st(zwVar, str, str2, (com.byazt.ao.st) null);
    }

    public static void l(zw zwVar, String str, String str2, JSONObject jSONObject) {
        if (zwVar == null) {
            return;
        }
        new st.C0327st().eb(zwVar.yj()).k(zwVar.oe()).st(str).ix(str2).st(jSONObject).st((com.byazt.ao.st) null);
    }

    public static void re(zw zwVar, String str, String str2, Map<String, Object> map) {
        st(zwVar, str, str2, map);
    }

    public static void st(zw zwVar, String str, String str2, com.byazt.ao.st stVar) {
        if (zwVar == null) {
            return;
        }
        new st.C0327st().eb(zwVar.yj()).k(zwVar.oe()).st(str).ix(str2).mi(zwVar.kr()).st(stVar);
    }

    public static void l(final zw zwVar, String str, final long j) {
        st(zwVar, str, "load", new com.byazt.ao.st() { // from class: com.byazt.zc.k.20
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt(a.S0, "h5");
                jSONObject2.putOpt("render_type_2", 0);
                com.byazt.agh.st.st(jSONObject2, zw.this);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
                jSONObject.put("duration", Math.min(j, 600000L));
            }
        });
    }

    public static void l(zw zwVar, String str, final JSONObject jSONObject) {
        if (zwVar == null || jSONObject == null) {
            return;
        }
        st(zwVar, str, "cache_correct_details", new com.byazt.ao.st() { // from class: com.byazt.zc.k.30
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
            }
        });
    }

    public static void l(final zw zwVar, String str) {
        st(zwVar, str, "cache_ana_upload", new com.byazt.ao.st() { // from class: com.byazt.zc.k.36
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                zw.this.bg().st(jSONObject2, false);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
            }
        });
    }

    public static void st(zw zwVar, String str, String str2, JSONObject jSONObject, com.byazt.ao.st stVar) {
        if (zwVar == null) {
            return;
        }
        new st.C0327st().eb(zwVar.yj()).k(zwVar.oe()).st(str).ix(str2).st(jSONObject).mi(zwVar.kr()).st(stVar);
    }

    public static void st(final zw zwVar, String str, String str2, final JSONObject jSONObject) {
        st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.1
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    com.byazt.agh.st.st(jSONObject3, zwVar);
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                }
            }
        });
    }

    public static void st(final zw zwVar, String str, String str2, final Map<String, Object> map) {
        st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.12
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                if (map != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject2.put((String) entry.getKey(), entry.getValue());
                    }
                    com.byazt.agh.st.st(jSONObject2, zwVar);
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            }
        });
    }

    public static void st(final zw zwVar, final String str, final Map<String, Object> map) {
        com.byazt.nf.mi.st((Runnable) new com.byazt.id.lg("repost_show_check") { // from class: com.byazt.zc.k.22
            @Override // java.lang.Runnable
            public void run() {
                if (zwVar == null) {
                    return;
                }
                final float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - uh.ek(zwVar)).floatValue();
                k.st(zwVar, str, "show_check", new com.byazt.ao.st() { // from class: com.byazt.zc.k.22.1
                    @Override // com.byazt.ao.st
                    public void st(JSONObject jSONObject) throws JSONException {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(e.n, com.byazt.eb.st.st(jf.getContext(), com.byazt.aji.lg.st(str)).toString());
                        jSONObject2.put("is_cache", zwVar.pg() ? 1 : 0);
                        jSONObject2.put("cache_type", zwVar.bn());
                        jSONObject2.put("correct_action_code", zwVar.aq());
                        jSONObject2.put("correct_result_code", zwVar.mr());
                        Map map2 = map;
                        if (map2 != null) {
                            for (Map.Entry entry : map2.entrySet()) {
                                jSONObject2.put((String) entry.getKey(), entry.getValue());
                            }
                        }
                        jSONObject2.put("start2req_time", SystemClock.elapsedRealtime() - q.eb);
                        jSONObject2.put(a.j1, !q.ix.get() ? 1 : 0);
                        jSONObject2.put("show_count", k.st);
                        jSONObject2.put("can_use_sensor", com.byazt.hv.dm.iy().re());
                        jSONObject2.put("is_shake_ads", com.byazt.hv.dm.iy().q());
                        jSONObject2.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, com.byazt.bq.st.st().re());
                        AnonymousClass22 anonymousClass22 = AnonymousClass22.this;
                        k.re(zwVar, str, jSONObject2);
                        com.byazt.agh.st.st(jSONObject2, zwVar);
                        jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                        float f = floatValue;
                        if (f <= 0.0f) {
                            f = 0.0f;
                        }
                        jSONObject.putOpt(a.U0, Float.valueOf(f));
                    }
                });
            }
        });
    }

    public static void st(final zw zwVar, final String str, final Map<String, Object> map, final Double d) {
        com.byazt.nf.mi.st(new com.byazt.id.lg("report_show") { // from class: com.byazt.zc.k.33
            @Override // java.lang.Runnable
            public void run() {
                k.ix(zwVar, str, (Map<String, Object>) map, d);
            }
        });
    }

    private static void st(zw zwVar, List<String> list, String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("track_type", str3);
            jSONObject.put(a.hnadst, str2);
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append(list.get(i));
                if (i == size - 1) {
                    sb.append("]");
                } else {
                    sb.append(",");
                }
            }
            jSONObject.put("url", sb.toString());
            jSONObject.put("urls_size", size);
        } catch (Exception unused) {
        }
        st(str, zwVar.yj(), zwVar.oe(), jSONObject);
    }

    public static void ix(zw zwVar, String str, String str2, Map<String, Object> map) {
        st(zwVar, str, str2, map);
    }

    public static void ix(zw zwVar, String str) {
        if (zwVar != null) {
            com.byazt.su.l lVar = new com.byazt.su.l();
            lVar.st("0:00");
            lVar.ix(str);
            com.byazt.ox.l.eb().st(dd.F, zwVar.yj(), zwVar.kr(), zwVar.iz(), (String) null);
            st(zwVar.vc(), lVar);
        }
    }

    public static void ix(zw zwVar, String str, final JSONObject jSONObject) {
        st(zwVar, uh.ix(zwVar), str, new com.byazt.ao.st() { // from class: com.byazt.zc.k.7
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject3);
                }
            }
        });
    }

    public static void ix(zw zwVar, String str, String str2, final long j) {
        if (zwVar == null) {
            return;
        }
        st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.10
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                jSONObject.put("timestamp", j);
            }
        });
    }

    public static void ix(final zw zwVar, String str, String str2, final long j, final JSONObject jSONObject) {
        if (zwVar == null || jSONObject == null) {
            return;
        }
        st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.11
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put("duration", j);
                com.byazt.agh.st.st(jSONObject, zwVar);
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
            }
        });
    }

    public static void st(final zw zwVar, final String str, final long j) {
        st(zwVar, str, "download_creative_duration", new com.byazt.ao.st() { // from class: com.byazt.zc.k.38
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(e.n, com.byazt.eb.st.st(jf.getContext(), com.byazt.aji.lg.st(str)).toString());
                jSONObject2.put("download_creative_duration", j);
                com.byazt.agh.st.st(jSONObject2, zwVar);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    public static void ix(zw zwVar, String str, String str2) {
        st(zwVar, str, str2, (com.byazt.ao.st) null);
    }

    public static void st(final String str, zw zwVar, String str2, final int i, final Map<String, Long> map) {
        if (zwVar == null) {
            return;
        }
        st(zwVar, str2, "ad_show_time", new com.byazt.ao.st() { // from class: com.byazt.zc.k.39
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("source", Integer.valueOf(i));
                Map map2 = map;
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        jSONObject2.putOpt((String) entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                jSONObject.put("duration", str);
            }
        });
    }

    public static void ix(zw zwVar, String str, String str2, JSONObject jSONObject) {
        st(zwVar, str, str2, jSONObject);
    }

    public static void st(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("tag");
        String optString2 = jSONObject.optString("ad_id");
        String optString3 = jSONObject.optString("log_extra");
        if (TextUtils.isEmpty(optString3) || TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString)) {
            return;
        }
        st(optString, optString2, optString3, jSONObject2);
    }

    public static void ix(zw zwVar, String str, long j) {
        String str2;
        if (jf.ix().uj()) {
            final long currentTimeMillis = System.currentTimeMillis() - j;
            str.hashCode();
            switch (str) {
                case "banner_ad":
                    str2 = "banner_ad_loadtime";
                    break;
                case "rewarded_video":
                    str2 = "rewarded_video_loadtime";
                    break;
                case "stream":
                    str2 = "stream_loadtime";
                    break;
                case "fullscreen_interstitial_ad":
                    str2 = "fullscreen_interstitial_ad_loadtime";
                    break;
                case "embeded_ad":
                    str2 = "embeded_ad_loadtime";
                    break;
                case "interaction":
                    str2 = "interaction_loadtime";
                    break;
                case "draw_ad":
                    str2 = "draw_ad_loadtime";
                    break;
                default:
                    str2 = "";
                    break;
            }
            st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.14
                @Override // com.byazt.ao.st
                public void st(JSONObject jSONObject) throws JSONException {
                    jSONObject.put("duration", currentTimeMillis);
                }
            });
        }
    }

    public static void st(String str, String str2, String str3, final JSONObject jSONObject) {
        st(str, "show_url", str2, str3, new com.byazt.ao.st() { // from class: com.byazt.zc.k.40
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject3.toString());
                }
            }
        });
    }

    public static void st(final zw zwVar, final String str) {
        String ix;
        if (zwVar == null || str == null || (ix = uh.ix(zwVar)) == null) {
            return;
        }
        st(zwVar, ix, "page_on_create", new com.byazt.ao.st() { // from class: com.byazt.zc.k.41
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(com.umeng.analytics.pro.f.v, str);
                tp.st(jSONObject2, "");
                com.byazt.agh.st.st(jSONObject2, zwVar);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
            }
        });
    }

    public static void st(String str, final zw zwVar, final com.byazt.tmb.lg lgVar, final String str2, final boolean z, final Map<String, Object> map, final int i, boolean z2, final boolean z3) {
        if (zwVar == null || z2) {
            return;
        }
        final float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - uh.ek(zwVar)).floatValue();
        st(zwVar, str2, str, new com.byazt.ao.st() { // from class: com.byazt.zc.k.2
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                com.byazt.tmb.lg lgVar2 = com.byazt.tmb.lg.this;
                if (lgVar2 != null) {
                    JSONObject st2 = lgVar2.st(zwVar);
                    st2.put(e.n, com.byazt.eb.st.st(jf.getContext(), com.byazt.aji.lg.st(str2)).toString());
                    st2.put("is_valid", z);
                    int i2 = i;
                    if (i2 > 0 && i2 <= 2) {
                        st2.put("user_behavior_type", i2);
                    }
                    tp.st(st2, "");
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            st2.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    k.re(zwVar, str2, st2);
                    st2.putOpt("obm_convert", g.k(zwVar));
                    st2.put("can_use_sensor", com.byazt.hv.dm.iy().re());
                    if (!com.byazt.hv.dm.iy().v()) {
                        st2.put("mcod", "0");
                    }
                    if (!com.byazt.hv.dm.iy().dm()) {
                        st2.put("od", "0");
                    }
                    st2.put("is_shake_ads", com.byazt.hv.dm.iy().q());
                    st2.put("live_sdk_config", com.byazt.qd.ix.st().dm());
                    st2.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, com.byazt.bq.st.st().re());
                    st2.put("is_cache", zwVar.pg() ? 1 : 0);
                    st2.put("cache_type", zwVar.bn());
                    st2.put("correct_action_code", zwVar.aq());
                    st2.put("correct_result_code", zwVar.mr());
                    st2.put("source", z3 ? 1 : 0);
                    com.byazt.agh.st.st(st2, zwVar);
                    ab.st(st2, zwVar);
                    k.st(st2);
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, st2.toString());
                }
                float f = floatValue;
                if (f <= 0.0f) {
                    f = 0.0f;
                }
                jSONObject.putOpt(a.U0, Float.valueOf(f));
            }
        });
        String l = f.l();
        List<String> jx = zwVar.jx();
        if (!TextUtils.isEmpty(l) && "click".equals(str)) {
            HashMap hashMap = new HashMap();
            hashMap.put("aid", zwVar.bq());
            hashMap.put(ba.D, zwVar.yj());
            hashMap.put("req_id", zwVar.kr());
            hashMap.put("customer_id", uh.ax(zwVar));
            com.byazt.vl.ix.st(l, jx, true, hashMap, st(zwVar, str2, "click"));
        } else if (jx != null && jx.size() != 0 && "click".equals(str)) {
            st(zwVar, jx, str2, "no did", "click");
        }
        if (str == "click") {
            if (com.byazt.sqp.st.st(zwVar)) {
                com.byazt.sqp.st.st(LiveMetrics.EVENT_LIVESDK_REC_LIVE_PLAY, zwVar, 0L);
            }
            com.byazt.qd.ix.st().k(zwVar);
        }
        dw.st(1, 2);
        if (ax.l()) {
            ax.st("AdEvent", str + PPSLabelView.Code + zwVar.yj());
        }
    }

    public static void ix(final zw zwVar, String str, String str2, final String str3) {
        st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.17
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("scheme", str3);
                com.byazt.agh.st.st(jSONObject2, zwVar);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    public static void ix(final zw zwVar) {
        st(zwVar, x.dh, "open_url_h5", new com.byazt.ao.st() { // from class: com.byazt.zc.k.19
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt(a.S0, "h5");
                jSONObject2.putOpt("render_type_2", 0);
                com.byazt.agh.st.st(jSONObject2, zw.this);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
            }
        });
    }

    public static void ix(final zw zwVar, String str, final int i) {
        st(zwVar, str, "qpon_apply", new com.byazt.ao.st() { // from class: com.byazt.zc.k.29
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("qpon_apply_status", i);
                    com.byazt.agh.st.st(jSONObject2, zwVar);
                    jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                } catch (Exception e) {
                    ax.st(e);
                }
            }
        });
    }

    public static void ix(long j, final zw zwVar) {
        if (zwVar != null && zw.ix(zwVar)) {
            final long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : 0L;
            st(zwVar, "splash_ad", "play_duration_sum", new com.byazt.ao.st() { // from class: com.byazt.zc.k.31
                @Override // com.byazt.ao.st
                public void st(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("skip_duration", currentTimeMillis);
                    com.byazt.agh.st.st(jSONObject2, zwVar);
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            });
        }
    }

    public static JSONObject st(zw zwVar, String str, String str2) {
        return st(zwVar.oe(), zwVar.yj(), zwVar.kr(), str, str2);
    }

    public static JSONObject st(String str, String str2, String str3, String str4, String str5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("log_extra", str);
            jSONObject.put("ad_id", str2);
            jSONObject.put("req_id", str3);
            jSONObject.put("tag", str4);
            jSONObject.put("track_type", str5);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static void st(final zw zwVar, String str, String str2, final long j) {
        if (zwVar == null) {
            return;
        }
        st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.3
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("duration", j);
                jSONObject2.put("rom_new_version", qj.ek());
                jSONObject2.put("is_background", com.byazt.hv.dm.iy().st());
                com.byazt.agh.st.st(jSONObject2, zwVar);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    public static void st(com.byazt.su.ix ixVar, com.byazt.uj.re reVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(reVar);
        jf.st().st(ixVar, arrayList);
        if (ax.l()) {
            ax.st("AdEvent", "tt_dislike_icon " + ixVar.k());
        }
    }

    public static void st(Context context, zw zwVar, String str, String str2, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str2) || zwVar == null || jSONObject == null) {
            return;
        }
        Object opt = jSONObject.opt("value");
        if (opt == null) {
            opt = zwVar.yj();
        }
        String optString = jSONObject.optString(x.cy);
        if (TextUtils.isEmpty(optString)) {
            optString = "app_union";
        }
        Object opt2 = jSONObject.opt("log_extra");
        if (opt2 == null) {
            opt2 = zwVar.oe();
        }
        try {
            jSONObject.putOpt("nt", Integer.valueOf(com.byazt.hd.e.l(context)));
            jSONObject.putOpt("scene_tag", "csj_sdk");
            jSONObject.putOpt("tag", "7.4.2.1");
            jSONObject.putOpt("subtag", str);
        } catch (Exception e) {
            ax.l(e.getMessage());
        }
        String str3 = "";
        String obj = opt == null ? "" : opt.toString();
        if (opt2 != null) {
            str3 = opt2.toString();
        }
        new st.C0327st().eb(obj).l(optString).k(str3).st(str).st(jSONObject).ix(str2).st(new com.byazt.ao.st() { // from class: com.byazt.zc.k.4
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
            }
        });
    }

    public static void st(final long j, final zw zwVar) {
        if (zwVar == null) {
            return;
        }
        st(zwVar, "splash_ad", dd.F, new com.byazt.ao.st() { // from class: com.byazt.zc.k.5
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("skip_duration", j);
                com.byazt.agh.st.st(jSONObject2, zwVar);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    public static void st(final zw zwVar, String str, final JSONObject jSONObject) {
        st(zwVar, uh.ix(zwVar), str, new com.byazt.ao.st() { // from class: com.byazt.zc.k.6
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    com.byazt.agh.st.st(jSONObject3, zwVar);
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
                }
            }
        });
    }

    public static void st(final zw zwVar, String str, String str2, final long j, final int i, final Map<String, Object> map) {
        st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.8
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                jSONObject.put("duration", j);
                jSONObject.put("percent", i);
                if (map != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject2.put((String) entry.getKey(), entry.getValue());
                    }
                    com.byazt.agh.st.st(jSONObject2, zwVar);
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            }
        });
    }

    public static void st(final zw zwVar, String str, String str2, final long j, final JSONObject jSONObject) {
        if (zwVar == null || jSONObject == null) {
            return;
        }
        st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.9
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put("duration", j);
                com.byazt.agh.st.st(jSONObject, zwVar);
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
            }
        });
    }

    public static void st(String str, String str2, String str3, String str4) {
        new st.C0327st().st(str3).ix(str4).eb(str).k(str2).st((com.byazt.ao.st) null);
        if (ax.l()) {
            ax.st("AdEvent", "tag: " + str3 + "label: " + str4 + PPSLabelView.Code + str);
        }
    }

    public static void st(zw zwVar, String str, String str2, Throwable th) {
        id xv = zwVar.xv();
        JSONObject jSONObject = null;
        if (xv != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("wc_type", xv.eb());
                } catch (Throwable unused) {
                }
                jSONObject = jSONObject2;
            } catch (Throwable unused2) {
            }
        }
        if (th != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("throwable", th.getMessage());
            } catch (Exception unused3) {
            }
        }
        st(zwVar, str, str2, jSONObject);
    }

    public static void st(zw zwVar, String str, String str2, String str3) {
        final JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("refer", str3);
                com.byazt.agh.st.st(jSONObject, zwVar);
            }
        } catch (Throwable unused) {
        }
        st(zwVar, str, str2, new com.byazt.ao.st() { // from class: com.byazt.zc.k.15
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
            }
        });
    }

    public static void st(String str, final String str2, final String str3, long j, long j2, JSONObject jSONObject, final byte b) {
        final float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - uh.mi(jSONObject.optString("log_extra"))).floatValue();
        new st.C0327st().st(str2).ix(str3).l(str).eb(String.valueOf(j)).re(String.valueOf(j2)).st(jSONObject).st(new com.byazt.ao.st() { // from class: com.byazt.zc.k.16
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = new JSONObject();
                String optString = jSONObject2.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, null);
                if (optString != null) {
                    jSONObject3 = new JSONObject(optString);
                }
                jSONObject3.put(e.n, com.byazt.eb.st.st(jf.getContext(), com.byazt.aji.lg.st(str2)).toString());
                jSONObject3.put("js_event", 1);
                byte b2 = b;
                if (b2 != -1) {
                    jSONObject3.put("biz_type", (int) b2);
                }
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject3.toString());
                jSONObject2.put("tag", str2);
                if ("click".equals(str3)) {
                    float f = floatValue;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    jSONObject2.putOpt(a.U0, Float.valueOf(f));
                }
            }
        });
        if (ax.l()) {
            ax.st("AdEvent", "sendJsAdEvent");
        }
    }

    public static void st(final long j, String str, String str2) {
        zw zwVar;
        try {
            zwVar = com.byazt.hv.st.st(new JSONObject(str2));
        } catch (Throwable unused) {
            zwVar = null;
        }
        if (zwVar == null) {
            return;
        }
        st(zwVar, str, "open_appback", new com.byazt.ao.st() { // from class: com.byazt.zc.k.18
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                jSONObject.put("duration", j);
            }
        });
        com.byazt.yk.l st2 = com.byazt.hv.ix.st();
        st2.put("save_jump_success_time", 0L);
        st2.put("save_jump_success_ad_tag", "");
    }

    public static void st(zw zwVar, String str, final int i, final String str2) {
        st(zwVar, str, "render_live_picture_fail", new com.byazt.ao.st() { // from class: com.byazt.zc.k.23
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("error_code", Integer.valueOf(i));
                jSONObject2.putOpt("error_message", str2);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    public static void st(zw zwVar, String str, final long j, final String str2) {
        st(zwVar, str, "live_play_success", new com.byazt.ao.st() { // from class: com.byazt.zc.k.24
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                jSONObject.put("duration", j);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("session_id", str2);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    public static void st(zw zwVar, String str, final int i, final String str2, final String str3) {
        st(zwVar, str, "live_play_fail", new com.byazt.ao.st() { // from class: com.byazt.zc.k.25
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("error_code", Integer.valueOf(i));
                jSONObject2.putOpt("error_message", str2);
                jSONObject2.putOpt("session_id", str3);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    public static void st(zw zwVar, String str, final long j, final JSONObject jSONObject, final String str2) {
        st(zwVar, str, "live_play_close", new com.byazt.ao.st() { // from class: com.byazt.zc.k.26
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    jSONObject3.putOpt("session_id", str2);
                    jSONObject2.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                }
                jSONObject2.put("duration", j);
            }
        });
    }

    public static void st(final zw zwVar, String str, final int i, final int i2, final int i3, final boolean z) {
        if (zwVar != null && zwVar.fj() == 1) {
            st(zwVar, str, "open_live", new com.byazt.ao.st() { // from class: com.byazt.zc.k.27
                @Override // com.byazt.ao.st
                public void st(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    int i4 = i3;
                    int tj = zwVar.tj();
                    jSONObject2.put("live_interaction_type", tj);
                    jSONObject2.put("client_live_interaction_type", i);
                    jSONObject2.put("real_live_interaction_type", i2);
                    jSONObject2.put("reward_live_type", an.ix(zwVar));
                    jSONObject2.put("is_inner", z);
                    px np = zwVar.np();
                    if (np != null) {
                        jSONObject2.putOpt("saas_info", np.st());
                    }
                    iy ps = zwVar.ps();
                    if (ps != null) {
                        String ix = ps.ix();
                        if (ix.length() > 500) {
                            ix = ix.substring(0, 500);
                        }
                        jSONObject2.put("deep_link", ix);
                        if (!ix.startsWith("snssdk1128") && !ix.startsWith("snssdk2329") && tj == 1 && i4 != 0) {
                            i4 = 2;
                        }
                    }
                    jSONObject2.put("live_interaction_status", i4);
                    jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            });
        }
    }

    public static void st(final zw zwVar, String str, final int i) {
        st(zwVar, str, "qpon_join", new com.byazt.ao.st() { // from class: com.byazt.zc.k.28
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("join_status", i);
                    com.byazt.agh.st.st(jSONObject2, zwVar);
                    jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                } catch (Exception e) {
                    ax.st(e);
                }
            }
        });
    }

    public static void st(final int i, String str, final zw zwVar) {
        if (zwVar == null) {
            return;
        }
        st(zwVar, str, "saas_auth", new com.byazt.ao.st() { // from class: com.byazt.zc.k.32
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("saas_auth_status", i);
                px np = zwVar.np();
                if (np != null) {
                    jSONObject2.put("saas_auth_type", np.ix());
                }
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    public static void st(String str, zw zwVar) {
        if (zwVar == null) {
            return;
        }
        st(zwVar, str, "ec_mall_task", new com.byazt.ao.st() { // from class: com.byazt.zc.k.34
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("mall_reward_callback", 1);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    public static void st(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("isCanUseLocation", com.byazt.hv.dm.iy().f().st());
            jSONObject2.put("isCanUsePhoneState", com.byazt.hv.dm.iy().f().l());
            jSONObject2.put("isCanUseWifiState", com.byazt.hv.dm.iy().f().k());
            jSONObject2.put("isCanUseWriteExternal", com.byazt.hv.dm.iy().f().eb());
            jSONObject2.put("alist", com.byazt.hv.dm.iy().f().ix());
            jSONObject2.put("isCanUseAndroidId", com.byazt.hv.dm.iy().f().re());
            jSONObject2.put("isCanUsePermissionRecordAudio", com.byazt.hv.dm.iy().f().mi());
            if (com.byazt.hv.dm.iy().f().ek() != null && !com.byazt.hv.dm.iy().f().ek().isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry<String, Object> entry : com.byazt.hv.dm.iy().f().ek().entrySet()) {
                    jSONObject3.put(entry.getKey(), entry.getValue());
                }
                jSONObject2.put("update_privacyConfig", jSONObject3);
            }
            jSONObject.put("regulation_data", jSONObject2);
        } catch (JSONException unused) {
        }
    }
}
