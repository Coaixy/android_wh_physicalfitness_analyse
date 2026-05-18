package com.byazt.vmi;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.baidu.mobads.sdk.api.SplashAd;
import com.baidu.mobads.sdk.internal.d;
import com.byazt.hd.ax;
import com.byazt.vmi.k;
import com.byazt.vmi.re;
import com.byazt.ys.q;
import com.byazt.ys.qj;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.cdo.oaps.ad.OapsKey;
import com.heytap.msp.opos.sv.api.params.ErrorCode;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1186, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static int ix;
    public static int l;
    public static int st;

    public static void ix(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, int i, String str, long j, boolean z) {
        ix(lVar, ixVar, i, str, j, null, z);
    }

    public static void l() {
        k ix2 = k.ix();
        ix2.st("start_up");
        l.st(com.byazt.cm.ix.getContext(), ix2, (Map<String, Object>) null);
    }

    public static void st(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, int i, String str, long j, int i2, int i3, String str2) {
        com.byazt.og.l ix2;
        com.byazt.np.ix st2;
        k ix3 = k.ix();
        ix3.st("media_reward_verify").st("adn_preload", Integer.valueOf((lVar == null || !lVar.uh()) ? 0 : 1)).st("reason", Integer.valueOf(i2)).st("play_again", Integer.valueOf(i));
        if (i3 != 0 && i3 != 20000) {
            ix3.ix(i3).m(str2);
        }
        HashMap hashMap = new HashMap();
        boolean z = j >= 0;
        if (lVar != null && lVar.hp()) {
            hashMap.put("custom_adn_sample_ratio", Double.valueOf(q.l()));
            hashMap.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                hashMap.put("custom_adn_rec_time", Long.valueOf(j));
            }
        }
        if (ixVar != null && (ix2 = com.byazt.cm.ix.ix()) != null && (st2 = ix2.st(ixVar.q(), ixVar.f(), 101)) != null) {
            hashMap.put("reward_callback_type", Integer.valueOf(st2.gu()));
            hashMap.put("reward_start_time", Integer.valueOf(st2.zw()));
        }
        if (str != null) {
            ix3.st("sub_adn_name", str);
        }
        st(ix3, ixVar, (com.byazt.np.m) null, lVar, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix3, hashMap);
    }

    public static void ix(final com.byazt.esl.l lVar, final com.byazt.wf.ix ixVar, final int i, final String str, final long j, final String str2, final boolean z) {
        final k l2 = k.l();
        com.byazt.hd.lg.l().post(new Runnable() { // from class: com.byazt.vmi.re.12
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().ix(k.this, lVar, ixVar, i, str, j, str2, z);
            }
        });
    }

    public static void ix(final com.byazt.wf.ix ixVar, final int i) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.7
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, ixVar, i);
            }
        });
    }

    public static void ix() {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: ct1
            @Override // java.lang.Runnable
            public final void run() {
                re.st(k.this);
            }
        });
    }

    public static void ix(long j) {
        k ix2 = k.ix();
        ix2.st("sdk_backstage").st(j);
        HashMap hashMap = new HashMap();
        if (com.byazt.kn.st.st().v()) {
            if (com.byazt.kn.st.st().dm() > 0) {
                com.byazt.kn.st.st().st(st.l);
                hashMap.put("call_init_method_duration", Long.valueOf(com.byazt.kn.st.st().dm()));
            }
        } else if (com.byazt.kn.st.st().sl()) {
            hashMap.put("call_init_method_duration", Long.valueOf(com.byazt.kn.st.st().dm()));
        }
        hashMap.put("v3", qj.mi("v3"));
        hashMap.put("v1", qj.mi("v1"));
        hashMap.put("v2Enc_config", qj.mi("v2Enc_config"));
        hashMap.put("v4Enc_config", qj.mi("v4Enc_config"));
        hashMap.put("v2Enc_exchange", qj.mi("v2Enc_exchange"));
        hashMap.put("v4Enc_exchange", qj.mi("v4Enc_exchange"));
        hashMap.put("v2Enc_reward", qj.mi("v2Enc_reward"));
        hashMap.put("v4Enc_reward", qj.mi("v4Enc_reward"));
        hashMap.put("enable_label_return", Integer.valueOf(com.byazt.cm.ix.ix().uh() ? 1 : 0));
        hashMap.put("if_labelapi_call", Integer.valueOf(com.byazt.cm.st.v().st() ? 1 : 0));
        hashMap.put("adn_init_duration", com.byazt.de.eb.ix());
        com.byazt.tcp.eb.st(hashMap);
        JSONArray k = qj.k();
        if (k != null) {
            k.length();
            hashMap.put("sp_v3_bug", k);
        }
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, int i, String str, long j, boolean z) {
        st(lVar, ixVar, i, str, j, (String) null, z);
    }

    public static void st() {
        k ix2 = k.ix();
        ix2.st("mediation_sdk_init");
        HashMap hashMap = new HashMap();
        hashMap.put("call_init_time", Long.valueOf(com.byazt.ra.re.st));
        hashMap.put("call_init_csj_start_time", Long.valueOf(com.byazt.ra.re.ix));
        hashMap.put("call_init_csj_end_time", Long.valueOf(com.byazt.ra.re.l));
        hashMap.put("call_init_csj_duration", Long.valueOf(com.byazt.ra.re.ix - com.byazt.ra.re.st));
        hashMap.put("init_csj_duration", Long.valueOf(com.byazt.ra.re.l - com.byazt.ra.re.ix));
        hashMap.put("call_init_gromore_start_time", Long.valueOf(com.byazt.ra.re.k));
        hashMap.put("call_init_gromore_end_time", Long.valueOf(com.byazt.ra.re.eb));
        hashMap.put("call_init_gromore_duration", Long.valueOf(com.byazt.ra.re.k - com.byazt.ra.re.st));
        hashMap.put("init_gromore_duration", Long.valueOf(com.byazt.ra.re.eb - com.byazt.ra.re.k));
        hashMap.put("init_total_duration", Long.valueOf(com.byazt.ra.re.eb - com.byazt.ra.re.st));
        try {
            st(ix2, (com.byazt.wf.ix) null, (com.byazt.np.m) null, (com.byazt.esl.l) null, hashMap);
            l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public static void st(final com.byazt.esl.l lVar, final com.byazt.wf.ix ixVar, final int i, final String str, final long j, final String str2, final boolean z) {
        final k l2 = k.l();
        com.byazt.hd.lg.l().post(new Runnable() { // from class: com.byazt.vmi.re.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, lVar, ixVar, i, str, j, str2, z);
            }
        });
    }

    public static void st(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, String str) {
        k ix2 = k.ix();
        ix2.st("media_show_dislike").m(str);
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, (com.byazt.np.m) null, lVar, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, boolean z, int i) {
        st(lVar, ixVar, z, i, (Map<String, Object>) null);
    }

    public static void st(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, boolean z, int i, Map<String, Object> map) {
        k ix2 = k.ix();
        ix2.st("media_show").st("adn_preload", Integer.valueOf((lVar == null || !lVar.uh()) ? 0 : 1)).st("play_again", Integer.valueOf(i)).st("is_repeat", Integer.valueOf(z ? 1 : 0));
        HashMap hashMap = new HashMap();
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        st(ix2, ixVar, (com.byazt.np.m) null, lVar, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(List<com.byazt.esl.l> list, List<com.byazt.esl.l> list2, List<com.byazt.esl.l> list3, com.byazt.wf.ix ixVar, int i) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            arrayList.addAll(list);
        }
        if (list2 != null && list2.size() > 0) {
            arrayList.addAll(list2);
        }
        if (list3 != null && list3.size() > 0) {
            arrayList.addAll(list3);
        }
        int i2 = 0;
        com.byazt.esl.l lVar = arrayList.size() > 0 ? (com.byazt.esl.l) arrayList.get(0) : null;
        k ix2 = k.ix();
        ix2.st("media_show_is_ready");
        if (i == 0) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                loop0: while (true) {
                    z = false;
                    while (it.hasNext()) {
                        com.byazt.esl.l lVar2 = (com.byazt.esl.l) it.next();
                        if (lVar2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(SplashAd.KEY_BIDFAIL_ADN, lVar2.px());
                            jSONObject.put("type", com.byazt.esl.st.st(lVar2.h(), lVar2.tp()));
                            jSONObject.put("adnSlotId", lVar2.oy());
                            jSONObject.put("loadSort", lVar2.eg());
                            jSONObject.put("showSort", lVar2.qk());
                            if (ixVar != null) {
                                jSONObject.put("isReady", lVar2.vr(ixVar.q()) ? 1 : 0);
                            }
                            jSONObject.put("hasShown", lVar2.ja() ? 1 : 0);
                            if (lVar2.oc()) {
                                jSONObject.put("is_video_cache_success", lVar2.sj() ? 1 : 0);
                            }
                            jSONObject.put("mediationrit_req_type", lVar2.dm(ixVar != null ? ixVar.st() : null));
                            jSONObject.put("mediationrit_req_type_src", lVar2.lg(ixVar != null ? ixVar.st() : null));
                            jSONArray.put(jSONObject);
                            if (!z && ixVar != null) {
                                if (ixVar.f() == 5) {
                                    z = lVar2.vr(ixVar.q());
                                } else if (lVar2.vr(ixVar.q()) && !lVar2.ja()) {
                                    z = true;
                                }
                            }
                        }
                    }
                    break loop0;
                }
                if (!z) {
                    i2 = -1;
                }
                ix2.ix(i2);
                ix2.m(jSONArray.toString());
            } catch (JSONException e) {
                ax.st(e);
            }
        } else {
            ix2.ix(2);
            ix2.m(com.byazt.rc.st.st(i));
        }
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, (com.byazt.np.m) null, lVar, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(List<com.byazt.esl.l> list, com.byazt.wf.ix ixVar, int i) {
        com.byazt.esl.l lVar = (list == null || list.size() <= 0) ? null : list.get(0);
        k ix2 = k.ix();
        ix2.st("media_show_fail");
        if (i == 0) {
            ix2.ix(40052);
            if (lVar != null) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (com.byazt.esl.l lVar2 : list) {
                        if (lVar2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(SplashAd.KEY_BIDFAIL_ADN, lVar2.px());
                            jSONObject.put("type", com.byazt.esl.st.st(lVar2.h(), lVar2.tp()));
                            jSONObject.put("adnSlotId", lVar2.oy());
                            jSONObject.put("loadSort", lVar2.eg());
                            jSONObject.put("showSort", lVar2.qk());
                            if (ixVar != null) {
                                jSONObject.put("isReady", lVar2.vr(ixVar.q()) ? 1 : 0);
                            }
                            jSONObject.put("hasShown", lVar2.ja() ? 1 : 0);
                            jSONArray.put(jSONObject);
                        }
                    }
                    ix2.m(jSONArray.toString());
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        } else {
            ix2.ix(i);
            ix2.m(com.byazt.rc.st.st(i));
        }
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, (com.byazt.np.m) null, lVar, hashMap);
        ix2.st("is_video_cache_success", 0);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(com.byazt.wf.ix ixVar, int i) {
        k ix2 = k.ix();
        ix2.st("media_carousel_fail").ix(i).m(com.byazt.rc.st.st(i));
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, (com.byazt.np.m) null, (com.byazt.esl.l) null, hashMap);
        ix2.st("is_video_cache_success", 0);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(final int i, final int i2, final long j, final String str, final String str2) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.18
            @Override // java.lang.Runnable
            public void run() {
                k.this.st("rit_map_query").setResult(i2).st(j).eb(i);
                HashMap hashMap = new HashMap();
                if (!TextUtils.isEmpty(str)) {
                    k.this.dm(str);
                    hashMap.put("origin_rit", str);
                }
                if (!TextUtils.isEmpty(str2)) {
                    k.this.ix(str2);
                    hashMap.put(MediationConstant.KEY_GM_PRIME_RIT, str2);
                }
                l.st(com.byazt.cm.ix.getContext(), k.this, hashMap);
            }
        });
    }

    public static void st(final com.byazt.np.m mVar, final com.byazt.wf.ix ixVar, final String str, final boolean z, final int i, final int i2, final int i3, final int i4, final com.byazt.rc.st stVar, final long j, final boolean z2, final boolean z3) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.19
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, mVar, ixVar, str, z, i, i2, i3, i4, stVar, j, z2, z3, null);
            }
        });
    }

    public static void st(final com.byazt.np.m mVar, final com.byazt.wf.ix ixVar, final String str, final boolean z, final int i, final int i2, final int i3, final int i4, final com.byazt.rc.st stVar, final long j, final boolean z2, final boolean z3, final String str2) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.20
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, mVar, ixVar, str, z, i, i2, i3, i4, stVar, j, z2, z3, str2);
            }
        });
    }

    public static void st(com.byazt.np.m mVar, com.byazt.wf.ix ixVar, com.byazt.esl.l lVar, int i, String str) {
        k ix2 = k.ix();
        k st2 = ix2.st("bidding_info_invalid").ix(i).m(str).st(a.O, Integer.valueOf(ixVar != null ? ixVar.p() : 0));
        com.byazt.og.ix.st(com.byazt.cm.ix.ix());
        st2.st("grouping_params", com.byazt.og.ix.st(com.byazt.cm.st.v().g())).st("log_source", 2);
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, mVar, lVar, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(final com.byazt.esl.l lVar, final int i, final String str, final long j, final com.byazt.wf.ix ixVar, final int i2, final int i3, final int i4, final String str2, final long j2, final long j3) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.21
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, lVar, i, str, j, ixVar, i2, i3, i4, str2, j2, j3);
            }
        });
    }

    public static void st(final com.byazt.rc.st stVar, final com.byazt.wf.ix ixVar, final com.byazt.np.m mVar, final int i, final int i2, final int i3, final String str, final long j, final String str2, final String str3, final String str4, final long j2) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.22
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, stVar, ixVar, mVar, i, i2, i3, str, j, str2, str3, str4, j2);
            }
        });
    }

    public static void st(com.byazt.rc.st stVar, com.byazt.wf.ix ixVar, com.byazt.np.m mVar, int i, int i2, int i3, String str, long j) {
        k ix2 = k.ix();
        ix2.st("bidding_adm_load_fail").st(j).re(str).ix(stVar != null ? stVar.l : -1).m(stVar != null ? stVar.k : ErrorCode.ERROR_MSG_UNKNOWN_ERROR).st("adn_count", Integer.valueOf(i)).st("adn_preload", 0).st("mediationrit_req_type", Integer.valueOf(i2)).st("mediationrit_req_type_src", Integer.valueOf(i3));
        if (stVar instanceof com.byazt.irm.st) {
            ix2.ax = stVar.st;
            ix2.v = stVar.ix;
        }
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, mVar, (com.byazt.esl.l) null, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(@Nullable final com.byazt.wf.ix ixVar, final com.byazt.rc.st stVar, final String str) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.23
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, ixVar, stVar, str);
            }
        });
    }

    public static void st(final com.byazt.np.m mVar, final com.byazt.wf.ix ixVar, final int i, final int i2) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.24
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, mVar, ixVar, i, i2);
            }
        });
    }

    public static void st(final com.byazt.wf.ix ixVar, final String str, final boolean z, final String str2, final int i, final Map<String, Object> map) {
        if (ixVar != null) {
            com.byazt.fh.st.st().st(ixVar.st(), st.l);
        }
        final k l2 = k.l();
        final long currentTimeMillis = System.currentTimeMillis();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.2
            @Override // java.lang.Runnable
            public void run() {
                k.this.st(System.currentTimeMillis() - currentTimeMillis);
                com.byazt.vc.st.st().st(k.this, ixVar, str, z, str2, i, map);
            }
        });
    }

    public static void st(Map<String, Object> map, final com.byazt.wf.ix ixVar, final com.byazt.esl.l lVar, final long j, final int i, final int i2, final int i3, final String str, final int i4, final int i5, final com.byazt.np.ix ixVar2) {
        final JSONObject jSONObject;
        int i6;
        final k l2 = k.l();
        if (map != null) {
            int intValue = map.get("group_type") instanceof Integer ? ((Integer) map.get("group_type")).intValue() : 0;
            double doubleValue = map.get("ecpm") instanceof Double ? ((Double) map.get("ecpm")).doubleValue() : 0.0d;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("price_from", map.get("price_from"));
                jSONObject2.put("grout_type", intValue);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("target_ecpm_origin", doubleValue);
                jSONObject3.put("target_ecpm_upper", map.get("upper_cpm_x"));
                jSONObject2.put(OapsKey.KEY_PRICE, jSONObject3);
                if (map.get("price_source") != null) {
                    jSONObject2.put("price_source", map.get("price_source"));
                }
                int intValue2 = map.get("rule_in_use") instanceof Integer ? ((Integer) map.get("rule_in_use")).intValue() : 0;
                boolean booleanValue = map.get("has_serverBidding") instanceof Boolean ? ((Boolean) map.get("has_serverBidding")).booleanValue() : false;
                if (intValue != 3 && intValue != 4) {
                    i6 = 0;
                } else if (!booleanValue) {
                    i6 = 1;
                } else if (doubleValue == 0.0d) {
                    i6 = 2;
                } else if (intValue2 == 0) {
                    i6 = 5;
                } else {
                    i6 = (intValue != 4 || (map.get("serverBidding_timeout") instanceof Boolean ? ((Boolean) map.get("serverBidding_timeout")).booleanValue() : false)) ? 4 : 3;
                }
                jSONObject2.put("pos_state", i6);
                jSONObject2.put("rule_id", map.get("rule_id"));
                jSONObject2.put("rule_inuse", intValue2);
            } catch (JSONException unused) {
            }
            jSONObject = jSONObject2;
        } else {
            jSONObject = null;
        }
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.3
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, ixVar, lVar, j, i, i2, i3, str, i4, i5, ixVar2, jSONObject);
            }
        });
    }

    public static void st(final com.byazt.wf.ix ixVar, final com.byazt.esl.l lVar, final long j) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.4
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, ixVar, lVar, j);
            }
        });
    }

    public static void st(final com.byazt.wf.ix ixVar, final com.byazt.esl.l lVar, final com.byazt.np.m mVar) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.5
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, ixVar, lVar, mVar);
            }
        });
    }

    public static void st(final com.byazt.esl.l lVar, final com.byazt.wf.ix ixVar, final com.byazt.np.ix ixVar2, final long j, final String str, final boolean z, final int i, final boolean z2, final boolean z3) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.6
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, lVar, ixVar, ixVar2, j, str, z, i, z2, z3);
            }
        });
    }

    public static void st(final boolean z) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.8
            @Override // java.lang.Runnable
            public void run() {
                l2.st("get_config_start").st("reason", Integer.valueOf(z ? com.byazt.wp.st.st().eb("is_config_from_assert") ? 2 : 1 : 0));
                l.st(com.byazt.cm.ix.getContext(), l2, (Map<String, Object>) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void st(k kVar) {
        kVar.st("init_adn_splash_info_request");
        l.st(com.byazt.cm.ix.getContext(), kVar, (Map<String, Object>) null);
    }

    public static void st(final long j, final boolean z, final String str, final int i) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: et1
            @Override // java.lang.Runnable
            public final void run() {
                re.st(k.this, z, j, i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void st(k kVar, boolean z, long j, int i, String str) {
        kVar.st("init_adn_splash_info_result").st("result", Integer.valueOf(z ? 1 : 0)).st("duration", Long.valueOf(j));
        if (!z) {
            kVar.st("error_code", Integer.valueOf(i)).st(a.hnadst, str);
        }
        l.st(com.byazt.cm.ix.getContext(), kVar, (Map<String, Object>) null);
    }

    public static void st(long j) {
        String str;
        k ix2 = k.ix();
        ix2.st("sdk_init").l(j);
        qj re = com.byazt.wp.st.re();
        boolean eb = re.eb("check_unity3d");
        long k = re.k("check_unity3d_time");
        long currentTimeMillis = System.currentTimeMillis();
        if (eb && currentTimeMillis - k > 2592000000L) {
            try {
                Class.forName("com.unity3d.player.UnityPlayer");
                str = "unity_pure";
                try {
                    Class.forName("com.bytedance.android.NativeAdManager");
                    str = MediationConstant.ADN_UNITY;
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                str = null;
            }
            if (str != null) {
                ix2.st("develop_type", str);
            }
            re.st("check_unity3d", true);
            re.st("check_unity3d_time", currentTimeMillis);
        }
        HashMap hashMap = new HashMap();
        int k2 = com.byazt.kn.st.st().k();
        if (k2 > 0) {
            com.byazt.kn.st.st().eb();
            hashMap.put("discard_num", Integer.valueOf(k2));
        }
        hashMap.put("csj_plugin_version", com.byazt.eex.l.k());
        JSONObject eb2 = qj.eb();
        if (eb2 != null) {
            hashMap.put(d.f3596a, eb2);
        }
        qj.st(hashMap);
        qj.ix(hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.9
            @Override // java.lang.Runnable
            public void run() {
                k.this.st("callstack_dynamic");
                k.this.st("callstack_message", str);
                k.this.st("callstack_report_time", 1);
                l.st(com.byazt.cm.ix.getContext(), k.this, (Map<String, Object>) null);
            }
        });
    }

    public static void st(final com.byazt.esl.l lVar, final com.byazt.wf.ix ixVar, final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.10
            @Override // java.lang.Runnable
            public void run() {
                k.this.st("callstack_static").st("callstack_message", str).st("callstack_report_time", Integer.valueOf(i));
                HashMap hashMap = new HashMap();
                re.st(k.this, ixVar, (com.byazt.np.m) null, lVar, hashMap);
                l.st(com.byazt.cm.ix.getContext(), k.this, hashMap);
            }
        });
    }

    public static void st(long j, int i, int i2, long j2, JSONObject jSONObject, Map<String, Object> map) {
        k ix2 = k.ix();
        ix2.st("sdk_init_end");
        ix2.st(j);
        ix2.l(j2);
        ix2.st("adn_count", Integer.valueOf(i));
        HashMap hashMap = new HashMap();
        if (map != null && map.size() > 0) {
            hashMap.putAll(map);
        }
        hashMap.put("is_from_local_config", Integer.valueOf(i2));
        hashMap.put("adapter_version_list", com.byazt.ys.mi.st());
        if (jSONObject != null) {
            hashMap.put("local_init_time", jSONObject);
        }
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(int i, int i2, long j, boolean z, boolean z2, JSONObject jSONObject, long j2, JSONObject jSONObject2) {
        k ix2 = k.ix();
        boolean eb = com.byazt.wp.st.st().eb("is_config_from_assert");
        if (i != 1) {
            i = (z || (i == 0 && eb)) ? 2 : 0;
        }
        ix2.setResult(i).st(j).st("get_config_final").re(i2).ix(i2).st("transparent_params", com.byazt.cm.ix.ix().m());
        HashMap hashMap = new HashMap();
        com.byazt.az.k.st(z2, ix2, jSONObject, hashMap);
        if (jSONObject2 != null) {
            hashMap.put("cfg_handle_time", jSONObject2);
        }
        hashMap.put("config_size", Long.valueOf(j2));
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(final com.byazt.wf.ix ixVar, final JSONObject jSONObject) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.11
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, ixVar, jSONObject);
            }
        });
    }

    public static void st(final com.byazt.wf.ix ixVar, final com.byazt.ajx.ix ixVar2, final int i) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.13
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, ixVar, ixVar2, i);
            }
        });
    }

    public static void st(final com.byazt.esl.l lVar, final com.byazt.wf.ix ixVar, final List<com.byazt.esl.l> list, final List<com.byazt.esl.l> list2) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.14
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, lVar, ixVar, list, list2);
            }
        });
    }

    public static void st(final com.byazt.np.m mVar, final com.byazt.wf.ix ixVar, final String str) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.15
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, mVar, ixVar, str);
            }
        });
    }

    public static void st(final com.byazt.esl.l lVar, final com.byazt.wf.ix ixVar, final com.byazt.np.m mVar, final long j) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.16
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, lVar, ixVar, mVar, j);
            }
        });
    }

    public static void st(final com.byazt.esl.l lVar, final com.byazt.wf.ix ixVar, final com.byazt.np.m mVar) {
        final k l2 = k.l();
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.vmi.re.17
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vc.st.st().st(k.this, lVar, ixVar, mVar);
            }
        });
    }

    public static void st(com.byazt.wf.ix ixVar, String str) {
        k ix2 = k.ix();
        ix2.st("cache_cannot_use").st("cache_invalid_info", str);
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, (com.byazt.np.m) null, (com.byazt.esl.l) null, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(com.byazt.wf.ix ixVar, com.byazt.esl.l lVar, String str) {
        k ix2 = k.ix();
        ix2.st("rit_cache_cannot_use").st("cache_invalid_info", str);
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, (com.byazt.np.m) null, lVar, hashMap);
        ix2.st("mediationrit_req_type", 2);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(com.byazt.wf.ix ixVar) {
        k ix2 = k.ix();
        ix2.st("media_will_show");
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, (com.byazt.np.m) null, (com.byazt.esl.l) null, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, com.byazt.rc.st stVar, int i, int i2, String str, long j) {
        st(lVar, ixVar, stVar, i, i2, str, j, (String) null);
    }

    public static void st(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, com.byazt.rc.st stVar, int i, int i2, String str, long j, String str2) {
        k ix2 = k.ix();
        ix2.setResult(i).ix(stVar != null ? stVar.l : 0).m(stVar != null ? stVar.k : null).st("media_show_fail_listen").st("play_again", Integer.valueOf(i2));
        if (str != null) {
            ix2.st("sub_adn_name", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            ix2.st("callstack_message", str2);
        }
        HashMap hashMap = new HashMap();
        boolean z = j >= 0;
        if (lVar != null && lVar.hp()) {
            hashMap.put("custom_adn_sample_ratio", Double.valueOf(q.l()));
            hashMap.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                hashMap.put("custom_adn_rec_time", Long.valueOf(j));
            }
        }
        st(ix2, ixVar, (com.byazt.np.m) null, lVar, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, int i, int i2, int i3, String str) {
        k ix2 = k.ix();
        ix2.setResult(i2).st("media_show_after").st("play_again", Integer.valueOf(i3)).st("reason", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            ix2.st("callstack_message", str);
        }
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, (com.byazt.np.m) null, lVar, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    public static void st(String str, com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, com.byazt.np.m mVar, com.byazt.rc.st stVar) {
        k ix2 = k.ix();
        k m = ix2.ix(stVar != null ? stVar.st : 0).m(stVar != null ? stVar.ix : null);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        m.eb(str).st("custom_adn_init_fail");
        HashMap hashMap = new HashMap();
        st(ix2, ixVar, mVar, lVar, hashMap);
        l.st(com.byazt.cm.ix.getContext(), ix2, hashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void st(com.byazt.vmi.k r16, com.byazt.wf.ix r17, com.byazt.np.m r18, com.byazt.esl.l r19, java.util.Map<java.lang.String, java.lang.Object> r20) {
        /*
            Method dump skipped, instructions count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.vmi.re.st(com.byazt.vmi.k, com.byazt.wf.ix, com.byazt.np.m, com.byazt.esl.l, java.util.Map):void");
    }
}
