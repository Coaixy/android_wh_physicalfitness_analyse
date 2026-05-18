package com.byazt.vc;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.esl.l;
import com.byazt.hd.ax;
import com.byazt.np.m;
import com.byazt.orw.eb;
import com.byazt.vmi.dm;
import com.byazt.vmi.k;
import com.byazt.vmi.re;
import com.byazt.wf.ix;
import com.byazt.ys.q;
import com.byazt.ys.z;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.heytap.msp.opos.sv.api.params.ErrorCode;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.QbSdk;
import com.umeng.analytics.pro.bm;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1571, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st st;

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void ix(final k kVar, final l lVar, final ix ixVar, final int i, final String str, final long j, final String str2, final boolean z) {
        eb.k(new Runnable() { // from class: com.byazt.vc.st.2
            @Override // java.lang.Runnable
            public void run() {
                l lVar2 = lVar;
                kVar.st("media_click_listen").st("adn_preload", Integer.valueOf((lVar2 == null || !lVar2.uh()) ? 0 : 1)).st("play_again", Integer.valueOf(i)).st("is_repeat", Integer.valueOf(z ? 1 : 0));
                String str3 = str;
                if (str3 != null) {
                    kVar.st("sub_adn_name", str3);
                }
                if (!TextUtils.isEmpty(str2)) {
                    kVar.st("callstack_message", str2);
                }
                HashMap hashMap = new HashMap();
                boolean z2 = j >= 0;
                l lVar3 = lVar;
                if (lVar3 != null && lVar3.hp()) {
                    hashMap.put("custom_adn_sample_ratio", Double.valueOf(q.l()));
                    hashMap.put("custom_adn_sample_ratio_result", Boolean.valueOf(z2));
                    if (z2) {
                        hashMap.put("custom_adn_rec_time", Long.valueOf(j));
                    }
                }
                l lVar4 = lVar;
                if (lVar4 != null && !TextUtils.isEmpty(lVar4.ce())) {
                    com.byazt.vph.st.st(hashMap, lVar.ce());
                }
                re.st(kVar, ixVar, (m) null, lVar, hashMap);
                com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
            }
        });
    }

    private static void ix(k kVar) {
        kVar.st("block_pacing", "-1");
        kVar.st("rit_adn_show_rule_id", "-1");
        kVar.st("block_show_count", "-1");
    }

    public void st(k kVar, ix ixVar, String str, boolean z, String str2, int i, Map<String, Object> map) {
        String str3;
        if (i > 0) {
            str3 = com.byazt.rc.st.st(i);
        } else {
            str3 = "";
            i = 0;
        }
        kVar.st("mediation_request").st("server_bidding_extra", str2).st("mediation_req_type", Integer.valueOf(i != 0 ? z ? 2 : 3 : !z ? 1 : 0)).st(a.O, Integer.valueOf(ixVar != null ? ixVar.p() : 0)).ix(i).m(str3);
        HashMap hashMap = new HashMap();
        if (map != null && map.size() > 0) {
            hashMap.putAll(map);
        }
        if (ixVar != null && ixVar.l() == 5) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("parallel_num", com.byazt.hxk.k.st().l());
                jSONObject.put(bm.aY, com.byazt.hxk.k.st().k());
                jSONObject.put("primerit_list", com.byazt.hxk.k.st().ix());
                hashMap.put("preload_info", jSONObject);
            } catch (JSONException e) {
                ax.st(e);
            }
        }
        if (ixVar != null && ixVar.f() == 3) {
            if (com.byazt.kn.st.st().v()) {
                hashMap.put("init_splash_request_duration", Long.valueOf(com.byazt.kn.st.st().lg()));
            } else if (com.byazt.kn.st.st().sl()) {
                hashMap.put("init_splash_request_duration", Long.valueOf(com.byazt.kn.st.st().lg()));
            }
        }
        if (ixVar != null && ixVar.ut() != null && !ixVar.ut().isEmpty()) {
            hashMap.putAll(ixVar.ut());
        }
        hashMap.put("csj_plugin_version", com.byazt.eex.l.k());
        re.st(kVar, ixVar, (m) null, (l) null, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, l lVar, ix ixVar, com.byazt.np.ix ixVar2, long j, String str, boolean z, int i, boolean z2, boolean z3) {
        kVar.st("mediation_fill").st(j).st("server_bidding_extra", str).st("mediation_req_type", Integer.valueOf(!z ? 1 : 0)).st(a.O, Integer.valueOf(i)).ix(0).m("");
        HashMap hashMap = new HashMap();
        if (ixVar != null && ixVar.f() == 3) {
            if (com.byazt.kn.st.st().v()) {
                com.byazt.kn.st.st().st(com.byazt.vmi.st.l);
                hashMap.put("init_splash_fill_duration", Long.valueOf(com.byazt.kn.st.st().m()));
            } else if (com.byazt.kn.st.st().sl()) {
                hashMap.put("init_splash_fill_duration", Long.valueOf(com.byazt.kn.st.st().m()));
            }
        }
        re.st(kVar, ixVar, (m) null, lVar, hashMap);
        hashMap.put("timeout_req", Integer.valueOf(z2 ? 1 : 0));
        hashMap.put("is_callback", Integer.valueOf(z3 ? 1 : 0));
        if (ixVar != null && ixVar.ut() != null && !ixVar.ut().isEmpty()) {
            hashMap.putAll(ixVar.ut());
        }
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, ix ixVar, l lVar, long j, int i, int i2, int i3, String str, int i4, int i5, com.byazt.np.ix ixVar2, JSONObject jSONObject) {
        JSONObject lg;
        kVar.st("mediation_request_end").st(j).st(a.O, Integer.valueOf(i4)).st("reason", Integer.valueOf(i5)).ix(i3);
        HashMap hashMap = new HashMap();
        re.st(kVar, ixVar, (m) null, lVar, hashMap);
        hashMap.put("requested_adn_count", Integer.valueOf(i));
        hashMap.put("requested_level_count", Integer.valueOf(i2));
        if (jSONObject != null) {
            hashMap.put("auto_detail", jSONObject);
        }
        if (ixVar2 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("layer_time_rate", String.format(Locale.getDefault(), "%.2f", Double.valueOf(ixVar2.k())));
                jSONObject2.putOpt("req_interval", Long.valueOf(ixVar2.re()));
                jSONObject2.putOpt("total_time_rate", String.format(Locale.getDefault(), "%.2f", Double.valueOf(ixVar2.eb())));
                hashMap.put("preload_req", jSONObject2);
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        if (ixVar != null && (lg = ixVar.lg()) != null) {
            hashMap.put("behavior", lg);
        }
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, @Nullable ix ixVar, com.byazt.rc.st stVar, String str) {
        JSONObject lg;
        kVar.st("total_load_fail").st("server_bidding_extra", str);
        int i = stVar.st;
        if (i == 10003) {
            kVar.ix(10010).m("延长瀑布流总超时时长或者缩短层超时并添加兜底代码位");
            st(kVar);
        } else if (i == 810085) {
            kVar.ix(i).m(stVar.ix);
            st(kVar);
        } else if (stVar instanceof com.byazt.irm.l) {
            com.byazt.irm.l lVar = (com.byazt.irm.l) stVar;
            kVar.ix(i).m(stVar.ix);
            kVar.st("block_pacing", lVar.st());
            kVar.st("waterfall_show_rule_id", lVar.ix());
        } else if (stVar instanceof com.byazt.irm.ix) {
            com.byazt.irm.ix ixVar2 = (com.byazt.irm.ix) stVar;
            kVar.ix(i).m(stVar.ix);
            kVar.st("block_show_count", ixVar2.st());
            kVar.st("waterfall_show_rule_id", ixVar2.ix());
        } else if (stVar instanceof com.byazt.irm.st) {
            kVar.ix(i).m(stVar.ix);
            st(kVar);
        } else {
            kVar.ix(10086).m("Ad load fail all loadsorts! ");
            st(kVar);
        }
        HashMap hashMap = new HashMap();
        if (ixVar != null && (lg = ixVar.lg()) != null) {
            hashMap.put("behavior", lg);
        }
        if (ixVar != null && ixVar.ut() != null && !ixVar.ut().isEmpty()) {
            hashMap.putAll(ixVar.ut());
        }
        kVar.st(a.O, Integer.valueOf(ixVar != null ? ixVar.p() : 0));
        re.st(kVar, ixVar, (m) null, (l) null, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, m mVar, ix ixVar, String str, boolean z, int i, int i2, int i3, int i4, com.byazt.rc.st stVar, long j, boolean z2, boolean z3, String str2) {
        int l;
        if ((stVar instanceof com.byazt.irm.l) || (stVar instanceof com.byazt.irm.ix) || (stVar instanceof com.byazt.irm.st)) {
            kVar.ix(stVar.st).m(stVar.ix);
        }
        kVar.st("media_request").re(str).st(a.O, Integer.valueOf(ixVar != null ? ixVar.p() : 0)).st("adn_count", Integer.valueOf(i2)).st("mediationrit_req_type", Integer.valueOf(i3)).st("mediationrit_req_type_src", Integer.valueOf(i4)).st("mediation_req_type", Integer.valueOf(!z ? 1 : 0)).st("media_req_type", Integer.valueOf(i));
        HashMap hashMap = new HashMap();
        hashMap.put("timeout_req", Integer.valueOf(z2 ? 1 : 0));
        hashMap.put("is_callback", Integer.valueOf(z3 ? 1 : 0));
        if (ixVar != null && ixVar.ja() && !TextUtils.isEmpty(str2)) {
            hashMap.put("origin_link_id", str2);
        }
        if (ixVar != null && ixVar.by() != null && mVar != null && MediationConstant.ADN_PANGLE.equals(mVar.ek()) && mVar.t() == 5 && (l = ixVar.by().l()) == 1) {
            hashMap.put("support_render_control", Integer.valueOf(l));
        }
        if (j != -1) {
            hashMap.put(f.p, Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        re.st(kVar, ixVar, mVar, (l) null, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, l lVar, int i, String str, long j, ix ixVar, int i2, int i3, int i4, String str2, long j2, long j3) {
        kVar.st("media_fill").st(j).ix(i).m(str).st("adn_count", Integer.valueOf(i2)).st("adn_preload", Integer.valueOf((lVar == null || !lVar.uh()) ? 0 : 1)).st(a.O, Integer.valueOf(i3));
        kVar.st("fill_type", Integer.valueOf(i4));
        if (str2 != null) {
            kVar.st("sub_adn_name", str2);
        }
        HashMap hashMap = new HashMap();
        boolean z = j2 >= 0;
        if (lVar != null && lVar.hp()) {
            hashMap.put("custom_adn_sample_ratio", Double.valueOf(q.l()));
            hashMap.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                hashMap.put("custom_adn_rec_time", Long.valueOf(j2));
            }
        }
        if (j3 != -1) {
            hashMap.put(f.q, Long.valueOf(j3));
        }
        if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px()) && lVar.h() == 5 && lVar.c() == 1) {
            hashMap.put("if_to_express", Integer.valueOf(lVar.c()));
        }
        if (com.byazt.cm.ix.ix().a() && lVar != null && 5 == lVar.h()) {
            kVar.st("ex_info", dm.st().st(lVar));
        }
        Long st2 = st(lVar);
        if (st2 != null) {
            kVar.st(ba.D, String.valueOf(st2));
        }
        re.st(kVar, ixVar, (m) null, lVar, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    private Long st(l lVar) {
        Map<String, Object> jz;
        if (lVar == null || (jz = lVar.jz()) == null || !(jz.get("creative_id") instanceof Long)) {
            return null;
        }
        return (Long) jz.get("creative_id");
    }

    public void st(k kVar, com.byazt.rc.st stVar, ix ixVar, m mVar, int i, int i2, int i3, String str, long j, String str2, String str3, String str4, long j2) {
        if (stVar instanceof com.byazt.irm.l) {
            com.byazt.irm.l lVar = (com.byazt.irm.l) stVar;
            kVar.ix(stVar.st).m(stVar.ix);
            kVar.st("block_pacing", lVar.st());
            kVar.st("adn_rit_show_rule_id", lVar.ix());
        } else if (stVar instanceof com.byazt.irm.ix) {
            com.byazt.irm.ix ixVar2 = (com.byazt.irm.ix) stVar;
            kVar.ix(stVar.st).m(stVar.ix);
            kVar.st("block_show_count", ixVar2.st());
            kVar.st("adn_rit_show_rule_id", ixVar2.ix());
        } else if (stVar instanceof com.byazt.irm.st) {
            kVar.ix(stVar.st);
            kVar.m(stVar.ix);
            ix(kVar);
        } else {
            kVar.ix(stVar != null ? stVar.l : -1).m(stVar != null ? stVar.k : ErrorCode.ERROR_MSG_UNKNOWN_ERROR);
            ix(kVar);
        }
        kVar.st("media_fill_fail").st(j).re(str).st("adn_count", Integer.valueOf(i)).st("adn_preload", 0).st("mediationrit_req_type", Integer.valueOf(i2)).st("mediationrit_req_type_src", Integer.valueOf(i3));
        HashMap hashMap = new HashMap();
        Object st2 = stVar.st("is_dex_adapter");
        if (st2 != null) {
            hashMap.put("is_dex_adapter", st2);
        }
        boolean z = j2 >= 0;
        if (mVar != null && mVar.j()) {
            hashMap.put("custom_adn_sample_ratio", Double.valueOf(q.l()));
            hashMap.put("custom_adn_sample_ratio_result", Boolean.valueOf(z));
            if (z) {
                hashMap.put("custom_adn_rec_time", Long.valueOf(j2));
            }
        }
        re.st(kVar, ixVar, mVar, (l) null, hashMap);
        if (!TextUtils.isEmpty(str2)) {
            kVar.lg(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            kVar.st("level_tag", str3);
        }
        if (str4 != null) {
            kVar.st("sub_adn_name", str4);
        }
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, m mVar, ix ixVar, int i, int i2) {
        kVar.st("adapter_request_fail").st(0L).re((String) null).ix(QbSdk.EXTENSION_INIT_FAILURE).m("adapter create fail !").st("mediationrit_req_type", Integer.valueOf(i)).st("mediationrit_req_type_src", Integer.valueOf(i2));
        HashMap hashMap = new HashMap();
        re.st(kVar, ixVar, mVar, (l) null, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, ix ixVar, int i) {
        kVar.st("get_config_error").ix(i);
        HashMap hashMap = new HashMap();
        re.st(kVar, ixVar, (m) null, (l) null, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, l lVar, ix ixVar, List<l> list, List<l> list2) {
        Iterator<l> it;
        HashMap hashMap;
        Iterator<l> it2;
        kVar.st("bidding_win_event");
        HashMap hashMap2 = new HashMap();
        re.st(kVar, ixVar, (m) null, lVar, hashMap2);
        JSONArray jSONArray = new JSONArray();
        if (!z.st(list)) {
            Iterator<l> it3 = list.iterator();
            while (it3.hasNext()) {
                l next = it3.next();
                if (next != null) {
                    it2 = it3;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        hashMap = hashMap2;
                        try {
                            jSONObject.putOpt("mediation_rit", next.oy());
                            jSONObject.putOpt(MediationConstant.EXTRA_ADN_NAME, next.px());
                            jSONObject.putOpt("load_sort", Integer.valueOf(next.eg()));
                            jSONObject.putOpt("show_sort", Integer.valueOf(next.qk()));
                            jSONObject.putOpt("exchange_rate", next.sp());
                            jSONObject.putOpt("rit_cpm", Double.valueOf(next.w()));
                            jSONObject.putOpt("m_aid", next.j());
                            jSONObject.putOpt("req_bidding_type", Integer.valueOf(next.od()));
                            jSONObject.putOpt("win_state", 1);
                            jSONObject.putOpt("ad_extra", next.yq());
                            jSONObject.putOpt("win_callback", next.ut());
                            jSONObject.putOpt("loss_callback", next.by());
                            if (next.co()) {
                                jSONObject.putOpt("pricing_type", Integer.valueOf(next.y()));
                            }
                            jSONArray.put(jSONObject);
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        hashMap = hashMap2;
                    }
                } else {
                    hashMap = hashMap2;
                    it2 = it3;
                }
                it3 = it2;
                hashMap2 = hashMap;
            }
        }
        HashMap hashMap3 = hashMap2;
        if (!z.st(list2)) {
            Iterator<l> it4 = list2.iterator();
            while (it4.hasNext()) {
                l next2 = it4.next();
                if (next2 != null) {
                    it = it4;
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONArray jSONArray2 = jSONArray;
                        try {
                            jSONObject2.putOpt("mediation_rit", next2.oy());
                            jSONObject2.putOpt(MediationConstant.EXTRA_ADN_NAME, next2.px());
                            jSONObject2.putOpt("load_sort", Integer.valueOf(next2.eg()));
                            jSONObject2.putOpt("show_sort", Integer.valueOf(next2.qk()));
                            jSONObject2.putOpt("exchange_rate", next2.sp());
                            jSONObject2.putOpt("rit_cpm", Double.valueOf(next2.w()));
                            jSONObject2.putOpt("m_aid", next2.j());
                            jSONObject2.putOpt("req_bidding_type", Integer.valueOf(next2.od()));
                            jSONObject2.putOpt("win_state", 0);
                            jSONObject2.putOpt("ad_extra", next2.yq());
                            jSONObject2.putOpt("win_callback", next2.ut());
                            jSONObject2.putOpt("loss_callback", next2.by());
                            if (next2.co()) {
                                jSONObject2.putOpt("pricing_type", Integer.valueOf(next2.y()));
                            }
                            jSONArray = jSONArray2;
                            jSONArray.put(jSONObject2);
                        } catch (Exception unused3) {
                            jSONArray = jSONArray2;
                        }
                    } catch (Exception unused4) {
                    }
                } else {
                    it = it4;
                }
                it4 = it;
            }
        }
        hashMap3.put("others", jSONArray);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap3);
    }

    public void st(k kVar, ix ixVar, JSONObject jSONObject) {
        kVar.st("start_bidding_request").st(2).st(a.O, Integer.valueOf(ixVar != null ? ixVar.p() : 0));
        HashMap hashMap = new HashMap();
        if (jSONObject != null) {
            hashMap.put("token_time", jSONObject);
        }
        re.st(kVar, ixVar, (m) null, (l) null, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, ix ixVar, com.byazt.ajx.ix ixVar2, int i) {
        if (ixVar2 == null) {
            return;
        }
        k result = kVar.st("return_bidding_result").st(ixVar2.mi).setResult(ixVar2.re);
        com.byazt.rc.st stVar = ixVar2.dm;
        k ix = result.ix(stVar == null ? 0 : stVar.st);
        com.byazt.rc.st stVar2 = ixVar2.dm;
        ix.m(stVar2 == null ? "" : stVar2.ix).st(2).st("fill_type", Integer.valueOf(i)).st("server_bidding_extra", ixVar2.k).st(a.O, Integer.valueOf(ixVar2.lg));
        HashMap hashMap = new HashMap();
        com.byazt.az.k.st(ixVar2.m, ixVar2.st, hashMap);
        JSONObject jSONObject = ixVar2.v;
        if (jSONObject != null) {
            hashMap.put("token_time", jSONObject);
        }
        re.st(kVar, ixVar, (m) null, (l) null, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, m mVar, ix ixVar, String str) {
        kVar.st("get_bidding_adm_to_adn").re(str);
        HashMap hashMap = new HashMap();
        re.st(kVar, ixVar, mVar, (l) null, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, l lVar, ix ixVar, m mVar, long j) {
        kVar.st("bidding_adm_load").st(j);
        HashMap hashMap = new HashMap();
        if (com.byazt.cm.ix.ix().a() && lVar != null && 5 == lVar.h()) {
            kVar.st("ex_info", dm.st().st(lVar));
        }
        re.st(kVar, ixVar, mVar, lVar, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, l lVar, ix ixVar, m mVar) {
        kVar.st("bidding_adm_cache");
        HashMap hashMap = new HashMap();
        re.st(kVar, ixVar, mVar, lVar, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, ix ixVar, l lVar, m mVar) {
        kVar.st("media_cache_success");
        HashMap hashMap = new HashMap();
        re.st(kVar, ixVar, mVar, lVar, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(k kVar, ix ixVar, l lVar, long j) {
        kVar.st("mediation_video_cached").st(j);
        HashMap hashMap = new HashMap();
        re.st(kVar, ixVar, (m) null, lVar, hashMap);
        com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
    }

    public void st(final k kVar, final l lVar, final ix ixVar, final int i, final String str, final long j, final String str2, final boolean z) {
        eb.k(new Runnable() { // from class: com.byazt.vc.st.1
            @Override // java.lang.Runnable
            public void run() {
                l lVar2 = lVar;
                kVar.st("media_show_listen").st("adn_preload", Integer.valueOf((lVar2 == null || !lVar2.uh()) ? 0 : 1)).st("play_again", Integer.valueOf(i)).st("is_repeat", Integer.valueOf(z ? 1 : 0));
                String str3 = str;
                if (str3 != null) {
                    kVar.st("sub_adn_name", str3);
                }
                if (!TextUtils.isEmpty(str2)) {
                    kVar.st("callstack_message", str2);
                }
                HashMap hashMap = new HashMap();
                hashMap.put("enable_label_return", Integer.valueOf(com.byazt.cm.ix.ix().uh() ? 1 : 0));
                hashMap.put("if_labelapi_call", Integer.valueOf(com.byazt.cm.st.v().st() ? 1 : 0));
                com.byazt.wq.l.st(lVar, ixVar, hashMap);
                boolean z2 = j >= 0;
                l lVar3 = lVar;
                if (lVar3 != null && lVar3.hp()) {
                    hashMap.put("custom_adn_sample_ratio", Double.valueOf(q.l()));
                    hashMap.put("custom_adn_sample_ratio_result", Boolean.valueOf(z2));
                    if (z2) {
                        hashMap.put("custom_adn_rec_time", Long.valueOf(j));
                    }
                }
                l lVar4 = lVar;
                if (lVar4 != null && !TextUtils.isEmpty(lVar4.ce())) {
                    com.byazt.vph.st.st(hashMap, lVar.ce());
                }
                re.st(kVar, ixVar, (m) null, lVar, hashMap);
                com.byazt.vmi.l.st(com.byazt.cm.ix.getContext(), kVar, hashMap);
            }
        });
    }

    private static void st(k kVar) {
        kVar.st("block_pacing", "-1");
        kVar.st("waterfall_show_rule_id", "-1");
        kVar.st("block_show_count", "-1");
    }
}
