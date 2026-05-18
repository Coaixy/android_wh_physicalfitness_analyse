package com.byazt.cg;

import android.text.TextUtils;
import com.byazt.dn.re;
import com.byazt.ds.eb;
import com.byazt.ds.k;
import com.byazt.eb.re;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.iv.vr;
import com.byazt.kl.v;
import com.byazt.rd.ix;
import com.byazt.tmb.zw;
import com.byazt.we.ix;
import com.byazt.yk.l;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 741, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static String dm;
    public static long eb;
    public static String mi;
    public static long re;
    public static AtomicInteger st = new AtomicInteger(0);
    public static l ix = null;
    public static int l = -1;
    public static int k = -1;

    @com.byazt.od.st(st = {0, 1, 741, 200})
    /* renamed from: com.byazt.cg.st$3, reason: invalid class name */
    public static class AnonymousClass3 implements com.byazt.ds.l {
        public final /* synthetic */ JSONArray st;

        public AnonymousClass3(JSONArray jSONArray) {
            this.st = jSONArray;
        }

        @Override // com.byazt.ds.l
        public void st(com.byazt.rd.st stVar) {
            stVar.st(new k() { // from class: com.byazt.cg.st.3.1
                @Override // com.byazt.ds.k
                public eb ix() {
                    return new eb() { // from class: com.byazt.cg.st.3.1.1
                        @Override // com.byazt.ds.eb
                        public void ix(com.byazt.rd.st stVar2, Map<String, Object> map) {
                            try {
                                String st = stVar2.mi().st();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("event", st);
                                jSONObject.put("status", false);
                                AnonymousClass3.this.st.put(jSONObject);
                            } catch (JSONException e) {
                                ax.st(e);
                            }
                        }

                        @Override // com.byazt.ds.eb
                        public void st(com.byazt.rd.st stVar2, Map<String, Object> map) {
                            try {
                                String st = stVar2.mi().st();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("event", st);
                                jSONObject.put("status", true);
                                AnonymousClass3.this.st.put(jSONObject);
                            } catch (JSONException e) {
                                ax.st(e);
                            }
                        }
                    };
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static l m() {
        if (ix == null) {
            ix = vr.st(com.byazt.kb.k.st("uchain_data"));
        }
        return ix;
    }

    private static void sl() {
        String br;
        String po;
        JSONObject ix2;
        l = -1;
        v ix3 = jf.ix();
        if (ix3 != null && (ix2 = ix((br = ix3.br()), (po = ix3.po()))) != null && ix2.length() > 0) {
            k = 2;
            mi = br;
            dm = po;
            long currentTimeMillis = System.currentTimeMillis() - re;
            eb = currentTimeMillis;
            ix(l, k, currentTimeMillis);
            ix(ix2);
            return;
        }
        JSONObject st2 = st();
        if (st2 == null || st2.length() <= 0) {
            st.set(3);
            ix(l, k, eb);
            return;
        }
        k = 0;
        dm = "uc_dsl/uc_dsl.bin";
        long currentTimeMillis2 = System.currentTimeMillis() - re;
        eb = currentTimeMillis2;
        ix(l, k, currentTimeMillis2);
        ix(st2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void v() {
        l = 100008;
        long currentTimeMillis = System.currentTimeMillis() - re;
        eb = currentTimeMillis;
        ix(l, k, currentTimeMillis);
        sl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            jSONObject = st();
        }
        if (jSONObject != null && jSONObject.length() > 0) {
            JSONObject optJSONObject = jSONObject.optJSONObject("event_template");
            if (optJSONObject != null && optJSONObject.length() > 0) {
                ix.INSTANCE.st(optJSONObject);
                st.set(2);
                return;
            } else {
                st.set(3);
                return;
            }
        }
        st.set(3);
    }

    public static void st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str = "21ea2d6d4f321553dd684e6b864bf0b7";
            str2 = "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/uchain/20103/uchain_dsl.bin";
        }
        mi = str;
        dm = str2;
        re = System.currentTimeMillis();
        JSONObject ix2 = ix(mi, dm);
        if (ix2 != null && ix2.length() > 0) {
            k = 2;
            long currentTimeMillis = System.currentTimeMillis() - re;
            eb = currentTimeMillis;
            ix(l, k, currentTimeMillis);
            ix(ix2);
            return;
        }
        com.byazt.rf.st eb2 = com.byazt.xn.eb.st().ix().eb();
        if (eb2 == null) {
            st.set(3);
            return;
        }
        eb2.st(dm);
        final String str3 = mi;
        final String str4 = dm;
        eb2.st(new com.byazt.ng.st() { // from class: com.byazt.cg.st.1
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                int unused = st.k = 1;
                String unused2 = st.mi = str3;
                String unused3 = st.dm = str4;
                if (ixVar != null) {
                    try {
                        if (ixVar.lg()) {
                            JSONObject st2 = re.st(ixVar.v(), "uchain_dsl");
                            long unused4 = st.eb = System.currentTimeMillis() - st.re;
                            if (st2 != null && st2.length() > 0) {
                                st.ix(st.l, st.k, st.eb);
                                st.ix(st2);
                                st.m().put(str3, com.byazt.hd.st.ix(st2.toString()));
                                return;
                            }
                            st.ix(st.l, st.k, st.eb);
                            st.v();
                            return;
                        }
                    } catch (Throwable unused5) {
                        st.v();
                        return;
                    }
                }
                st.v();
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
                int unused = st.k = 1;
                st.v();
            }
        });
    }

    public static JSONObject ix(String str, String str2) {
        if ((TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str3 = m().get(str, "");
            if (TextUtils.isEmpty(str3)) {
                return null;
            }
            String l2 = com.byazt.hd.st.l(str3);
            k = 2;
            mi = str;
            dm = str2;
            return new JSONObject(l2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(final int i, final int i2, final long j) {
        com.byazt.vl.ix.l().st(new com.byazt.lvb.st() { // from class: com.byazt.cg.st.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() {
                JSONObject jSONObject = new JSONObject();
                try {
                    int i3 = i;
                    if (i3 != -1) {
                        jSONObject.put("dsl_error_code", i3);
                    }
                    jSONObject.put("dsl_url", st.dm);
                    jSONObject.put("dsl_md5", st.mi);
                    jSONObject.put("dsl_load_type", i2);
                    jSONObject.put("dsl_load_time", j);
                    jSONObject.put("dsl_stats_id", UUID.randomUUID());
                } catch (Throwable unused) {
                }
                return com.byazt.ir.ix.ix().st("uchain_stats_tracker").ix(jSONObject.toString());
            }
        }, "uchain_stats_tracker", false);
    }

    public static boolean ix(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        Object obj = map.get("has_show_dl_factors");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    public static void st(zw zwVar, Map<String, Object> map, String str, HashMap<String, Object> hashMap, String str2, HashMap<String, Object> hashMap2) {
        if (st.get() != 2) {
            re = System.currentTimeMillis();
            sl();
        }
        if (zwVar == null) {
            return;
        }
        JSONObject cb = zwVar.cb();
        try {
            for (Map.Entry<String, Object> entry : hashMap2.entrySet()) {
                cb.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        JSONArray jSONArray = new JSONArray();
        new ix.st(str).st(cb).st(hashMap).st(new AnonymousClass3(jSONArray)).st().st();
        JSONObject jSONObject = new JSONObject();
        UUID randomUUID = UUID.randomUUID();
        if (map != null) {
            map.put("uchain_event_id", randomUUID);
        }
        try {
            jSONObject.put("uchain_event_id", randomUUID);
            jSONObject.put(str, jSONArray);
            jSONObject.put("slot_type", uh.v(zwVar));
            com.byazt.zc.k.ix(zwVar, str2, "uchain_event_tracker", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public static boolean st(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        Object obj = map.get("is_feed_register_direct_download");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    public static JSONObject st() {
        try {
            return new JSONObject("{\"template_info\":{\"version\":\"2.1.3\"},\"event_template\":{\"clickEvent\":{\"main\":\"open_sass_live\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"open_sass_live\",\"scheme\":\"uchain://open_sass_live?ad_id=${ad_id}&ad_info=${ad_info}&log_extra=${ext}&coupon=${coupon}&ec_schema=${ec_schema}&ecom_live_params=${ecom_live_params}&live_interaction_type=${live_interaction_type}&live_room_id=${live_room_id}&deep_link=${deep_link}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[{\"name\":\"open_miniapp\"}]}},{\"name\":\"open_miniapp\",\"scheme\":\"uchain://open_miniapp?ad_id=${ad_id}&ad_info=${ad_info}&log_extra=${ext}&wc_miniapp_info=${wc_miniapp_info}&target_url=${target_url}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[{\"condition\":\"${(is_video_lp==true||if_both_open==1)&&deep_link==null&&ulink==null}\",\"name\":\"open_landing_page\"},{\"condition\":\"${deep_link!=null||ulink!=null||(is_video_lp!=true&&if_both_open==0)}\",\"name\":\"open_scheme\"}]}},{\"name\":\"open_landing_page\",\"scheme\":\"uchain://open_landing_page?ad_id=${ad_id}&ad_info=${ad_info}&log_extra=${ext}&interaction_type=${interaction_type}&title=${title!=null?title:'广告'}&url=${target_url}&button_text=${button_text!=null?button_text:'立即下载'}&gecko_id=${gecko_id}&block_auto_open=${block_auto_open}&ugeno=${ugeno}&page_render_type=${page_render_type}&session_params=${session_params}&dylite_info=${dylite_info}&filter_words=${filter_words}&video=${video}&app_info=${app}&use_media_video_player=${use_media_video_player}&source=${source}&title=${title}&image_mode=${image_mode}&landing_page_conf=${landing_page_conf}&image=${image}&landing_scroll_percentage=${landing_scroll_percentage}&sdk_derive_info=${sdk_derive_info}&dynamic_join_type=${dynamic_join_type}&audio=${audio}&disable_video_join=${disable_video_join}&disable_top_bar=${disable_top_bar}&disable_rtn_button=${disable_rtn_button}&disable_safe_area=${disable_safe_area}&gnd_prefetch_timing=${gnd_prefetch_timing}&gnd_prefetch_cache_key=${gnd_prefetch_cache_key}&direct_landing_page_info=${direct_landing_page_info}&reward_browse_type=${reward_browse_type}&voice_control=${voice_control}\",\"params\":{},\"next\":[{\"condition\":\"${if_both_open==1&&(is_video_lp!=true||app.appleid==null||app.appleid=='0')}\",\"name\":\"download\"}],\"callback\":{\"success\":[],\"fail\":[]}},{\"name\":\"open_scheme\",\"scheme\":\"uchain://open_scheme?ad_id=${ad_id}&ad_info=${ad_info}&log_extra=${ext}&interaction_type=${interaction_type}&deep_link=${deep_link}&ulink=${ulink}&ulink_priority=${ulink_priority}&sub_convert_link=${sub_convert_link}&app_info=${app}&block_auto_open=${block_auto_open}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[{\"condition\":\"${(deep_link!=null&&deep_link.fallback_type==1)||(deep_link==null&&(interaction_type==3||ext.interaction_type==3))}\",\"name\":\"open_landing_page\"},{\"condition\":\"${(deep_link!=null&&deep_link.fallback_type==2)||(deep_link==null&&(interaction_type==4||ext.interaction_type==4))}\",\"name\":\"download\"}]}},{\"name\":\"download\",\"scheme\":\"uchain://download?ad_id=${ad_id}&ad_info=${ad_info}&log_extra=${ext}&app_info=${app}&download_conf=${download_conf}&appstore_jump_type=${appstore_jump_type}&market_url=${market_url}&download_sdk_conf=${download_sdk_conf}&icon=${icon}&interaction_type=${interaction_type}&skan=${skan}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[{\"condition\":\"${if_both_open==0}\",\"name\":\"open_landing_page\"}]}}]},\"ugen_view_visibility_tracker\":{\"main\":\"report_event\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"report_event\",\"scheme\":\"uchain://report_event?label=ugen_view_visibility&ad_id=${ad_id}&log_extra=${ext}&ugen_id=${ugen_event_params.ugen_id}&visibility=${ugen_event_params.visibility}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"video_rate\":{\"main\":\"video\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"video\",\"scheme\":\"uchain://video?action=rate&identifier=${ad_info}&rate=1.0\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"video_pause\":{\"main\":\"video\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"video\",\"scheme\":\"uchain://video?action=pause&identifier=${ad_info}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"video_play\":{\"main\":\"video\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"video\",\"scheme\":\"uchain://video?action=play&identifier=${ad_info}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"video_replay\":{\"main\":\"video\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"video\",\"scheme\":\"uchain://video?action=replay&identifier=${ad_info}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"openPolicy\":{\"main\":\"open_policy\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"open_policy\",\"scheme\":\"uchain://open_policy?ad_info=${ad_info}&adx_name=${adx_name}&filter_words=${filter_words}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"continue_watch\":{\"main\":\"reward_continue\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"reward_continue\",\"scheme\":\"uchain://reward_continue\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"exit_watch\":{\"main\":\"close_reward\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"close_reward\",\"scheme\":\"uchain://close_reward\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"reward_again\":{\"main\":\"reward_again\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"reward_again\",\"scheme\":\"uchain://reward_again?pression_sessions=${play_again.pression_sessions}&play_again_rit=${play_again.play_again_rit}&log_extra=${ext}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]}}}");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void st(zw zwVar, HashMap<String, Object> hashMap, re.st stVar) {
        String str;
        JSONObject cb;
        com.byazt.rd.ix ixVar;
        uh.z();
        if (stVar.l() == null || zwVar == null || (str = stVar.l().get("type")) == null) {
            return;
        }
        cb = zwVar.cb();
        switch (str) {
            case "1":
                ixVar = new ix.st(stVar.l().get("name")).st(cb).st(hashMap).st();
                break;
            case "2":
                String str2 = stVar.l().get("data");
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        ixVar = new ix.st(jSONObject.keys().next()).st(cb).st(hashMap).ix(jSONObject).st();
                        break;
                    } catch (JSONException e) {
                        ax.st(e);
                    }
                }
                ixVar = null;
                break;
            case "3":
                String str3 = stVar.l().get("scheme");
                if (!TextUtils.isEmpty(str3)) {
                    ixVar = new ix.st(new StringBuilder(str3)).st(cb).st(hashMap).st();
                    break;
                }
                ixVar = null;
                break;
            default:
                ixVar = null;
                break;
        }
        if (ixVar != null) {
            ixVar.st();
        }
    }
}
