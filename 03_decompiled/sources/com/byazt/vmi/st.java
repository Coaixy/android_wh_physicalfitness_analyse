package com.byazt.vmi;

import android.text.TextUtils;
import com.byazt.nt.PluginConstants;
import com.byazt.ys.p;
import com.byazt.ys.qj;
import com.byazt.ys.x;
import com.byazt.ys.y;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1186, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.st.ix {
    public static final String l = UUID.randomUUID().toString();
    public final JSONObject ix;
    public final String st;

    public st(String str, JSONObject jSONObject) {
        this.st = str;
        this.ix = jSONObject;
    }

    private static void l(JSONObject jSONObject, k kVar) throws JSONException {
        if (jSONObject == null || kVar == null) {
            return;
        }
        if ("media_fill_fail".equals(kVar.st) || "media_fill".equals(kVar.st) || "bidding_adm_load".equals(kVar.st) || "bidding_adm_load_fail".equals(kVar.st) || "mediation_fill".equals(kVar.st) || "mediation_request_end".equals(kVar.st) || "mediation_video_cached".equals(kVar.st) || "get_config_final".equals(kVar.st) || "sdk_init_end".equals(kVar.st) || "sdk_backstage".equals(kVar.st) || "mediation_request".equals(kVar.st) || "rit_map_query".equals(kVar.st) || "return_bidding_result".equals(kVar.st)) {
            jSONObject.putOpt("duration", Long.valueOf(kVar.f));
        }
    }

    @Override // com.byazt.st.ix
    public long ix() {
        JSONObject jSONObject = this.ix;
        if (jSONObject != null) {
            JSONObject optJSONObject = jSONObject.has("params") ? this.ix.optJSONObject("params") : this.ix;
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("event_extra");
                if (!TextUtils.isEmpty(optString)) {
                    try {
                        return new JSONObject(optString).optLong("eventIndex");
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return 0L;
    }

    @Override // com.byazt.st.ix
    public JSONObject st(String str) {
        return this.ix;
    }

    public String toString() {
        return "AdEvent{localId='" + this.st + "', event=" + this.ix + '}';
    }

    @Override // com.byazt.st.ix
    public long st() {
        JSONObject jSONObject = this.ix;
        if (jSONObject != null) {
            JSONObject optJSONObject = jSONObject.has("params") ? this.ix.optJSONObject("params") : this.ix;
            if (optJSONObject != null) {
                return optJSONObject.optLong("timestamp");
            }
        }
        return 0L;
    }

    public static JSONObject st(k kVar, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("device_info", p.st());
            if (kVar != null) {
                jSONObject2.putOpt("type", kVar.st);
                jSONObject2.putOpt("link_id", kVar.ix);
                jSONObject2.putOpt(MediationConstant.EXTRA_ADN_NAME, kVar.l);
                jSONObject2.putOpt("ad_sdk_version", kVar.k);
                jSONObject2.putOpt("rit_cpm", kVar.mi);
                jSONObject2.putOpt("mediation_rit", kVar.re);
                jSONObject2.putOpt("adtype", Integer.valueOf(kVar.iy));
                jSONObject2.putOpt(a.hnadst, kVar.v);
                jSONObject2.putOpt("error_code", Integer.valueOf(kVar.ax));
                jSONObject2.putOpt("creative_id", kVar.sl);
                jSONObject2.putOpt("exchange_rate", kVar.jf);
                jSONObject2.putOpt("msdk_session_id", l);
                jSONObject2.putOpt("is_trusteeship_monetize", Integer.valueOf(com.byazt.cm.ix.ix().st()));
                String ix = com.byazt.dg.st.st().ix(com.byazt.cm.ix.ix().ax());
                if (ix != null) {
                    jSONObject2.putOpt("app_abtest", ix);
                }
                st(jSONObject2, kVar);
                l(jSONObject2, kVar);
                ix(kVar, jSONObject);
                if (!"total_load_fail".equalsIgnoreCase(kVar.st) && !"adapter_request_fail".equalsIgnoreCase(kVar.st)) {
                    jSONObject2.putOpt("req_id", TextUtils.isEmpty(kVar.eb) ? kVar.ix + BundleUtil.UNDERLINE_TAG + kVar.re : kVar.eb);
                }
                jSONObject2.putOpt("country", com.byazt.cm.ix.ix().lg());
                com.byazt.np.st st = com.byazt.cm.ix.ix().st(MediationConstant.ADN_PANGLE);
                if (st != null) {
                    jSONObject2.putOpt("app_id", st.ix());
                } else {
                    jSONObject2.putOpt("app_id", com.byazt.cm.st.v().sl());
                }
                long j = kVar.lg;
                if (j != 0) {
                    jSONObject2.putOpt("waterfall_id", Long.valueOf(j));
                }
                if (!TextUtils.isEmpty(kVar.m)) {
                    jSONObject2.putOpt("version", kVar.m);
                }
                Map<String, Object> map = kVar.i;
                if (map != null && map.size() > 0) {
                    for (String str : kVar.i.keySet()) {
                        Object obj = kVar.i.get(str);
                        if (!TextUtils.isEmpty(str) && obj != null) {
                            jSONObject2.putOpt(str, obj);
                        }
                    }
                }
            }
            jSONObject2.putOpt("event_extra", jSONObject != null ? jSONObject.toString() : null);
            jSONObject2.putOpt("app_version", y.l());
            jSONObject2.putOpt("conn_type", Integer.valueOf(x.eb()));
            ix(jSONObject2, kVar);
            jSONObject2.putOpt("mediation_sdk_version", com.byazt.esl.ix.ix());
            jSONObject2.putOpt(PluginConstants.KEY_PLUGIN_VERSION, com.byazt.esl.ix.k());
            try {
                jSONObject2.put("device_score", Double.parseDouble(com.byazt.ad.st.st().st("DeviceRate", "bytebench_value")));
            } catch (NumberFormatException unused) {
                jSONObject2.put("device_score", -1);
            }
        } catch (Throwable th) {
            try {
                st(jSONObject2, th, kVar);
            } catch (Throwable unused2) {
            }
        }
        return jSONObject2;
    }

    private static void ix(JSONObject jSONObject, k kVar) throws JSONException {
        if (jSONObject == null || kVar == null) {
            jSONObject.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
            return;
        }
        if (TextUtils.equals(kVar.st, "sdk_init")) {
            jSONObject.putOpt("timestamp", Long.valueOf(com.byazt.mjm.m.ix()));
            return;
        }
        if (TextUtils.equals(kVar.st, "start_up")) {
            jSONObject.putOpt("timestamp", Long.valueOf(com.byazt.mjm.m.l()));
        } else if (kVar.st() != -1) {
            jSONObject.putOpt("timestamp", Long.valueOf(kVar.st()));
        } else {
            jSONObject.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
        }
    }

    public String l() {
        if (TextUtils.isEmpty(this.st) || this.ix == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("localId", this.st);
            jSONObject.putOpt("event", this.ix);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    private static void ix(k kVar, JSONObject jSONObject) {
        if (kVar != null) {
            if ("media_request".equals(kVar.st) || "media_fill".equals(kVar.st) || "media_fill_fail".equals(kVar.st) || "get_bidding_adm_to_adn".equals(kVar.st) || "bidding_adm_load".equals(kVar.st) || "bidding_adm_load_fail".equals(kVar.st) || "bidding_win_event".equals(kVar.st) || "media_show_is_ready".equals(kVar.st) || "media_will_show".equals(kVar.st) || "media_show".equals(kVar.st) || "media_show_fail".equals(kVar.st) || "media_show_listen".equals(kVar.st) || "media_show_fail_listen".equals(kVar.st) || "media_click_listen".equals(kVar.st) || "sdk_init".equals(kVar.st) || "sdk_init_end".equals(kVar.st) || "get_config_start".equals(kVar.st) || "get_config_final".equals(kVar.st) || "mediation_request".equals(kVar.st) || "mediation_fill".equals(kVar.st) || "mediation_request_end".equals(kVar.st) || "total_load_fail".equals(kVar.st)) {
                kVar.st("grouping_params", com.byazt.og.ix.st(com.byazt.cm.st.v().g()));
                JSONObject ix = com.byazt.og.ix.ix(com.byazt.cm.st.v().g());
                if (ix != null) {
                    kVar.st("user_defined_grouping_params", ix.toString());
                } else {
                    kVar.st("user_defined_grouping_params", null);
                }
                com.byazt.az.k.st(kVar.dm, kVar.st, kVar.iy, jSONObject);
            }
        }
    }

    private static void st(JSONObject jSONObject, k kVar) throws JSONException {
        if (jSONObject == null || kVar == null) {
            return;
        }
        int i = kVar.q;
        if (i != -1) {
            jSONObject.putOpt("result", Integer.valueOf(i));
        }
        int i2 = kVar.g;
        if (i2 != -1) {
            jSONObject.putOpt("status_code", Integer.valueOf(i2));
        }
        String str = kVar.e;
        if (str != null) {
            jSONObject.putOpt("show_sort", str);
        }
        String str2 = kVar.ek;
        if (str2 != null) {
            jSONObject.putOpt("load_sort", str2);
        }
        String str3 = kVar.t;
        if (str3 != null) {
            jSONObject.putOpt("req_bidding_type", str3);
        }
        jSONObject.putOpt(MediationConstant.KEY_GM_PRIME_RIT, kVar.dm);
    }

    private static void st(JSONObject jSONObject, Throwable th, k kVar) throws JSONException {
        if (jSONObject != null && th != null) {
            String optString = jSONObject.optString("event_extra");
            if (!TextUtils.isEmpty(optString)) {
                JSONObject jSONObject2 = new JSONObject(optString);
                jSONObject2.putOpt("err_msg_comm", th.toString());
                jSONObject.putOpt("event_extra", jSONObject2.toString());
            }
        }
        if (kVar == null || th == null) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.putOpt("comm_eventId", kVar.i.get(a.v));
        jSONObject3.putOpt("err_msg_comm", th.toString());
        qj.st(jSONObject3);
    }
}
