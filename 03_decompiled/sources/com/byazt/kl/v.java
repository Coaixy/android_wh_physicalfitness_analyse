package com.byazt.kl;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.bn;
import com.byazt.aji.jf;
import com.byazt.ea.MultiWebview;
import com.byazt.eb.eb;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hv.y;
import com.byazt.hv.z;
import com.byazt.iv.dw;
import com.byazt.iv.j;
import com.byazt.iv.qj;
import com.byazt.iv.ut;
import com.byazt.iv.vr;
import com.byazt.iv.wy;
import com.byazt.tmb.a;
import com.byazt.tmb.ab;
import com.byazt.tmb.by;
import com.byazt.tmb.p;
import com.byazt.tmb.s;
import com.byazt.tmb.tp;
import com.byazt.tmb.vu;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.igexin.sdk.PushConsts;
import com.yfanads.android.libs.net.UrlConst;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1300, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v implements eb {
    public static final String af = null;

    /* renamed from: a, reason: collision with root package name */
    public by f3797a;
    public boolean ai;
    public int aq;
    public String b;
    public boolean bh;
    public int bn;
    public String bq;
    public JSONObject br;
    public int bv;
    public int ca;
    public int cb;
    public float ce;
    public JSONObject ci;
    public int co;
    public volatile int cr;
    public boolean cz;
    public boolean dk;
    public JSONObject dl;
    public boolean dp;
    public int dq;
    public int dv;
    public int eb;
    public Boolean ed;
    public float eg;
    public final int el;
    public int eo;
    public int er;
    public String eu;
    public Boolean ev;
    public JSONObject ey;
    public int fc;
    public int fh;
    public String fi;
    public boolean fj;
    public mi fk;
    public boolean fm;
    public volatile boolean fq;
    public int gc;
    public int gf;
    public boolean gn;
    public long gu;
    public int gv;
    public String h;
    public volatile com.byazt.yk.l hb;
    public JSONObject hf;
    public String hn;
    public int hp;
    public List<Integer> ht;
    public int hu;
    public JSONObject hx;
    public JSONObject ik;

    /* renamed from: io, reason: collision with root package name */
    public int f3798io;
    public JSONObject iv;
    public JSONObject iz;
    public String j;
    public com.byazt.rx.st ja;
    public jf jj;
    public int jm;
    public int jr;
    public String jx;
    public volatile com.byazt.yk.l k;
    public boolean kg;
    public Map<String, Object> kj;

    /* renamed from: kr, reason: collision with root package name */
    public int f3799kr;
    public volatile com.byazt.yk.l l;
    public boolean ld;
    public float lk;
    public re lo;
    public String lu;
    public int lv;
    public int lx;
    public float mj;
    public boolean mm;
    public int mn;
    public String mr;
    public int nb;
    public int ng;
    public volatile boolean np;
    public int nr;
    public SharedPreferences nx;
    public int oa;
    public float oc;
    public int od;
    public JSONObject oe;
    public boolean or;
    public int ow;
    public long pc;
    public JSONObject pf;
    public ix pg;
    public int pj;
    public volatile SharedPreferences po;
    public String pr;
    public JSONObject ps;
    public volatile int pu;
    public boolean qe;
    public boolean qh;
    public String qi;
    public float qk;
    public JSONObject r;
    public final String rh;
    public JSONObject rr;
    public String rt;
    public boolean sc;
    public JSONObject sj;
    public String sn;
    public int su;
    public String sv;
    public String sw;
    public int sx;
    public int td;
    public boolean tj;
    public JSONObject tk;
    public boolean to;

    /* renamed from: tv, reason: collision with root package name */
    public int f3800tv;
    public String u;
    public boolean ub;
    public final Object um;
    public JSONObject ur;
    public boolean us;
    public int vc;
    public int vd;
    public int vf;
    public int vg;
    public int vn;
    public Boolean vt;
    public String wd;
    public int we;
    public int wl;
    public int wp;
    public boolean ws;
    public Object ww;
    public int xb;
    public Boolean xe;
    public long xr;
    public int xv;
    public volatile SharedPreferences yb;
    public boolean ye;
    public tp yi;
    public JSONObject yj;
    public String yq;
    public boolean yx;
    public int za;
    public boolean zc;
    public final AtomicInteger ze;
    public boolean zg;
    public int zh;
    public int zo;
    public String zr;
    public int zv;
    public JSONObject zw;
    public static final int[] ph = {1, 3, 5};
    public static volatile boolean db = false;
    public static volatile boolean ef = true;
    public int re = Integer.MAX_VALUE;
    public Set<String> mi = Collections.synchronizedSet(new HashSet());
    public int dm = Integer.MAX_VALUE;
    public int lg = Integer.MAX_VALUE;
    public int m = Integer.MAX_VALUE;
    public int v = Integer.MAX_VALUE;
    public String sl = null;
    public int t = Integer.MAX_VALUE;
    public int ax = Integer.MAX_VALUE;
    public int ek = Integer.MAX_VALUE;
    public int e = Integer.MIN_VALUE;
    public int iy = Integer.MIN_VALUE;
    public int f = Integer.MIN_VALUE;
    public int q = Integer.MIN_VALUE;
    public int g = Integer.MAX_VALUE;
    public int jf = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int p = -1;
    public int x = Integer.MIN_VALUE;
    public int c = Integer.MIN_VALUE;
    public String dw = null;
    public int st = 0;
    public int gi = Integer.MIN_VALUE;
    public int qj = Integer.MAX_VALUE;
    public int ix = 10;
    public int z = Integer.MAX_VALUE;
    public com.byazt.uk.ix ab = null;
    public int wy = 1;
    public com.byazt.on.k mp = null;
    public boolean y = false;
    public int vr = Integer.MAX_VALUE;
    public final Map<String, st> ut = new ConcurrentHashMap();
    public Map<String, com.byazt.oq.k> by = new HashMap();
    public Set<String> uh = Collections.synchronizedSet(new HashSet());
    public final List<Object> tp = new CopyOnWriteArrayList();
    public JSONObject oj = null;
    public String jz = "";
    public int an = Integer.MAX_VALUE;
    public int nh = Integer.MAX_VALUE;
    public long s = 0;
    public Set<String> sp = new ConcurrentSkipListSet();
    public Set<String> px = new ConcurrentSkipListSet();
    public Set<String> au = new ConcurrentSkipListSet();
    public int ds = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public long o = 2147483647L;
    public int aa = Integer.MAX_VALUE;
    public int n = Integer.MAX_VALUE;
    public int tf = Integer.MAX_VALUE;
    public int oy = Integer.MAX_VALUE;
    public int qm = Integer.MAX_VALUE;
    public int vz = 0;
    public long wg = 0;
    public int vu = 0;
    public long uj = 0;
    public int gh = Integer.MAX_VALUE;
    public JSONObject jn = null;
    public JSONObject ez = null;
    public int id = 3;
    public int w = Integer.MAX_VALUE;

    public v() {
        int l = com.byazt.zy.ix.l();
        this.el = l;
        this.ca = l;
        this.rh = "live_sdk_conf";
        this.zh = Integer.MAX_VALUE;
        this.co = Integer.MAX_VALUE;
        this.eu = null;
        this.wd = null;
        this.hu = Integer.MAX_VALUE;
        this.nb = Integer.MAX_VALUE;
        this.dv = Integer.MAX_VALUE;
        this.od = 0;
        this.qk = 0.0f;
        this.eg = 0.0f;
        this.ws = false;
        this.mj = 8.5f;
        this.lk = 7.3f;
        this.h = null;
        this.fi = null;
        this.pr = "apps.bytesfield.com";
        this.xb = Integer.MAX_VALUE;
        this.gv = Integer.MAX_VALUE;
        this.er = 0;
        this.ow = 2;
        this.fq = false;
        this.ce = -1.0f;
        this.oc = 2.1474836E9f;
        this.sj = null;
        this.jr = Integer.MAX_VALUE;
        this.hp = 2;
        this.tk = null;
        this.r = null;
        this.us = false;
        this.jm = 3;
        this.fh = 0;
        this.gc = 1;
        this.vf = Integer.MAX_VALUE;
        this.rr = null;
        this.f3799kr = 0;
        this.bq = null;
        this.iz = null;
        this.za = 0;
        this.lx = 0;
        this.sn = null;
        this.wp = 1;
        this.kg = true;
        this.to = false;
        this.ci = null;
        this.nr = 1;
        this.sw = "跳过";
        this.su = 0;
        this.lo = new re();
        this.bn = 0;
        this.aq = 0;
        this.mr = "";
        this.sv = "21ea2d6d4f321553dd684e6b864bf0b7";
        this.hn = "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/uchain/20103/uchain_dsl.bin";
        this.we = -1;
        this.xr = -1L;
        this.dq = 0;
        this.pc = 2147483647L;
        this.sx = Integer.MAX_VALUE;
        this.zo = Integer.MAX_VALUE;
        this.eo = Integer.MAX_VALUE;
        this.lv = Integer.MAX_VALUE;
        this.vc = Integer.MAX_VALUE;
        this.f3798io = Integer.MAX_VALUE;
        this.cr = Integer.MAX_VALUE;
        this.yb = null;
        this.dl = null;
        this.hx = null;
        this.br = null;
        this.po = null;
        this.ww = new Object();
        this.l = null;
        this.hf = null;
        this.zc = false;
        this.ye = false;
        this.cz = false;
        this.zg = false;
        this.ht = new ArrayList();
        this.ub = false;
        this.eb = 0;
        this.fk = new mi();
        this.fm = true;
        this.ai = false;
        this.f3800tv = 0;
        this.td = Integer.MAX_VALUE;
        this.dk = false;
        this.qe = false;
        this.qh = false;
        this.xv = 0;
        this.cb = 1;
        this.kj = new HashMap();
        this.qi = "";
        this.xe = null;
        this.ed = null;
        this.pf = null;
        this.ld = true;
        this.fj = true;
        this.tj = false;
        this.mm = false;
        this.sc = false;
        this.vn = Integer.MAX_VALUE;
        this.np = true;
        this.pu = Integer.MAX_VALUE;
        this.dp = true;
        this.wl = 0;
        this.mn = 0;
        this.ze = new AtomicInteger(-1);
        this.vd = -1;
        this.ev = null;
        this.vt = null;
        this.gf = 1000;
        this.ng = 1;
        this.zv = 0;
        this.vg = 0;
        this.pj = -1;
        this.bh = false;
        this.um = new Object();
    }

    public static void ax() {
        v ix = com.byazt.hv.jf.ix();
        if (ix != null) {
            boolean ez = ix.ez();
            if (com.byazt.kz.l.ix(com.byazt.hv.dm.iy().j()).booleanValue(1) != ez) {
                com.byazt.hv.dm.iy().j().apply(com.byazt.kz.k.st().st(10).st(Void.class).st(0, new ut().st("downloadPath", com.byazt.ln.lg.st(ez))).ix());
            }
            if (ix.kg && ix.yi != null) {
                com.byazt.qd.ix.st().ix();
            }
            y.l();
            com.byazt.khm.st.st().st(com.byazt.hv.jf.getContext());
            com.byazt.hd.lg.l().postDelayed(new Runnable() { // from class: com.byazt.kl.v.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.yg.l.st().st(com.byazt.hv.jf.ix().rh());
                }
            }, 3000L);
        }
    }

    public static String eb() {
        return com.byazt.kb.st.mi() ? "tt_sdk_lp_w_list_bst" : "tt_sdk_lp_w_list";
    }

    private SharedPreferences ed() {
        if (this.nx == null) {
            this.nx = com.byazt.nt.ix.ix(com.byazt.hv.jf.getContext(), k(), 0);
        }
        return this.nx;
    }

    public static String k() {
        return "tt_sdk_settings_other_bst";
    }

    private com.byazt.yk.l kj() {
        if (this.k == null) {
            this.k = vr.st(eb());
        }
        return this.k;
    }

    public static String mi() {
        return com.byazt.kb.st.mi() ? "tt_sdk_settings_slot_splash_bst" : "tt_sdk_settings_slot_splash";
    }

    private String q(String str) {
        return "ad_slot_conf_".concat(String.valueOf(str));
    }

    private void qi() {
        com.byazt.id.mi.ix(new com.byazt.id.lg("") { // from class: com.byazt.kl.v.3
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.qpr.st.st();
            }
        });
    }

    public static String re() {
        return com.byazt.kb.st.mi() ? "tt_sdk_settings_slot_bst" : "tt_sdk_settings_slot";
    }

    private void v(int i) {
        if (i <= 0) {
            i = 1;
        }
        com.byazt.ya.mi.st(i);
    }

    private void xe() {
        ix();
        this.l.put("url_stats", this.zr);
        this.l.put("open_mini_game", this.cb);
        if (!"https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/".equals(this.u) && !TextUtils.isEmpty(this.u)) {
            this.l.put("img_bucket", this.u);
        }
        SharedPreferences.Editor edit = ed().edit();
        edit.putString("url_stats", this.zr);
        this.l.put("url_alog", this.wd);
        edit.putString("url_alog", this.wd);
        this.l.put("xpath", this.rt);
        if (this.zw != null) {
            this.l.put("digest", this.zw.toString());
        }
        this.l.put("data_time", this.gu);
        this.l.put("fetch_template", this.co);
        this.l.put("pyload_h5", this.b);
        com.byazt.yk.l lVar = this.l;
        by byVar = this.f3797a;
        lVar.put("insert_js_config", byVar != null ? byVar.toString() : "");
        com.byazt.yk.l lVar2 = this.l;
        com.byazt.rx.st stVar = this.ja;
        lVar2.put("white_check_config", stVar != null ? stVar.toString() : "");
        this.l.put("splash_check_type", this.an);
        this.l.put("if_both_open", this.ds);
        this.l.put("adlog_exception_batch", this.n);
        this.l.put("adlog_interval", this.o);
        this.l.put("enable_kite", this.ek);
        this.l.put("adlog_batch", this.aa);
        this.l.put("adlog_debug", this.tf);
        this.l.put("adlog_monitor", this.oy);
        this.l.put("enable_ttvideo", this.p);
        this.l.put("enable_zaid", this.x);
        this.l.put("player_stats_check_switch", this.c);
        this.l.put("enable_cdn_opt", this.g);
        this.l.put("download_button_effect", this.i);
        this.l.put("ext_use_type", this.uj);
        this.l.put("enable_glgpu", 0);
        this.l.put("enable_dl_ext", this.vu);
        this.l.put("download_receiver_enable", this.z);
        this.l.put("launch_strategy", this.st);
        this.l.put("dl_popup_duration", this.gi);
        this.l.put("switch_audio_focus", this.gh);
        this.l.put("opt_show_check", this.qj);
        if (this.jn != null) {
            this.l.put("pitaya_general_settings", this.jn.toString());
        }
        if (this.yj != null) {
            this.l.put("live_stream_cof", this.yj.toString());
        }
        if (this.oe != null) {
            this.l.put("video_start", this.oe.toString());
        }
        if (this.ps != null) {
            this.l.put("volume", this.ps.toString());
        }
        if (this.ik != null) {
            this.l.put("brightness", this.ik.toString());
        }
        if (this.iv != null) {
            this.l.put("dl_notification", this.iv.toString());
        }
        this.l.put("disable_show_url", this.vf);
        if (this.rr != null) {
            this.l.put("sensor_direction", this.rr.toString());
        }
        if (this.ey != null) {
            this.l.put("pitaya_business_conf", this.ey.toString());
        }
        com.byazt.yk.l lVar3 = this.l;
        JSONObject jSONObject = this.ez;
        lVar3.put("http_drop", jSONObject == null ? "" : jSONObject.toString());
        this.l.put("stats_batch", this.id);
        this.l.put("max_memory_event_count", this.w);
        this.l.put("event_switch", this.ca);
        this.l.put("pre_fetch_cnt", this.ix);
        this.l.put("web_upload_enable", this.re);
        this.l.put("web_upload_content_type", this.mi);
        this.l.put("web_upload_send_restowv", this.dm);
        this.l.put("web_upload_max_retry", this.ax);
        this.l.put("web_upload_max_single_file", this.lg);
        this.l.put("web_upload_max_zip_file", this.m);
        this.l.put("web_upload_report_url", this.sl);
        this.l.put("web_upload_storage_type", this.t);
        this.l.put("web_upload_report_only_wifi", this.v);
        this.l.put("app_list_control", this.nh);
        this.l.put("max_tpl_cnts", this.hu);
        this.l.put("fetch_tpl_timeout_ctrl", this.nb);
        this.l.put("interact_show_after_time", this.dv);
        this.l.put("fetch_tpl_timeout_ctrl_bad_device", this.od);
        this.l.put("tpl_render_error_rate_h5", this.qk);
        this.l.put("tpl_render_error_rate_native", this.eg);
        this.l.put("mid_value", this.mj);
        this.l.put("low_value", this.lk);
        this.l.put("tpl_enable_render_timeout_opt", this.ws);
        this.l.put("open_single_abi", this.or);
        com.byazt.yk.l lVar4 = this.l;
        int i = this.vn;
        if (i == Integer.MAX_VALUE) {
            i = 0;
        }
        lVar4.put("show_callback_mult", i);
        this.l.put("webview_cache_count", this.gv);
        this.l.put("webview_cache_count_v3", this.er);
        this.l.put("webview_render_concurrent_count", this.ow);
        this.l.put("enable_apm_pv", this.yx);
        this.l.put("hit_app_list_time", this.s);
        this.l.put("hit_app_list_data", this.sp);
        this.l.put("scheme_list_data", this.px);
        this.l.put("top_scheme_list_data", this.au);
        this.l.put("policy_url", this.jx);
        com.byazt.yk.l lVar5 = this.l;
        Boolean bool = this.xe;
        lVar5.put("use_mediation_map", bool != null ? bool.booleanValue() : false);
        this.l.put("apm_pv_config", this.dw);
        this.l.put("dyn_draw_engine_url", this.h);
        this.l.put("play_component_ugen_engine_url", this.fi);
        this.l.put("ad_pkg_info_url", this.pr);
        this.l.put("sp_key_if_sp_cache", this.xb);
        this.l.put("download_sdk_config", this.jz);
        com.byazt.yk.l lVar6 = this.l;
        JSONObject jSONObject2 = this.r;
        lVar6.put("thread_config", jSONObject2 != null ? jSONObject2.toString() : "");
        this.l.put("npth_enable_type", this.eb);
        this.l.put("is_sp_send_meta", this.fm);
        this.l.put("opt_config", this.fk.toString());
        this.l.put("kv_config", this.lo.toString());
        this.l.put("is_first_plugin_resources", this.ai);
        this.l.put("vbtt", this.zh);
        this.l.put("preload_switch", this.dk);
        this.l.put("cache_ana_lru_switch", this.qe);
        this.l.put("cache_ana_expire_switch", this.qh);
        this.l.put("preload_time_point", this.xv);
        this.l.put("app_info_cache_switch", this.gn);
        this.l.put("is_adapt_density", this.ld);
        this.l.put("is_adapt_landscape", this.fj);
        this.l.put("disable_easy_playable", this.np);
        this.l.put("enable_target_34", this.pu);
        com.byazt.yk.l lVar7 = this.l;
        JSONObject jSONObject3 = this.pf;
        lVar7.put("dex_strategy", jSONObject3 == null ? "" : jSONObject3.toString());
        this.l.put("disable_repeat_render", this.dp);
        this.l.put("status_bar_adapt", this.wl);
        this.l.put("jump_shield_short_duration", this.gf);
        this.l.put("replace_dummy_video", this.ng);
        this.l.put("template_pull_timeout", this.oa);
        this.l.put("template_pull_type", this.fc);
        if (!TextUtils.isEmpty(this.yq)) {
            this.l.put("template_ids", this.yq);
        }
        if (!TextUtils.isEmpty(this.j)) {
            this.l.put("tpl_infos", this.j);
        }
        com.byazt.yk.l lVar8 = this.l;
        jf jfVar = this.jj;
        lVar8.put("tpl_timeout_ctrl", jfVar != null ? jfVar.toString() : "");
        this.l.put("call_stack_rate", this.ce);
        this.l.put("gnd_prefetch_cache_ttl", this.xr);
        this.l.put("gnd_prefetch_cache_size", this.we);
        this.l.put("global_sample", this.oc);
        this.l.put("read_video_from_cache", this.jr);
        this.l.put("brand_video_cache_count", this.hp);
        this.l.put("enable_bw_screen_detection", this.us);
        this.l.put("splash_card_show_max_count", this.jm);
        com.byazt.yk.l lVar9 = this.l;
        com.byazt.uk.ix ixVar = this.ab;
        lVar9.put("clog_config", ixVar != null ? ixVar.toString() : "");
        com.byazt.yk.l lVar10 = this.l;
        com.byazt.on.k kVar = this.mp;
        lVar10.put("oncall_upload", kVar != null ? kVar.toString() : "");
        this.l.put("feedback_opt", this.wy);
        this.l.put("check_live_room", this.y);
        this.l.put("can_init_live", this.kg);
        this.l.put("new_app_list", this.to);
        com.byazt.yk.l lVar11 = this.l;
        ix ixVar2 = this.pg;
        lVar11.put("app_live_config", ixVar2 != null ? ixVar2.toString() : "");
        com.byazt.yk.l lVar12 = this.l;
        JSONObject jSONObject4 = this.ci;
        lVar12.put("plugin_update_state", jSONObject4 != null ? jSONObject4.toString() : "");
        com.byazt.yk.l lVar13 = this.l;
        JSONObject jSONObject5 = this.dl;
        lVar13.put("antispam_autoclick_detect", jSONObject5 != null ? jSONObject5.toString() : "");
        com.byazt.yk.l lVar14 = this.l;
        JSONObject jSONObject6 = this.hx;
        lVar14.put("plugin_retry_opt", jSONObject6 != null ? jSONObject6.toString() : "");
        com.byazt.yk.l lVar15 = this.l;
        JSONObject jSONObject7 = this.br;
        lVar15.put("plugin_downloader_settings", jSONObject7 != null ? jSONObject7.toString() : "");
        com.byazt.yk.l lVar16 = this.l;
        JSONObject jSONObject8 = this.iz;
        lVar16.put("pglam", jSONObject8 != null ? jSONObject8.toString() : "");
        this.l.put("pglam_main_enable", this.za);
        this.l.put("pglam_dns_check_enable", this.lx);
        this.l.put("pglam_clazz_check", this.sn);
        this.l.put("ud_enable", this.wp);
        this.l.put("is_open_isw", this.nr);
        edit.putInt("is_kv_cache_type", this.su);
        edit.putInt("kv_init_type", this.bn);
        edit.putString("md5", this.sv);
        edit.putString("url", this.hn);
        edit.apply();
        this.l.put("lp_url_sw", this.aq);
        if (this.aq == 1) {
            if (com.byazt.eb.l.st().lg()) {
                kj().put("lp_list", this.mr);
            } else if (!com.byazt.hv.dm.iy().wy()) {
                kj().put("lp_list", this.mr);
            }
        }
        if (this.yi != null) {
            this.l.put("live_sdk_conf", this.yi.toString());
        }
        this.l.put("open_dl_type", this.f3800tv);
        this.l.put("app_dl_scheme_list", this.lu);
        this.l.put("scheme_get_type", this.fh);
        this.l.put("scheme_get_num", this.gc);
        this.l.put("if_query_all_package", this.f3799kr);
        if (this.tk != null) {
            this.l.put("video_cache_config", this.tk.toString());
        }
        if (this.sj != null) {
            this.l.put("log_rate_conf", this.sj.toString());
        }
        this.l.put("splash_close_text", this.sw);
        this.l.put("network_module", this.vr);
        this.l.put("m_vids_join", this.td);
        this.l.put("mini_event_upload_version", this.dq);
        this.l.put("bg_web_readd_t", this.pc);
        this.l.put("title_priority", this.sx);
        this.l.put("splash_video_opt_enable", this.zo);
        this.l.put("support_live_code", this.jf);
        this.l.put("gesture_through_enable", this.eo);
        this.l.put("disable_effects", this.lv);
        this.l.put("refresh_req_num", this.vc);
        this.l.put("refresh_max_times", this.f3798io);
        this.l.put("shake_trigger_control", this.bv);
        this.l.put("net_rating", this.zc);
        this.l.put("device_rating", this.ye);
        this.l.put("bytebench_rating", this.cz);
        com.byazt.yk.l lVar17 = this.l;
        JSONObject jSONObject9 = this.hf;
        lVar17.put("net_rating_config", jSONObject9 != null ? jSONObject9.toString() : "");
        this.l.put("express_gesture_enable", this.e);
        this.l.put("opt_click_chain", this.f);
        this.l.put("main_start_downloader", this.q);
        this.l.put("app_express_gesture_priority", this.iy);
        this.l.put("ad_slot_conf_block", this.qi);
        this.l.put("view_check_by_window", this.tj);
        this.l.put("shake_twist_bind_show", this.mm);
        this.l.put("view_check_by_click", this.sc);
        this.l.put("node_line_enable", this.ev.booleanValue());
        this.l.put("node_line_detail_enable", this.vt.booleanValue());
        this.l.put("enable", this.zg);
        this.l.put("session_enable", this.ub);
        this.l.put("endcard_lazy", this.zv);
        this.l.put("is_adapt_two_finger", this.vg);
        this.l.put("stats_report_register_info", this.pj);
        this.l.put("lottie_disable_os7_and_below", this.mn);
        this.l.put("ignore_query_result", this.bh);
        com.byazt.tmb.vr.st(this.l);
        s.st(this.l);
        com.byazt.tmb.dm.ix(this.l);
        ab.ix(this.l);
        com.byazt.tmb.y.ix(this.l);
        a.st(this.l);
        p.ix(this.l);
    }

    public String a() {
        if (TextUtils.isEmpty(this.rt)) {
            this.rt = ix().get("xpath", "");
        }
        return this.rt;
    }

    public String aa() {
        if (TextUtils.equals(this.sl, "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/")) {
            this.sl = ix().get("web_upload_report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
        }
        return this.sl;
    }

    public boolean ab() {
        if (this.oy == Integer.MAX_VALUE) {
            this.oy = ix().get("adlog_monitor", 1);
        }
        return this.oy != 0;
    }

    public boolean af() {
        if (this.vn == Integer.MAX_VALUE) {
            this.vn = ix().get("show_callback_mult", 0);
        }
        return this.vn == 1;
    }

    public boolean ai() {
        return this.fj;
    }

    public long an() {
        if (this.gu == 0) {
            this.gu = ix().get("data_time", 0L);
        }
        return this.gu;
    }

    public int aq() {
        int i = ix().get("npth_enable_type", 0);
        this.eb = i;
        return i;
    }

    public int au() {
        if (this.lg == Integer.MAX_VALUE) {
            this.lg = ix().get("web_upload_max_single_file", 2);
        }
        return this.lg;
    }

    public boolean b() {
        if (this.d == Integer.MAX_VALUE) {
            this.d = 1;
        }
        return this.d == 1;
    }

    public int bn() {
        return this.hp;
    }

    public int bq() {
        if (this.zh == Integer.MAX_VALUE) {
            this.zh = ix().get("vbtt", 5);
        }
        return this.zh;
    }

    public String br() {
        if (TextUtils.isEmpty(this.sv)) {
            this.sv = ed().getString("md5", "");
        }
        return this.sv;
    }

    public boolean bv() {
        return z.dm() && this.nr == 1;
    }

    public int by() {
        if (this.w == Integer.MAX_VALUE) {
            this.w = ix().get("max_memory_event_count", 10000);
        }
        int i = this.w;
        if (i < 100) {
            return 10000;
        }
        return i;
    }

    public String c() {
        if (TextUtils.isEmpty(this.u)) {
            this.u = ix().get("img_bucket", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/");
        }
        return this.u;
    }

    public JSONObject ca() {
        return this.ps;
    }

    public boolean cb() {
        return this.vg == 1;
    }

    public int ce() {
        if (this.vc == Integer.MAX_VALUE) {
            this.vc = ix().get("refresh_req_num", 2);
        }
        if (this.vc <= 0) {
            this.vc = 2;
        }
        return this.vc;
    }

    public boolean ci() {
        return this.ng != 1;
    }

    public JSONObject co() {
        return this.rr;
    }

    public int cr() {
        if (this.su == 0) {
            this.su = ed().getInt("is_kv_cache_type", 0);
        }
        return this.su;
    }

    public JSONObject cz() {
        return this.hx;
    }

    public int d() {
        if (this.ax == Integer.MAX_VALUE) {
            this.ax = ix().get("web_upload_max_retry", 0);
        }
        return this.ax;
    }

    public boolean dk() {
        if (this.ev == null) {
            this.ev = Boolean.valueOf(ix().get("node_line_enable", false));
        }
        return this.ev.booleanValue();
    }

    public int dl() {
        if (this.bn == 0) {
            this.bn = ed().getInt("kv_init_type", 0);
        }
        return this.bn;
    }

    public com.byazt.yk.l dm() {
        if (this.hb == null) {
            this.hb = vr.st(re());
        }
        if (vr.ix() != 1) {
            return null;
        }
        return this.hb;
    }

    public boolean dq() {
        if (!db) {
            synchronized (this.um) {
                try {
                    if (!db) {
                        ef = ix().get("disable_easy_playable", true);
                        db = true;
                    }
                } finally {
                }
            }
        }
        return ef;
    }

    public int ds() {
        if (this.m == Integer.MAX_VALUE) {
            this.m = ix().get("web_upload_max_zip_file", 5);
        }
        return this.m;
    }

    public String dv() {
        if (TextUtils.isEmpty(this.h)) {
            this.h = ix().get("dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
        }
        return this.h;
    }

    public boolean dw() {
        boolean z = ix().get("enable_apm_pv", false);
        this.yx = z;
        return z;
    }

    public String e() {
        if (TextUtils.isEmpty(this.eu)) {
            this.eu = com.byazt.eb.l.st().k();
        }
        return this.eu;
    }

    public String eg() {
        if (TextUtils.isEmpty(this.sw)) {
            this.sw = ix().get("splash_close_text", "跳过");
        }
        if (TextUtils.isEmpty(this.sw)) {
            this.sw = "跳过";
        }
        return this.sw;
    }

    public boolean ek() {
        return this.bv == 1;
    }

    public JSONObject el() {
        return this.yj;
    }

    public boolean eo() {
        return this.kg;
    }

    public boolean er() {
        if (this.zo == Integer.MAX_VALUE) {
            this.zo = ix().get("splash_video_opt_enable", 0);
        }
        return this.zo == 1;
    }

    public JSONObject eu() {
        return this.ey;
    }

    public float ey() {
        if (this.lk == 0.0f) {
            this.lk = ix().get("low_value", 7.3f);
        }
        return this.lk;
    }

    public boolean ez() {
        return com.byazt.eb.eb.st().dm();
    }

    public boolean f() {
        if (this.x == Integer.MIN_VALUE) {
            this.x = ix().get("enable_zaid", 0);
        }
        return this.x != 0;
    }

    public int fh() {
        if (this.dv == Integer.MAX_VALUE) {
            this.dv = ix().get("interact_show_after_time", 500);
        }
        return this.dv;
    }

    public int fi() {
        if (this.td == Integer.MAX_VALUE) {
            this.td = ix().get("m_vids_join", 0);
        }
        int i = this.td;
        if (i == Integer.MAX_VALUE) {
            return 0;
        }
        return i;
    }

    public JSONObject fk() {
        if (this.pf == null) {
            String str = ix().get("dex_strategy", "");
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.pf = new JSONObject(str);
                } catch (JSONException unused) {
                }
            }
        }
        return this.pf;
    }

    public boolean fm() {
        return this.ld;
    }

    public boolean fq() {
        if (this.lv == Integer.MAX_VALUE) {
            this.lv = ix().get("disable_effects", 0);
        }
        return this.lv == 1;
    }

    public boolean g() {
        if (this.e == Integer.MIN_VALUE) {
            this.e = ix().get("express_gesture_enable", 0);
        }
        return this.e == 1;
    }

    public int gc() {
        if (this.od == 0) {
            this.od = ix().get("fetch_tpl_timeout_ctrl_bad_device", 300);
        }
        return this.od;
    }

    public String gh() {
        if (TextUtils.isEmpty(this.dw)) {
            this.dw = ix().get("apm_pv_config", "");
        }
        return this.dw;
    }

    public void gi() {
        this.eu = "api-access.pangolin-sdk-toutiao-b.com";
    }

    public boolean gu() {
        if (this.qm == Integer.MAX_VALUE) {
            this.qm = ix().get("enable_glgpu", 0);
        }
        return this.qm == 1;
    }

    public boolean gv() {
        if (this.sx == Integer.MAX_VALUE) {
            this.sx = ix().get("title_priority", 0);
        }
        return this.sx == 1;
    }

    public boolean h() {
        return this.f3799kr == 1;
    }

    public int hb() {
        if (this.f3798io == Integer.MAX_VALUE) {
            this.f3798io = ix().get("refresh_max_times", 1);
        }
        if (this.f3798io < 0) {
            this.f3798io = 1;
        }
        return this.f3798io;
    }

    public boolean hf() {
        return this.qe;
    }

    public boolean hn() {
        return this.fk.st;
    }

    public JSONObject hp() {
        if (this.tk == null) {
            try {
                String str = ix().get("video_cache_config", "");
                if (!TextUtils.isEmpty(str)) {
                    this.tk = new JSONObject(str);
                }
            } catch (Throwable th) {
                ax.ix("TTSdkSettings", th.getMessage());
            }
        }
        return this.tk;
    }

    public boolean ht() {
        return this.ye;
    }

    public com.byazt.on.k hu() {
        return this.mp;
    }

    public String hx() {
        if (this.aq != 1) {
            return "";
        }
        if (!TextUtils.isEmpty(this.mr)) {
            return this.mr;
        }
        String str = kj().get("lp_list", this.mr);
        this.mr = str;
        return str;
    }

    public boolean i() {
        if (this.f == Integer.MIN_VALUE) {
            this.f = ix().get("opt_click_chain", 0);
        }
        return this.f != 0;
    }

    public JSONObject id() {
        return this.jn;
    }

    public List<Integer> ik() {
        return new ArrayList(this.ht);
    }

    public ix io() {
        return this.pg;
    }

    public float iv() {
        if (this.eg == 0.0f) {
            this.eg = ix().get("tpl_render_error_rate_native", 1.0f);
        }
        return this.eg;
    }

    public com.byazt.yk.l ix() {
        if (this.l == null) {
            this.l = vr.st(k());
        }
        return this.l;
    }

    public boolean iy() {
        if (this.p == -1) {
            this.p = ix().get("enable_ttvideo", -1);
        }
        int i = this.p;
        if (i == 0) {
            return false;
        }
        return (i == 1 && (qj.q() || qj.f())) ? false : true;
    }

    public void iz() {
        if (this.po == null) {
            synchronized (this.ww) {
                try {
                    if (this.po == null) {
                        this.po = com.byazt.nt.ix.ix(com.byazt.hv.jf.getContext(), mi(), 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean j() {
        if (this.z == Integer.MAX_VALUE) {
            this.z = ix().get("download_receiver_enable", 1);
        }
        return this.z != 0;
    }

    public JSONObject ja() {
        if (this.zw == null) {
            String str = ix().get("digest", "");
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.zw = new JSONObject(str);
                } catch (Exception unused) {
                }
            }
        }
        return this.zw;
    }

    public int jf() {
        if (this.iy == Integer.MIN_VALUE) {
            this.iy = ix().get("app_express_gesture_priority", -1);
        }
        return this.iy;
    }

    public boolean jj() {
        return this.wy == 1;
    }

    public int jm() {
        if (this.hu == Integer.MAX_VALUE) {
            this.hu = ix().get("max_tpl_cnts", 100);
        }
        return this.hu;
    }

    public JSONObject jn() {
        if (this.sj == null) {
            try {
                this.sj = new JSONObject(ix().get("log_rate_conf", ""));
            } catch (Exception unused) {
            }
        }
        return this.sj;
    }

    public int jr() {
        if (this.xb == Integer.MAX_VALUE) {
            this.xb = ix().get("sp_key_if_sp_cache", 1);
        }
        return this.xb;
    }

    public boolean jx() {
        return this.or;
    }

    public int jz() {
        if (this.n == Integer.MAX_VALUE) {
            this.n = ix().get("adlog_exception_batch", 100);
        }
        return this.n;
    }

    public boolean kg() {
        return this.dp;
    }

    public int kr() {
        if (this.er == Integer.MAX_VALUE) {
            this.er = ix().get("webview_cache_count_v3", 0);
        }
        int i = this.er;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public boolean l() {
        return this.cb == 1;
    }

    public boolean lg() {
        if (this.pj == -1) {
            this.pj = ix().getInt("stats_report_register_info", 0);
        }
        return this.pj == 1;
    }

    public boolean lk() {
        if (this.g == Integer.MAX_VALUE) {
            this.g = ix().getInt("enable_cdn_opt", 0);
        }
        return this.g == 1;
    }

    public int lo() {
        return this.jm;
    }

    public boolean lu() {
        return this.mm;
    }

    public boolean lv() {
        return this.to;
    }

    public int lx() {
        if (this.we == -1) {
            this.we = ix().get("gnd_prefetch_cache_size", 5);
        }
        return this.we;
    }

    public boolean m() {
        if (this.ze.get() == -1) {
            this.ze.set(ix().get("lottie_disable_os7_and_below", 0));
        }
        return this.ze.get() == 1;
    }

    public boolean mj() {
        int ws = ws();
        com.byazt.ze.st ix = dw.ix();
        return (ws == 40001 || ws == 40002 || ws == 4) && ix != null && ix.getArmorLoadStatus();
    }

    public boolean mp() {
        if (this.ek == Integer.MAX_VALUE) {
            this.ek = ix().get("enable_kite", 0);
        }
        return this.ek == 1;
    }

    public boolean mr() {
        return this.fm;
    }

    public int n() {
        if (this.t == Integer.MAX_VALUE) {
            this.t = ix().get("web_upload_storage_type", 0);
        }
        return this.t;
    }

    public boolean nb() {
        if (this.vf == Integer.MAX_VALUE) {
            this.vf = this.l.get("disable_show_url", 0);
        }
        return this.vf == 1;
    }

    public float nh() {
        if (this.ce < 0.0f) {
            this.ce = ix().get("call_stack_rate", 0.0f);
        }
        return this.ce;
    }

    public int nr() {
        return this.oa;
    }

    public String nx() {
        if (TextUtils.isEmpty(this.jx)) {
            this.jx = ix().get("policy_url", af);
        }
        return this.jx;
    }

    public int o() {
        if (this.v == Integer.MAX_VALUE) {
            this.v = ix().get("web_upload_report_only_wifi", 0);
        }
        return this.v;
    }

    public boolean oc() {
        if (!TextUtils.isEmpty(z.eb) && z.eb.compareTo(z.m) < 0) {
            return false;
        }
        Boolean bool = this.ed;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.xe == null) {
            this.xe = Boolean.valueOf(ix().get("use_mediation_map", false));
        }
        Boolean bool2 = this.xe;
        this.ed = bool2;
        return bool2.booleanValue();
    }

    public String od() {
        if (TextUtils.isEmpty(this.fi)) {
            this.fi = ix().get("play_component_ugen_engine_url", "");
        }
        return this.fi;
    }

    public boolean oe() {
        if (!this.ub) {
            this.ub = ix().get("session_enable", false);
        }
        return this.ub;
    }

    public boolean oj() {
        if (this.qj == Integer.MAX_VALUE) {
            this.qj = ix().get("opt_show_check", 0);
        }
        return this.qj == 1;
    }

    public int or() {
        if (this.i == Integer.MAX_VALUE) {
            this.i = ix().getInt("download_button_effect", 0);
        }
        return this.i;
    }

    public boolean ow() {
        if (this.eo == Integer.MAX_VALUE) {
            this.eo = ix().get("gesture_through_enable", 0);
        }
        return this.eo == 1;
    }

    public com.byazt.rx.st oy() {
        if (this.ja == null) {
            this.ja = com.byazt.rx.st.st(ix().get("white_check_config", ""));
        }
        return this.ja;
    }

    public boolean p() {
        if (this.q == Integer.MIN_VALUE) {
            this.q = ix().get("main_start_downloader", 0);
        }
        return this.q == 1;
    }

    public boolean pc() {
        return this.y;
    }

    public int pg() {
        return this.gf;
    }

    public JSONObject ph() {
        return this.br;
    }

    public String po() {
        if (TextUtils.isEmpty(this.hn)) {
            this.hn = ed().getString("url", "");
        }
        return this.hn;
    }

    public boolean pr() {
        return Build.VERSION.SDK_INT < this.dq;
    }

    public boolean ps() {
        if (!this.zg) {
            this.zg = ix().get("enable", true);
        }
        return this.zg;
    }

    public int px() {
        if (this.dm == Integer.MAX_VALUE) {
            this.dm = ix().get("web_upload_send_restowv", 0);
        }
        return this.dm;
    }

    public boolean qe() {
        if (this.vt == null) {
            this.vt = Boolean.valueOf(ix().get("node_line_detail_enable", false));
        }
        return this.vt.booleanValue();
    }

    public boolean qh() {
        return this.zv == 1;
    }

    public String qj() {
        if (TextUtils.isEmpty(this.wd)) {
            String str = ix().get("url_alog", "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/");
            this.wd = str;
            if (TextUtils.isEmpty(str)) {
                this.wd = "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/";
            }
        }
        return this.wd;
    }

    public String qk() {
        if (TextUtils.isEmpty(this.pr)) {
            this.pr = ix().get("ad_pkg_info_url", "apps.bytesfield.com");
        }
        if (TextUtils.isEmpty(this.pr)) {
            this.pr = "apps.bytesfield.com";
        }
        return this.pr;
    }

    public JSONObject qm() {
        if (this.oj == null) {
            String str = ix().get("download_sdk_config", "");
            this.jz = str;
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.oj = new JSONObject(this.jz);
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        }
        return this.oj;
    }

    public Set<String> r() {
        if (this.au.size() == 0) {
            return null;
        }
        return this.au;
    }

    public JSONObject rh() {
        return this.ik;
    }

    public int rr() {
        if (this.gv == Integer.MAX_VALUE) {
            this.gv = ix().get("webview_cache_count", 0);
        }
        int i = this.gv;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public boolean rt() {
        if (this.st == 0) {
            this.st = ix().get("launch_strategy", 0);
        }
        return this.st == 1;
    }

    public int s() {
        if (this.re == Integer.MAX_VALUE) {
            this.re = ix().get("web_upload_enable", 0);
        }
        return this.re;
    }

    public List<String> sj() {
        if (this.s + bn.e < System.currentTimeMillis()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.sp.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public JSONObject sl() {
        if (this.ur == null) {
            String str = ix().get("settings_json_str", "");
            if (!TextUtils.isEmpty(str)) {
                String l = com.byazt.hd.st.l(str);
                if (!TextUtils.isEmpty(l)) {
                    try {
                        this.ur = new JSONObject(l);
                    } catch (JSONException e) {
                        ax.st(e);
                    }
                }
            }
        }
        return this.ur;
    }

    public long sn() {
        if (this.xr == -1) {
            this.xr = ix().get("gnd_prefetch_cache_ttl", 0L);
        }
        return this.xr;
    }

    public Set<String> sp() {
        Set<String> set;
        if (this.mi.isEmpty() && (set = ix().get("web_upload_content_type", Collections.synchronizedSet(new HashSet()))) != null && set.size() != 0) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                this.mi.add(it.next());
            }
        }
        return this.mi;
    }

    @Override // com.byazt.kl.eb
    public synchronized void st() {
        ix();
        this.fq = true;
        this.n = this.l.get("adlog_exception_batch", 100);
        this.zr = this.l.get("url_stats", "api-access.pangolin-sdk-toutiao1.com");
        this.cb = this.l.get("open_mini_game", 1);
        this.u = this.l.get("img_bucket", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/");
        this.yx = this.l.get("enable_apm_pv", false);
        this.wd = this.l.get("url_alog", "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/");
        this.rt = this.l.get("xpath", "");
        this.gu = this.l.get("data_time", 0L);
        this.co = this.l.get("fetch_template", 3600);
        this.zh = this.l.get("vbtt", 5);
        this.yq = this.l.get("template_ids", this.bq);
        this.b = this.l.get("pyload_h5", this.bq);
        this.f3797a = by.st(this.l.get("insert_js_config", this.bq));
        this.an = this.l.get("splash_check_type", 1);
        this.tf = this.l.get("adlog_debug", 0);
        this.aa = this.l.get("adlog_batch", 10);
        this.o = this.l.get("adlog_interval", 5000L);
        this.ek = this.l.get("enable_kite", 0);
        this.n = this.l.get("adlog_exception_batch", 100);
        this.oy = this.l.get("adlog_monitor", 1);
        this.p = this.l.get("enable_ttvideo", -1);
        this.x = this.l.get("enable_zaid", 0);
        this.c = this.l.get("player_stats_check_switch", 1);
        this.g = this.l.get("enable_cdn_opt", 0);
        this.i = this.l.get("download_button_effect", 0);
        this.vu = this.l.get("enable_dl_ext", this.vz);
        this.uj = this.l.get("ext_use_type", this.wg);
        this.qm = this.l.get("enable_glgpu", 0);
        this.st = this.l.get("launch_strategy", 0);
        this.gi = this.l.get("dl_popup_duration", 1000);
        this.qj = this.l.get("opt_show_check", 0);
        this.jj = jf.l(this.l.get("tpl_timeout_ctrl", ""));
        MultiWebview.setMaxWebViewCount(this.l.get("open_webview_count", 0));
        String str = this.l.get("digest", "");
        if (!TextUtils.isEmpty(str)) {
            try {
                this.zw = new JSONObject(str);
            } catch (Exception e) {
                ax.st(e);
            }
        }
        String str2 = this.l.get("pitaya_general_settings", "");
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.jn = new JSONObject(str2);
            } catch (Exception e2) {
                ax.st(e2);
            }
        }
        String str3 = this.l.get("dl_notification", "");
        if (!TextUtils.isEmpty(str3)) {
            try {
                this.iv = new JSONObject(str3);
            } catch (Exception unused) {
            }
        }
        String str4 = this.l.get("live_stream_cof", "");
        if (!TextUtils.isEmpty(str4)) {
            try {
                this.yj = new JSONObject(str4);
            } catch (Exception e3) {
                ax.k("parse exception", "e:" + e3.getMessage());
            }
        }
        String str5 = this.l.get("volume", "");
        if (!TextUtils.isEmpty(str5)) {
            try {
                this.ps = new JSONObject(str5);
            } catch (Exception unused2) {
            }
        }
        String str6 = this.l.get("brightness", "");
        if (!TextUtils.isEmpty(str5)) {
            try {
                this.ik = new JSONObject(str6);
            } catch (Exception unused3) {
            }
        }
        String str7 = this.l.get("video_start", "");
        if (!TextUtils.isEmpty(str5)) {
            try {
                this.oe = new JSONObject(str7);
            } catch (Exception unused4) {
            }
        }
        this.vf = this.l.get("disable_show_url", 0);
        String str8 = this.l.get("sensor_direction", "");
        if (!TextUtils.isEmpty(str8)) {
            try {
                this.rr = new JSONObject(str8);
            } catch (Exception e4) {
                ax.k("parse ex", "e:" + e4.getMessage());
            }
        }
        String str9 = this.l.get("pitaya_business_conf", "");
        if (!TextUtils.isEmpty(str9)) {
            try {
                this.ey = new JSONObject(str9);
            } catch (Exception e5) {
                ax.k("parse exception", "e:" + e5.getMessage());
            }
        }
        String str10 = this.l.get("http_drop", "");
        if (!TextUtils.isEmpty(str10)) {
            try {
                this.ez = new JSONObject(str10);
            } catch (Exception e6) {
                ax.st(e6);
            }
        }
        this.id = this.l.get("stats_batch", 5);
        this.w = this.l.get("max_memory_event_count", 10000);
        this.gh = this.l.get("switch_audio_focus", 0);
        this.z = this.l.get("download_receiver_enable", 1);
        this.ca = this.l.get("event_switch", this.el);
        this.ix = this.l.get("pre_fetch_cnt", 10);
        this.ds = this.l.get("if_both_open", 0);
        this.j = this.l.get("tpl_infos", this.bq);
        this.xr = this.l.get("gnd_prefetch_cache_ttl", 0L);
        this.we = this.l.get("gnd_prefetch_cache_size", 5);
        this.oc = this.l.get("global_sample", 1.0f);
        this.nh = this.l.get("app_list_control", 0);
        this.hu = this.l.get("max_tpl_cnts", 100);
        this.nb = this.l.get("fetch_tpl_timeout_ctrl", 5000);
        this.dv = this.l.get("interact_show_after_time", 500);
        this.od = this.l.get("fetch_tpl_timeout_ctrl_bad_device", 300);
        this.qk = this.l.get("tpl_render_error_rate_h5", 4.5f);
        this.ws = this.l.get("tpl_enable_render_timeout_opt", false);
        this.eg = this.l.get("tpl_render_error_rate_native", 1.0f);
        this.cz = this.l.get("enable", false);
        this.mj = this.l.get("mid_value", 8.5f);
        this.lk = this.l.get("low_value", 7.3f);
        this.or = this.l.get("open_single_abi", false);
        this.vn = this.l.get("show_callback_mult", 0);
        this.gv = this.l.get("webview_cache_count", 0);
        this.er = this.l.get("webview_cache_count_v3", 0);
        this.ow = this.l.get("webview_render_concurrent_count", 2);
        this.jx = this.l.get("policy_url", af);
        this.xe = Boolean.valueOf(this.l.get("use_mediation_map", false));
        this.s = this.l.get("hit_app_list_time", 0L);
        this.sp.clear();
        this.dw = this.l.get("apm_pv_config", "");
        this.h = this.l.get("dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
        this.fi = this.l.get("play_component_ugen_engine_url", "");
        this.pr = this.l.get("ad_pkg_info_url", "apps.bytesfield.com");
        this.xb = this.l.get("sp_key_if_sp_cache", 1);
        this.e = this.l.get("express_gesture_enable", 0);
        this.f = this.l.get("opt_click_chain", 0);
        this.q = this.l.get("main_start_downloader", 0);
        this.iy = this.l.get("app_express_gesture_priority", -1);
        this.sw = this.l.get("splash_close_text", "跳过");
        this.vr = this.l.get("network_module", 1);
        com.byazt.jb.st.st().st(this.vr != 2);
        this.re = this.l.get("web_upload_enable", 0);
        Set<String> set = this.l.get("web_upload_content_type", Collections.synchronizedSet(new HashSet()));
        this.mi.clear();
        if (set != null && set.size() != 0) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                this.mi.add(it.next());
            }
        }
        this.dm = this.l.get("web_upload_send_restowv", 0);
        this.lg = this.l.get("web_upload_max_single_file", 2);
        this.m = this.l.get("web_upload_max_zip_file", 5);
        this.ax = this.l.get("web_upload_max_retry", 0);
        this.sl = this.l.get("web_upload_report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
        this.t = this.l.get("web_upload_storage_type", 0);
        this.v = this.l.get("web_upload_report_only_wifi", 0);
        Set<String> set2 = this.l.get("hit_app_list_data", Collections.synchronizedSet(new HashSet()));
        if (set2 != null && !set2.isEmpty()) {
            Iterator<String> it2 = set2.iterator();
            while (it2.hasNext()) {
                this.sp.add(it2.next());
            }
        }
        synchronized (this.px) {
            try {
                this.px.clear();
                Set<String> set3 = this.l.get("scheme_list_data", Collections.synchronizedSet(new HashSet()));
                if (set3 != null && !set3.isEmpty()) {
                    Iterator<String> it3 = set3.iterator();
                    while (it3.hasNext()) {
                        this.px.add(it3.next());
                    }
                }
            } finally {
            }
        }
        synchronized (this.au) {
            try {
                this.au.clear();
                Set<String> set4 = this.l.get("top_scheme_list_data", Collections.synchronizedSet(new HashSet()));
                if (set4 != null && !set4.isEmpty()) {
                    Iterator<String> it4 = set4.iterator();
                    while (it4.hasNext()) {
                        this.au.add(it4.next());
                    }
                }
            } finally {
            }
        }
        String str11 = this.l.get("download_sdk_config", "");
        this.jz = str11;
        if (!TextUtils.isEmpty(str11)) {
            try {
                this.oj = new JSONObject(this.jz);
            } catch (JSONException e7) {
                ax.l("TTSdkSettings", e7);
            }
        }
        String str12 = this.l.get("thread_config", "");
        if (!TextUtils.isEmpty(str12)) {
            try {
                this.r = new JSONObject(str12);
                com.byazt.oz.st.ix();
            } catch (JSONException e8) {
                ax.l("TTSdkSettings", e8);
            }
        }
        this.ce = this.l.get("call_stack_rate", 0.0f);
        this.jr = this.l.get("read_video_from_cache", 1);
        this.hp = this.l.get("brand_video_cache_count", 2);
        this.us = this.l.get("enable_bw_screen_detection", false);
        this.jm = this.l.get("splash_card_show_max_count", 3);
        this.ab = com.byazt.uk.ix.st(this.l.get("clog_config", this.bq));
        this.mp = com.byazt.on.k.st(this.l.get("oncall_upload", ""));
        this.wy = this.l.get("feedback_opt", 1);
        this.y = this.l.get("check_live_room", false);
        this.kg = this.l.get("can_init_live", true);
        this.to = this.l.get("new_app_list", false);
        String str13 = this.l.get("plugin_update_state", "");
        if (!TextUtils.isEmpty(str13)) {
            try {
                this.ci = new JSONObject(str13);
            } catch (JSONException e9) {
                ax.st(e9);
            }
        }
        String str14 = this.l.get("antispam_autoclick_detect", "");
        if (!TextUtils.isEmpty(str14)) {
            try {
                this.dl = new JSONObject(str14);
                com.byazt.ze.st ix = dw.ix();
                if (ix != null) {
                    ix.updateHARSettings(this.dl);
                }
            } catch (JSONException e10) {
                ax.st(e10);
            }
        }
        String str15 = this.l.get("plugin_retry_opt", "");
        if (!TextUtils.isEmpty(str15)) {
            try {
                this.hx = new JSONObject(str15);
            } catch (JSONException e11) {
                ax.st(e11);
            }
        }
        String str16 = this.l.get("plugin_downloader_settings", "");
        if (!TextUtils.isEmpty(str16)) {
            try {
                this.br = new JSONObject(str16);
            } catch (JSONException e12) {
                ax.st(e12);
            }
        }
        String str17 = this.l.get("app_live_config", "");
        if (!TextUtils.isEmpty(str17)) {
            try {
                this.pg = ix.st(new JSONObject(str17));
            } catch (JSONException unused5) {
            }
        }
        String str18 = this.l.get("pglam", "");
        if (!TextUtils.isEmpty(str18)) {
            try {
                JSONObject jSONObject = new JSONObject(str18);
                this.iz = jSONObject;
                com.byazt.iv.eb.st(jSONObject);
            } catch (JSONException e13) {
                ax.st(e13);
            }
        }
        this.za = this.l.get("pglam_main_enable", 0);
        this.lx = this.l.get("pglam_dns_check_enable", 0);
        this.sn = this.l.get("pglam_clazz_check", "");
        this.wp = this.l.get("ud_enable", 1);
        this.su = ed().getInt("is_kv_cache_type", 0);
        this.bn = ed().getInt("kv_init_type", 0);
        this.f3800tv = this.l.get("open_dl_type", 0);
        this.lu = this.l.get("app_dl_scheme_list", "");
        int i = this.l.get("lp_url_sw", 0);
        this.aq = i;
        if (i == 1) {
            this.mr = kj().get("lp_list", "");
        }
        this.sv = ed().getString("md5", "");
        String string = ed().getString("url", "");
        this.hn = string;
        com.byazt.cg.st.st(this.sv, string);
        this.nr = this.l.get("is_open_isw", 1);
        String str19 = this.l.get("live_sdk_conf", this.bq);
        if (!TextUtils.isEmpty(str19)) {
            this.yi = tp.st(str19);
        }
        this.eb = this.l.get("npth_enable_type", 0);
        this.fh = this.l.get("scheme_get_type", 0);
        this.gc = this.l.get("scheme_get_num", 1);
        this.f3799kr = this.l.get("if_query_all_package", 0);
        this.fm = this.l.get("is_sp_send_meta", true);
        this.fk = mi.st(this.l.get("opt_config", ""));
        this.lo = re.st(this.l.get("kv_config", ""));
        this.ai = this.l.get("is_first_plugin_resources", false);
        this.td = this.l.get("m_vids_join", 0);
        this.dq = this.l.get("mini_event_upload_version", 0);
        this.pc = this.l.get("bg_web_readd_t", 3000L);
        this.sx = this.l.get("title_priority", 0);
        this.zo = this.l.get("splash_video_opt_enable", 0);
        this.jf = this.l.get("support_live_code", -1);
        this.eo = this.l.get("gesture_through_enable", 0);
        this.lv = this.l.get("disable_effects", 0);
        this.vc = this.l.get("refresh_req_num", 2);
        this.f3798io = this.l.get("refresh_max_times", 1);
        this.cr = this.l.get("settings_open", 1);
        this.bv = this.l.get("shake_trigger_control", 0);
        this.dk = this.l.get("preload_switch", false);
        this.qe = this.l.get("cache_ana_lru_switch", false);
        this.qh = this.l.get("cache_ana_expire_switch", false);
        this.xv = this.l.get("preload_time_point", 0);
        this.ld = this.l.get("is_adapt_density", true);
        this.fj = this.l.get("is_adapt_landscape", true);
        this.gn = this.l.get("app_info_cache_switch", false);
        this.np = this.l.get("disable_easy_playable", true);
        this.pu = this.l.get("enable_target_34", 1);
        try {
            String str20 = this.l.get("dex_strategy", "");
            if (!TextUtils.isEmpty(str20)) {
                this.pf = new JSONObject(str20);
            }
        } catch (JSONException unused6) {
        }
        this.dp = this.l.get("disable_repeat_render", true);
        this.wl = this.l.get("status_bar_adapt", 1);
        this.gf = this.l.get("jump_shield_short_duration", 1000);
        this.ng = this.l.get("replace_dummy_video", 1);
        this.oa = this.l.get("template_pull_timeout", -1);
        this.fc = this.l.get("template_pull_type", 0);
        this.tj = this.l.get("view_check_by_window", false);
        this.mm = this.l.get("shake_twist_bind_show", false);
        this.sc = this.l.get("view_check_by_click", false);
        this.ev = Boolean.valueOf(this.l.get("node_line_enable", false));
        this.vt = Boolean.valueOf(this.l.get("node_line_detail_enable", false));
        this.zg = this.l.get("enable", true);
        this.ub = this.l.get("session_enable", false);
        this.bh = this.l.get("ignore_query_result", false);
        v(this.l.get("lottie_composition_cache_size", 20));
        t();
        this.zv = this.l.get("endcard_lazy", 0);
        this.vg = this.l.get("is_adapt_two_finger", 0);
        com.byazt.tmb.vr.ix(this.l);
        s.ix(this.l);
        com.byazt.tmb.dm.st(this.l);
        ab.st(this.l);
        com.byazt.tmb.y.st(this.l);
        a.ix(this.l);
        p.st(this.l);
        String str21 = this.l.get("video_cache_config", "");
        if (!TextUtils.isEmpty(str21)) {
            try {
                JSONObject jSONObject2 = new JSONObject(str21);
                this.tk = jSONObject2;
                com.byazt.x.st.st(jSONObject2);
            } catch (JSONException e14) {
                ax.st(e14);
            }
        }
        String str22 = this.l.get("log_rate_conf", "");
        if (!TextUtils.isEmpty(str22)) {
            try {
                this.sj = new JSONObject(str22);
            } catch (Exception unused7) {
            }
        }
        try {
            this.qi = this.l.get("ad_slot_conf_block", "");
            JSONObject jSONObject3 = new JSONObject(this.qi);
            if (jSONObject3.length() > 0) {
                this.kj.clear();
                Iterator<String> keys = jSONObject3.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    this.kj.put(next, jSONObject3.opt(next));
                }
            }
        } catch (Exception unused8) {
        }
        ax();
        com.byazt.nj.st.st(true);
    }

    public boolean su() {
        if (this.jr == Integer.MAX_VALUE) {
            this.jr = ix().get("read_video_from_cache", 1);
        }
        return this.jr == 1;
    }

    public boolean sv() {
        return this.fk.l;
    }

    public int sw() {
        return this.fc;
    }

    public int sx() {
        return this.lx;
    }

    public void t() {
        com.byazt.lw.re.st().st(this.l.get("req_exemption_cfg", ""));
    }

    public boolean td() {
        return this.sc;
    }

    public by tf() {
        if (this.f3797a == null) {
            this.f3797a = by.st(ix().get("insert_js_config", ""));
        }
        return this.f3797a;
    }

    public List<String> tk() {
        if (this.s + bn.e < System.currentTimeMillis()) {
            return null;
        }
        Map<String, Boolean> ix = com.byazt.iv.z.ix(86400000L);
        ArrayList arrayList = new ArrayList();
        synchronized (this.px) {
            try {
                for (String str : this.px) {
                    if (!ix.containsKey(str.replaceAll("[&\\?]?tt_csj_scheme_priority=[^&]*", ""))) {
                        arrayList.add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList, new Comparator<String>() { // from class: com.byazt.kl.v.4
            @Override // java.util.Comparator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public int compare(String str2, String str3) {
                try {
                    return Integer.parseInt(Uri.parse(str2).getQueryParameter("tt_csj_scheme_priority")) - Integer.parseInt(Uri.parse(str3).getQueryParameter("tt_csj_scheme_priority"));
                } catch (Throwable unused) {
                    return 0;
                }
            }
        });
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, ((String) arrayList.get(i)).replaceAll("[&\\?]?tt_csj_scheme_priority=[^&]*", ""));
        }
        return arrayList;
    }

    public int to() {
        return this.wl;
    }

    public int tp() {
        if (this.ix == 10) {
            this.ix = ix().get("pre_fetch_cnt", 10);
        }
        return this.ix;
    }

    public boolean tv() {
        return this.tj;
    }

    public boolean u() {
        return this.fh != 1;
    }

    public boolean ub() {
        return this.cz;
    }

    public boolean uh() {
        if (this.ca == this.el) {
            this.ca = ix().get("event_switch", this.el);
        }
        return this.ca == 1;
    }

    public boolean uj() {
        if (this.oc == 2.1474836E9f) {
            this.oc = ix().get("global_sample", 1.0f);
        }
        return com.byazt.uz.ix.st(this.oc, false);
    }

    public boolean us() {
        if (this.nh == Integer.MAX_VALUE) {
            this.nh = ix().get("app_list_control", 0);
        }
        return this.nh == 1;
    }

    public int ut() {
        if (this.id == 3) {
            this.id = ix().get("stats_batch", 5);
        }
        int i = this.id;
        if (i <= 0 || i > 100) {
            return 5;
        }
        return i;
    }

    public JSONObject vc() {
        return this.ci;
    }

    public boolean vf() {
        if (!this.ws) {
            this.ws = ix().get("tpl_enable_render_timeout_opt", false);
        }
        return this.ws;
    }

    public boolean vr() {
        if (this.vu == this.vz) {
            this.vu = ix().get("enable_dl_ext", this.vz);
        }
        return this.vu == 1;
    }

    public boolean vu() {
        return wg() == 1;
    }

    public JSONObject vz() {
        return this.r;
    }

    public JSONObject w() {
        if (this.ez == null) {
            String str = ix().get("http_drop", "");
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.ez = new JSONObject(str);
                } catch (Exception e) {
                    ax.st(e);
                }
            }
        }
        return this.ez;
    }

    public tp wd() {
        return this.yi;
    }

    public mi we() {
        return this.fk;
    }

    public int wg() {
        if (this.an == Integer.MAX_VALUE) {
            this.an = ix().get("splash_check_type", 1);
        }
        return this.an;
    }

    public int wp() {
        if (this.pu == Integer.MAX_VALUE) {
            this.pu = ix().get("enable_target_34", 1);
        }
        return this.pu;
    }

    public int ws() {
        return com.byazt.eb.eb.st().lg();
    }

    public boolean ww() {
        return this.dk;
    }

    public long wy() {
        if (this.o == 2147483647L) {
            this.o = ix().get("adlog_interval", 5000L);
        }
        return this.o;
    }

    public String x() {
        if (TextUtils.isEmpty(this.zr)) {
            String str = ix().get("url_stats", "api-access.pangolin-sdk-toutiao1.com");
            this.zr = str;
            if (TextUtils.isEmpty(str)) {
                this.zr = "api-access.pangolin-sdk-toutiao1.com";
            }
        }
        return this.zr;
    }

    public long xb() {
        if (this.pc == 2147483647L) {
            this.pc = ix().get("bg_web_readd_t", 3000L);
        }
        return this.pc;
    }

    public re xr() {
        return this.lo;
    }

    public boolean xv() {
        return this.bh;
    }

    public int y() {
        if (this.aa == Integer.MAX_VALUE) {
            this.aa = ix().get("adlog_batch", 10);
        }
        return this.aa;
    }

    public int yb() {
        return this.su;
    }

    public int ye() {
        return this.xv;
    }

    public JSONObject yi() {
        return this.oe;
    }

    public float yj() {
        if (this.qk == 0.0f) {
            this.qk = ix().get("tpl_render_error_rate_h5", 4.5f);
        }
        return this.qk;
    }

    public boolean yq() {
        if (this.gh == Integer.MAX_VALUE) {
            this.gh = ix().get("switch_audio_focus", 0);
        }
        return this.gh == 1;
    }

    public int yx() {
        int i = this.gc;
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    public boolean z() {
        if (this.tf == Integer.MAX_VALUE) {
            this.tf = ix().get("adlog_debug", 0);
        }
        return this.tf == 1;
    }

    public boolean za() {
        return this.fq;
    }

    public boolean zc() {
        return this.qh;
    }

    public boolean zg() {
        if (this.wp == 1) {
            this.wp = ix().get("ud_enable", 1);
        }
        return this.wp == 1;
    }

    public JSONObject zh() {
        return this.iv;
    }

    public String[] zo() {
        String str = this.sn;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return this.sn.split(UrlConst.PRD_KEY);
    }

    public boolean zr() {
        if (this.cr == Integer.MAX_VALUE) {
            this.cr = ix().get("settings_open", 1);
        }
        return this.cr == 1;
    }

    public long zw() {
        if (this.uj == this.wg) {
            this.uj = ix().get("ext_use_type", this.wg);
        }
        return this.uj;
    }

    private static st k(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("code_id");
        boolean st = wy.st(jSONObject, "enable_bidding_cache", false);
        long st2 = wy.st(jSONObject, "bidding_cache_skip_time", 0L);
        boolean st3 = wy.st(jSONObject, "enable_bidding_pre_fetch", false);
        int st4 = wy.st(jSONObject, "auto_play", 1);
        int st5 = wy.st(jSONObject, "rv_preload", 2);
        int st6 = wy.st(jSONObject, "nv_preload", 1);
        int st7 = wy.st(jSONObject, "sp_preload", 0);
        int st8 = wy.st(jSONObject, "skip_time_displayed", 0);
        int st9 = wy.st(jSONObject, "reg_creative_control", 1);
        int st10 = wy.st(jSONObject, "rv_skip_time", 0);
        int st11 = wy.st(jSONObject, "iv_skip_time", 0);
        int st12 = wy.st(jSONObject, "stop_time", 1500);
        boolean st13 = wy.st(jSONObject, "close_on_click", false);
        int st14 = wy.st(jSONObject, "splash_load_type", 2);
        int st15 = wy.st(jSONObject, "splash_buffer_time", 100);
        int st16 = wy.st(jSONObject, "time_out_control", 2000);
        int st17 = wy.st(jSONObject, "time_out_control_type", 0);
        int st18 = wy.st(jSONObject, "slot_type", -1);
        return st.st().st(optString).dm(st4).lg(st5).m(st6).v(st8).sl(st9).re(st10).k(st7).eb(st12).l(st16).t(st14).ax(st15).mi(st11).l(st13).ek(st17).st(st2).ix(st).st(st3).ix(st18).st(wy.st(jSONObject, "refresh_rit_sw", 0));
    }

    public boolean ek(String str) {
        return iy(str).ix() == 1;
    }

    @Override // com.byazt.kl.eb
    public void l(final JSONObject jSONObject) {
        eb(jSONObject);
        this.h = st(jSONObject, "dyn_draw_engine_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/renderer/package.json");
        this.fi = jSONObject.optString("play_component_ugen_engine_url", "");
        this.eu = jSONObject.optString("ads_url", "api-access.pangolin-sdk-toutiao.com");
        this.wd = jSONObject.optString("app_log_url", "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/");
        this.rt = jSONObject.optString("xpath");
        this.zw = jSONObject.optJSONObject("digest");
        this.gu = jSONObject.optLong("data_time");
        JSONObject optJSONObject = jSONObject.optJSONObject("feq_policy");
        eb.ix ixVar = new eb.ix();
        if (optJSONObject != null) {
            ixVar.st(optJSONObject.optLong("duration") * 1000);
            ixVar.st(optJSONObject.optInt("max"));
            ixVar.st((float) optJSONObject.optDouble("agg_multiple"));
        }
        this.zh = jSONObject.optInt("vbtt", 5);
        this.co = jSONObject.optInt("fetch_tpl_interval", 3600);
        this.jx = jSONObject.optString("privacy_url", af);
        this.xe = Boolean.valueOf(jSONObject.optBoolean("use_mediation_map"));
        JSONObject optJSONObject2 = jSONObject.optJSONObject("abtest");
        if (optJSONObject2 != null) {
            ixVar.st(optJSONObject2.optString("version"));
            ixVar.ix(optJSONObject2.optString(RemoteMessageConst.MessageBody.PARAM));
        } else {
            com.byazt.eb.eb.st().mi();
        }
        this.jr = jSONObject.optInt("read_video_from_cache", 1);
        this.us = jSONObject.optBoolean("enable_bw_screen_detection", false);
        re(jSONObject.optJSONObject("web_upload"));
        JSONObject optJSONObject3 = jSONObject.optJSONObject("log_rate_conf");
        this.sj = optJSONObject3;
        if (optJSONObject3 != null) {
            this.oc = (float) optJSONObject3.optDouble("global_sample", 1.0d);
            if (this.sj.has("call_stack_rate")) {
                this.ce = (float) this.sj.optDouble("call_stack_rate");
            } else {
                this.ce = this.oc;
            }
        } else {
            this.oc = 1.0f;
        }
        this.b = jSONObject.optString("pyload_h5");
        this.f3797a = by.st(jSONObject.optJSONObject("insert_js_config"));
        this.an = mi(jSONObject);
        ax.k("splashLoad", "setting-》mSplashCheckType=" + this.an);
        this.ds = jSONObject.optInt("if_both_open", 0);
        this.d = jSONObject.optInt("support_tnc", Integer.MAX_VALUE);
        this.nh = jSONObject.optInt("al", 1);
        this.hu = jSONObject.optInt("max_tpl_cnts", 100);
        com.byazt.eb.l.st().st(jSONObject);
        JSONObject optJSONObject4 = jSONObject.optJSONObject("app_common_config");
        if (optJSONObject4 != null) {
            this.zr = optJSONObject4.optString("stats_url", "api-access.pangolin-sdk-toutiao1.com");
            this.cb = optJSONObject4.optInt("mini_game_preload", 1);
            this.u = optJSONObject4.optString("img_bucket", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/");
            this.yx = optJSONObject4.optBoolean("enable_apm_pv", false);
            this.or = optJSONObject4.optBoolean("open_single_abi", false);
            this.vn = optJSONObject4.optBoolean("show_callback_mult", false) ? 1 : 0;
            this.nb = optJSONObject4.optInt("fetch_tpl_timeout_ctrl", 5000);
            this.dv = optJSONObject4.optInt("interact_show_after_time", 500);
            this.od = optJSONObject4.optInt("fetch_tpl_timeout_ctrl_bad_device", 300);
            this.qk = (float) optJSONObject4.optDouble("tpl_render_error_rate_h5", 4.5d);
            this.eg = (float) optJSONObject4.optDouble("tpl_render_error_rate_native", 1.0d);
            this.ws = optJSONObject4.optBoolean("tpl_enable_render_timeout_opt", false);
            String optString = optJSONObject4.optString("tpl_timeout_ctrl");
            if (!TextUtils.isEmpty(optString)) {
                this.jj = jf.l(optString);
            }
            this.xb = optJSONObject4.optInt("if_sp_cache", 1);
            ixVar.st(optJSONObject4.optBoolean("is_spl_cache_remove_change", false));
            this.e = optJSONObject4.optInt("express_gesture_enable", 0);
            this.f = optJSONObject4.optInt("opt_click_chain", 0);
            this.q = optJSONObject4.optInt("main_start_downloader", 0);
            this.iy = optJSONObject4.optInt("app_express_gesture_priority", -1);
            this.gv = optJSONObject4.optInt("webview_cache_count", 0);
            this.er = optJSONObject4.optInt("webview_cache_count_v3", 0);
            this.ow = optJSONObject4.optInt("webview_render_concurrent_count", 2);
            this.pr = optJSONObject4.optString("ad_pkg_info_url", "apps.bytesfield.com");
            this.sw = optJSONObject4.optString("splash_close_text", "跳过");
            this.vr = optJSONObject4.optInt("network_module", 1);
            ixVar.ix(optJSONObject4.optInt("cypher_version", PushConsts.SET_FENCE_LABELS_ERROR_NULL));
            com.byazt.jb.st.st().st(this.vr != 2);
            this.tf = optJSONObject4.optInt("adlog_debug", 0);
            this.aa = optJSONObject4.optInt("adlog_batch", 10);
            this.o = optJSONObject4.optLong("adlog_interval", 5000L);
            this.ek = optJSONObject4.optInt("enable_kite", 0);
            this.n = optJSONObject4.optInt("adlog_exception_batch", 100);
            this.oy = optJSONObject4.optInt("adlog_monitor", 1);
            this.p = optJSONObject4.optInt("enable_ttvideo", -1);
            this.x = optJSONObject4.optInt("enable_zaid", 0);
            this.c = optJSONObject4.optInt("player_stats_check_switch", 1);
            this.g = optJSONObject4.optInt("enable_cdn_opt", 0);
            this.i = optJSONObject4.optInt("download_button_effect", 0);
            this.uj = optJSONObject4.optLong("ext_use_type", this.wg);
            this.qm = optJSONObject4.optInt("enable_glgpu", 0);
            this.vu = optJSONObject4.optInt("enable_dl_ext", this.vz);
            this.z = optJSONObject4.optInt("download_receiver_enable", 1);
            this.st = optJSONObject4.optInt("launch_strategy", 0);
            this.gi = optJSONObject4.optInt("dl_popup_duration", 1000);
            this.qj = optJSONObject4.optInt("opt_show_check", 0);
            this.bv = optJSONObject4.optInt("shake_trigger_control", 0);
            this.jn = optJSONObject4.optJSONObject("pitaya_general_settings");
            this.ez = optJSONObject4.optJSONObject("http_drop");
            this.id = optJSONObject4.optInt("stats_batch", 5);
            this.w = optJSONObject4.optInt("max_memory_event_count", 10000);
            this.yj = optJSONObject4.optJSONObject("live_stream_cof");
            this.iv = optJSONObject4.optJSONObject("dl_notification");
            this.vf = optJSONObject4.optInt("disable_show_url", 0);
            this.ps = optJSONObject4.optJSONObject("volume");
            this.ik = optJSONObject4.optJSONObject("brightness");
            this.oe = optJSONObject4.optJSONObject("video_start");
            this.rr = optJSONObject4.optJSONObject("sensor_direction");
            this.ey = optJSONObject4.optJSONObject("pitaya_business_conf");
            ixVar.l(optJSONObject4.optInt("spl_cache_conf", 14));
            ixVar.k(optJSONObject4.optInt("spl_thread_conf", 1));
            ixVar.eb(optJSONObject4.optInt("spl_common_conf", 0));
            ixVar.re(optJSONObject4.optInt("spl_cache_expired", 0));
            ixVar.l(optJSONObject4.optString("drop_cache_black_conf", ""));
            ixVar.st(this.ey);
            ixVar.mi(optJSONObject4.optInt("splash_render_timeout_backup", 100));
            JSONObject optJSONObject5 = optJSONObject4.optJSONObject("client_intelligence_conf");
            if (optJSONObject5 != null) {
                this.zc = optJSONObject5.optBoolean("net_rating");
                this.hf = optJSONObject5.optJSONObject("net_rating_config");
                this.ye = optJSONObject5.optBoolean("device_rating");
            }
            JSONObject optJSONObject6 = optJSONObject4.optJSONObject("bytebench_rating");
            if (optJSONObject6 != null) {
                this.cz = optJSONObject6.optBoolean("enable");
                this.mj = (float) optJSONObject6.optDouble("mid_value");
                this.lk = (float) optJSONObject6.optDouble("low_value");
            }
            this.zg = true;
            this.ht.add(1);
            this.ht.add(3);
            this.ht.add(5);
            this.ub = true;
            JSONObject optJSONObject7 = optJSONObject4.optJSONObject("realtime_feature");
            if (optJSONObject7 != null) {
                this.zg = optJSONObject7.optBoolean("enable", true);
                JSONArray optJSONArray = optJSONObject7.optJSONArray("time_window");
                this.ht.clear();
                if (optJSONArray != null) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        this.ht.add(Integer.valueOf(optJSONArray.optInt(i)));
                    }
                } else {
                    this.ht.add(1);
                    this.ht.add(3);
                    this.ht.add(5);
                }
                this.ub = optJSONObject7.optBoolean("session_enable", false);
            }
            this.ca = optJSONObject4.optInt("event_switch", this.el);
            this.gh = optJSONObject4.optInt("switch_audio_focus", 0);
            this.dw = optJSONObject4.optString("apm_pv_config", "");
            this.jm = optJSONObject4.optInt("splash_card_show_max_count", 3);
            this.ix = optJSONObject4.optInt("pre_fetch_cnt", 10);
            this.we = optJSONObject4.optInt("gnd_prefetch_cache_size", 5);
            this.xr = optJSONObject4.optLong("gnd_prefetch_cache_ttl", 0L);
            this.ja = com.byazt.rx.st.st(optJSONObject4.optJSONObject("white_check_config"));
            this.fh = optJSONObject4.optInt("scheme_get_type", 0);
            this.gc = optJSONObject4.optInt("scheme_get_num", 1);
            this.f3799kr = optJSONObject4.optInt("if_query_all_package", 0);
            this.ab = com.byazt.uk.ix.st(optJSONObject4.optJSONObject("clog_config"));
            this.mp = com.byazt.on.k.st(optJSONObject4.optJSONObject("oncall_upload"));
            this.wy = optJSONObject4.optInt("feedback_opt", 1);
            this.y = optJSONObject4.optBoolean("check_live_room", false);
            JSONObject optJSONObject8 = optJSONObject4.optJSONObject("pglam");
            this.iz = optJSONObject8;
            if (optJSONObject8 != null) {
                com.byazt.iv.eb.st(optJSONObject8);
                this.za = this.iz.optInt("pglam_main_enable", 0);
                this.lx = this.iz.optInt("pglam_dns_check_enable", 0);
                this.sn = this.iz.optString("pglam_clazz_check", "");
            }
            this.wp = optJSONObject4.optInt("ud_enable", 1);
            this.r = optJSONObject4.optJSONObject("thread_config");
            com.byazt.oz.st.ix();
            this.to = optJSONObject4.optBoolean("new_app_list", false);
            this.pg = ix.st(optJSONObject4.optJSONObject("app_live_config"));
            this.ci = optJSONObject4.optJSONObject("plugin_update_state");
            this.dl = optJSONObject4.optJSONObject("antispam_autoclick_detect");
            com.byazt.ze.st ix = dw.ix();
            if (ix != null) {
                ix.updateHARSettings(this.dl);
            }
            this.nr = optJSONObject4.optInt("is_open_isw", 1);
            this.su = optJSONObject4.optInt("is_kv_cache_type", 0);
            this.bn = optJSONObject4.optInt("kv_init_type", 0);
            this.f3800tv = optJSONObject4.optInt("open_dl_type", 0);
            this.lu = optJSONObject4.optString("app_dl_scheme_list", "");
            int optInt = optJSONObject4.optInt("lp_url_sw", 0);
            this.aq = optInt;
            if (optInt == 1) {
                this.mr = optJSONObject4.optString("lp_list", "");
            }
            JSONObject optJSONObject9 = optJSONObject4.optJSONObject("uchain");
            if (optJSONObject9 != null) {
                String optString2 = optJSONObject9.optString("md5", "");
                String optString3 = optJSONObject9.optString("url", "");
                if (!TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
                    this.sv = optString2;
                    this.hn = optString3;
                }
            }
            com.byazt.cg.st.st(this.sv, this.hn);
            this.td = optJSONObject4.optInt("m_vids_join", 0);
            this.dq = optJSONObject4.optInt("mini_event_upload_version", 0);
            this.pc = optJSONObject4.optLong("bg_web_readd_t", 3000L);
            this.sx = optJSONObject4.optInt("title_priority", 0);
            this.zo = optJSONObject4.optInt("splash_video_opt_enable", 0);
            this.jf = optJSONObject4.optInt("support_live_code", -1);
            this.eo = optJSONObject4.optInt("gesture_through_enable", 0);
            this.lv = optJSONObject4.optInt("disable_effects", 0);
            this.vc = optJSONObject4.optInt("refresh_req_num", 2);
            this.f3798io = optJSONObject4.optInt("refresh_max_times", 1);
            ed().edit().putBoolean("_use_pl_", optJSONObject4.optBoolean("_use_pl_", false)).apply();
            this.eb = optJSONObject4.optInt("npth_enable_type", 0);
            this.fm = optJSONObject4.optBoolean("is_sp_send_meta", true);
            this.fk = mi.st(optJSONObject4.optString("opt_config"));
            this.lo = re.st(optJSONObject4.optString("kv_config"));
            this.dk = optJSONObject4.optBoolean("preload_switch", false);
            this.qe = optJSONObject4.optBoolean("cache_ana_lru_switch", false);
            this.qh = optJSONObject4.optBoolean("cache_ana_expire_switch", false);
            this.xv = optJSONObject4.optInt("preload_time_point", 0);
            this.ld = optJSONObject4.optBoolean("is_adapt_density", true);
            this.fj = optJSONObject4.optBoolean("is_adapt_landscape", true);
            this.np = optJSONObject4.optBoolean("disable_easy_playable", true);
            this.pu = optJSONObject4.optInt("enable_target_34", 1);
            this.gn = optJSONObject4.optBoolean("app_info_cache_switch", false);
            this.dp = optJSONObject4.optBoolean("disable_repeat_render", true);
            this.wl = optJSONObject4.optInt("status_bar_adapt", 1);
            this.pf = optJSONObject4.optJSONObject("dex_strategy");
            this.gf = optJSONObject4.optInt("jump_shield_short_duration", 1000);
            this.ng = optJSONObject4.optInt("replace_dummy_video", 1);
            this.oa = optJSONObject4.optInt("template_pull_timeout", -1);
            this.fc = optJSONObject4.optInt("template_pull_type", 0);
            JSONObject optJSONObject10 = optJSONObject4.optJSONObject("view_report_opt");
            if (optJSONObject10 != null) {
                this.tj = optJSONObject10.optBoolean("view_check_by_window", false);
                this.mm = optJSONObject10.optBoolean("shake_twist_bind_show", false);
                this.sc = optJSONObject10.optBoolean("view_check_by_click", false);
            }
            JSONObject optJSONObject11 = optJSONObject4.optJSONObject("tt_csj_lifecycle_opt");
            if (optJSONObject11 != null) {
                this.ev = Boolean.valueOf(optJSONObject11.optBoolean("node_line_enable", false));
                this.vt = Boolean.valueOf(optJSONObject11.optBoolean("node_line_detail_enable", false));
            }
            j.st();
            this.ai = optJSONObject4.optBoolean("is_first_plugin_resources", false);
            int optInt2 = optJSONObject4.optInt("open_webview_count");
            MultiWebview.setMaxWebViewCount(optInt2);
            ix().put("open_webview_count", optInt2);
            new com.byazt.iy.ix().st(optJSONObject4);
            int optInt3 = optJSONObject4.optInt("lottie_composition_cache_size", 20);
            v(optInt3);
            ix().put("lottie_composition_cache_size", optInt3);
            JSONObject optJSONObject12 = optJSONObject4.optJSONObject("video_opt");
            if (optJSONObject12 != null) {
                this.vd = optJSONObject12.optInt("video_size_gap_report", 0);
                ix().put("video_size_gap_report", this.vd);
            }
            JSONObject optJSONObject13 = optJSONObject4.optJSONObject("req_exemption_cfg");
            com.byazt.lw.re.st().st(optJSONObject13);
            if (optJSONObject13 != null) {
                ix().put("req_exemption_cfg", optJSONObject13.toString());
            } else {
                ix().remove("req_exemption_cfg");
            }
            this.zv = optJSONObject4.optInt("endcard_lazy", 0);
            this.vg = optJSONObject4.optInt("is_adapt_two_finger", 0);
            this.mn = optJSONObject4.optInt("lottie_disable_os7_and_below", 0);
            this.pj = optJSONObject4.optInt("stats_report_register_info", 0);
            this.bh = optJSONObject4.optBoolean("ignore_query_result", false);
        }
        JSONObject optJSONObject14 = jSONObject.optJSONObject("download_config");
        if (optJSONObject14 != null) {
            ixVar.dm(optJSONObject14.optInt("if_storage_internal", 1));
        }
        ixVar.st();
        com.byazt.tmb.vr.ix(jSONObject);
        s.st(jSONObject);
        com.byazt.tmb.y.st(jSONObject);
        com.byazt.tmb.dm.st(jSONObject);
        a.st(jSONObject);
        p.st(jSONObject);
        new com.byazt.kb.ix(128).st(new Runnable() { // from class: com.byazt.kl.v.2
            @Override // java.lang.Runnable
            public void run() {
                ab.st(jSONObject, new ab.st() { // from class: com.byazt.kl.v.2.1
                    @Override // com.byazt.tmb.ab.st
                    public void ix(ab.l lVar) {
                        ab.ix(v.this.l, lVar);
                    }

                    @Override // com.byazt.tmb.ab.st
                    public void st(ab.l lVar) {
                        ab.st(v.this.l, lVar);
                    }
                });
            }
        });
        vu.st(jSONObject);
        this.s = System.currentTimeMillis();
        this.sp.clear();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("spam_app_list");
        if (optJSONArray2 != null) {
            int length = optJSONArray2.length();
            for (int i2 = 0; i2 < length; i2++) {
                String optString4 = optJSONArray2.optString(i2);
                if (!TextUtils.isEmpty(optString4)) {
                    this.sp.add(optString4);
                }
            }
        }
        synchronized (this.px) {
            try {
                this.px.clear();
                JSONArray optJSONArray3 = jSONObject.optJSONArray("scheme_check_list");
                if (optJSONArray3 != null) {
                    int length2 = optJSONArray3.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        String optString5 = optJSONArray3.optString(i3);
                        if (!TextUtils.isEmpty(optString5)) {
                            this.px.add(optString5);
                        }
                    }
                }
            } finally {
            }
        }
        synchronized (this.au) {
            try {
                this.au.clear();
                JSONArray optJSONArray4 = jSONObject.optJSONArray("top_scheme_list");
                if (optJSONArray4 != null) {
                    int length3 = optJSONArray4.length();
                    for (int i4 = 0; i4 < length3; i4++) {
                        String optString6 = optJSONArray4.optString(i4);
                        if (!TextUtils.isEmpty(optString6)) {
                            this.au.add(optString6);
                        }
                    }
                }
            } finally {
            }
        }
        JSONObject optJSONObject15 = jSONObject.optJSONObject("download_sdk_config");
        if (optJSONObject15 != null) {
            this.jz = optJSONObject15.toString();
        } else {
            this.jz = "";
        }
        this.oj = optJSONObject15;
        try {
            JSONObject optJSONObject16 = jSONObject.optJSONObject("ad_slot_conf_block");
            if (optJSONObject16 != null) {
                this.qi = optJSONObject16.toString();
                this.kj.clear();
                Iterator<String> keys = optJSONObject16.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    this.kj.put(next, optJSONObject16.opt(next));
                }
            }
        } catch (Exception unused) {
        }
        if (com.byazt.eb.l.st().lg()) {
            dm(jSONObject);
        } else if (!com.byazt.hv.dm.iy().wy()) {
            dm(jSONObject);
        }
        com.byazt.br.l.l(15, this.eu);
        if (com.byazt.br.l.st()) {
            JSONObject optJSONObject17 = optJSONObject4 != null ? optJSONObject4.optJSONObject("test_tool_urls") : null;
            if (optJSONObject17 != null) {
                if (optJSONObject17.has("qa_tool_host")) {
                    try {
                        String host = new URL(optJSONObject17.optString("qa_tool_host")).getHost();
                        if (!TextUtils.isEmpty(host)) {
                            com.byazt.hv.dm.iy().v(host);
                        }
                    } catch (MalformedURLException unused2) {
                    }
                }
                if (!TextUtils.isEmpty(com.byazt.hv.dm.iy().o())) {
                    if (optJSONObject17.has("ad_preview_url")) {
                        com.byazt.hv.dm.iy().sl(optJSONObject17.optString("ad_preview_url"));
                    }
                    if (optJSONObject17.has("basic_info_url")) {
                        com.byazt.hv.dm.iy().t(optJSONObject17.optString("basic_info_url"));
                    }
                }
            }
        }
        this.hp = jSONObject.optInt("pre_cache_brand_count", this.hp);
        JSONObject optJSONObject18 = jSONObject.optJSONObject("video_cache_config");
        this.tk = optJSONObject18;
        if (optJSONObject18 != null) {
            com.byazt.x.st.st(optJSONObject18);
        }
        ax();
        xe();
        com.byazt.uk.l.st(this.ab);
        qi();
        com.byazt.nj.st.st(false);
    }

    public boolean q() {
        if (this.c == Integer.MIN_VALUE) {
            this.c = ix().get("player_stats_check_switch", 1);
        }
        return this.c == 1;
    }

    public int t(String str) {
        int st;
        if (this.jj == null) {
            return 5000;
        }
        str.hashCode();
        switch (str) {
            case "banner_ad":
                st = this.jj.st("banner");
                break;
            case "rewarded_video":
                st = this.jj.st("rewarded");
                break;
            case "fullscreen_interstitial_ad":
                st = this.jj.st("fullscreen");
                break;
            case "embeded_ad":
                st = this.jj.st("feed");
                break;
            case "draw_ad":
                st = this.jj.st(MediationConstant.RIT_TYPE_DRAW);
                break;
            default:
                st = 5000;
                break;
        }
        if (st <= 0) {
            return 5000;
        }
        return st;
    }

    public boolean v() {
        if (this.vd == -1) {
            this.vd = ix().getInt("video_size_gap_report", 0);
        }
        return this.vd == 1;
    }

    private void eb(JSONObject jSONObject) {
        Object remove = jSONObject.remove("ad_slot_conf_list");
        Object remove2 = jSONObject.remove("ad_slot_conf_block");
        String jSONObject2 = jSONObject.toString();
        try {
            jSONObject.putOpt("ad_slot_conf_list", remove);
            jSONObject.putOpt("ad_slot_conf_block", remove2);
            this.ur = new JSONObject(jSONObject2);
            ix().put("settings_json_str", com.byazt.hd.st.ix(jSONObject2));
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    private st g(String str) {
        st stVar = null;
        try {
            iz();
            String string = this.po.getString(q(str), null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            stVar = k(new JSONObject(string));
            this.ut.put(str, stVar);
            return stVar;
        } catch (Throwable th) {
            ax.ix("TTSdkSetting", "buildSlot failed:" + th.getMessage());
            return stVar;
        }
    }

    private boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.isEmpty(this.lu)) {
            this.lu = ix().get("app_dl_scheme_list", "");
        }
        if (TextUtils.isEmpty(this.lu)) {
            return false;
        }
        String[] split = this.lu.split(",");
        if (split.length == 0) {
            return false;
        }
        for (String str2 : split) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private st jf(String str) {
        String str2;
        com.byazt.yk.l dm = dm();
        st stVar = null;
        try {
            if (dm != null) {
                str2 = dm.get(q(str), "");
            } else {
                if (this.yb == null) {
                    this.yb = com.byazt.nt.ix.ix(com.byazt.hv.jf.getContext(), re(), 0);
                }
                str2 = this.yb.getString(q(str), "");
            }
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            stVar = k(new JSONObject(str2));
            this.ut.put(str, stVar);
            return stVar;
        } catch (Throwable th) {
            ax.ix("TTSdkSetting", "buildSlot failed:" + th.getMessage());
            return stVar;
        }
    }

    private int mi(JSONObject jSONObject) {
        int optInt = jSONObject.optInt("splash_check_type", 1);
        this.an = optInt;
        if (optInt == 0 || optInt == 1) {
            return optInt;
        }
        return 1;
    }

    private void re(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.re = jSONObject.optInt("enable", 0);
            JSONArray optJSONArray = jSONObject.optJSONArray("content_type");
            this.mi.clear();
            if (optJSONArray != null && optJSONArray.length() != 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String optString = optJSONArray.optString(i);
                    if (!TextUtils.isEmpty(optString)) {
                        this.mi.add(optString);
                    }
                }
            }
            this.dm = jSONObject.optInt("send_response_to_webview", 0);
            this.lg = jSONObject.optInt("max_report_size_single", 2);
            this.m = jSONObject.optInt("max_report_size_total", 5);
            this.ax = jSONObject.optInt("max_report_times", 0);
            this.sl = jSONObject.optString("report_url", "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/");
            this.t = jSONObject.optInt("storage_type", 0);
            this.v = jSONObject.optInt("report_only_wifi_enable", 0);
            return;
        }
        this.re = 0;
        this.mi.clear();
        this.dm = 0;
        this.lg = 2;
        this.m = 5;
        this.ax = 0;
        this.sl = "https://api-access.pangolin-sdk-toutiao.com/v2/inspect/aegis/client/page/";
        this.t = 0;
        this.v = 0;
    }

    public st e(String str) {
        if (str == null) {
            return k(new JSONObject());
        }
        st stVar = this.ut.get(str);
        if (stVar == null) {
            stVar = g(str);
        }
        if (stVar != null) {
            return stVar;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code_id", str);
            return k(jSONObject);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean f(String str) {
        if (TextUtils.isEmpty(str) || str.equals("http") || str.equals("https")) {
            return false;
        }
        if (this.f3800tv == 0) {
            this.f3800tv = ix().get("open_dl_type", 0);
        }
        int i = this.f3800tv;
        if (i == 0) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        return i(str);
    }

    @Override // com.byazt.kl.eb
    public void ix(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("app_common_config");
        if (optJSONObject2 != null) {
            this.kg = optJSONObject2.optBoolean("can_init_live", true);
        }
        if (!this.kg || (optJSONObject = jSONObject.optJSONObject("live_sdk_conf")) == null) {
            return;
        }
        this.yi = tp.st(optJSONObject);
        com.byazt.qd.ix.st().ix();
    }

    public boolean lg(String str) {
        try {
            st iy = com.byazt.hv.jf.ix().iy(String.valueOf(str));
            if (iy != null) {
                return iy.ax != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean m(String str) {
        try {
            st e = com.byazt.hv.jf.ix().e(String.valueOf(str));
            if (e != null) {
                return e.ax != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private void dm(JSONObject jSONObject) {
        int length;
        SharedPreferences.Editor editor;
        JSONArray optJSONArray = jSONObject.optJSONArray("ad_slot_conf_list");
        if (optJSONArray == null || (length = optJSONArray.length()) <= 0) {
            return;
        }
        this.ut.clear();
        iz();
        com.byazt.yk.l dm = dm();
        SharedPreferences.Editor editor2 = null;
        if (dm == null) {
            if (this.yb == null) {
                this.yb = com.byazt.nt.ix.ix(com.byazt.hv.jf.getContext(), re(), 0);
            }
            editor = this.yb.edit();
        } else {
            editor = null;
        }
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            st k = k(optJSONObject);
            if (k != null) {
                this.ut.put(k.st, k);
                if (com.byazt.eb.k.st().mi(k.l())) {
                    if (editor2 == null && this.po != null) {
                        editor2 = this.po.edit();
                    }
                    if (editor2 != null) {
                        editor2.putString(q(k.st), optJSONObject.toString());
                    }
                }
                if (dm != null) {
                    dm.put(q(k.st), optJSONObject.toString());
                } else if (editor != null) {
                    editor.putString(q(k.st), optJSONObject.toString());
                }
                com.byazt.br.l.st(k.st, optJSONObject);
            }
        }
        if (editor2 != null) {
            try {
                editor2.commit();
            } catch (Throwable th) {
                ax.ix("TTSdkSetting", "saveSlotConfig failed:" + th.getMessage());
                return;
            }
        }
        if (editor != null) {
            editor.commit();
        }
    }

    public st iy(String str) {
        if (str == null) {
            return k(new JSONObject());
        }
        st stVar = this.ut.get(str);
        if (stVar == null) {
            stVar = jf(str);
        }
        if (stVar != null) {
            return stVar;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code_id", str);
            return k(jSONObject);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean mi(String str) {
        return str == null || com.byazt.hv.jf.ix().e(str).m == 0;
    }

    public int v(String str) {
        return iy(str).mi;
    }

    public int lg(int i) {
        return e(String.valueOf(i)).e;
    }

    public boolean m(int i) {
        return iy(String.valueOf(i)).t;
    }

    public int mi(int i) {
        return iy(String.valueOf(i)).re;
    }

    public int sl(String str) {
        int ix;
        if (this.jj == null) {
            return 5000;
        }
        str.hashCode();
        switch (str) {
            case "banner_ad":
                ix = this.jj.ix("banner");
                break;
            case "rewarded_video":
                ix = this.jj.ix("rewarded");
                break;
            case "fullscreen_interstitial_ad":
                ix = this.jj.ix("fullscreen");
                break;
            case "embeded_ad":
                ix = this.jj.ix("feed");
                break;
            case "draw_ad":
                ix = this.jj.ix(MediationConstant.RIT_TYPE_DRAW);
                break;
            default:
                ix = 5000;
                break;
        }
        if (ix <= 0) {
            return 5000;
        }
        return ix;
    }

    public boolean ix(int i) {
        return dm(i) != 0;
    }

    public boolean ix(String str) {
        return iy(str).q;
    }

    public boolean eb(String str) {
        return iy(String.valueOf(str)).eb == 1;
    }

    public int eb(int i) {
        return Math.max(iy(String.valueOf(i)).lg, 0);
    }

    public int ax(String str) {
        return e(String.valueOf(str)).iy;
    }

    public int dm(String str) {
        if (str == null) {
            return 1500;
        }
        return com.byazt.hv.jf.ix().iy(str).v;
    }

    public int dm(int i) {
        int i2 = e(String.valueOf(i)).ek;
        if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            return i2;
        }
        return 2;
    }

    public int re(String str) {
        return e(str).sl;
    }

    public int re(int i) {
        int i2 = iy(String.valueOf(i)).ix;
        if (i2 <= 0 || i2 > 5) {
            return 1;
        }
        return i2;
    }

    public boolean k(String str) {
        int i = com.byazt.hv.jf.ix().iy(String.valueOf(str)).k;
        if (i != 1) {
            return i == 2 && e.l(com.byazt.hv.jf.getContext()) != 0;
        }
        return e.k(com.byazt.hv.jf.getContext());
    }

    public int k(int i) {
        return Math.max(iy(String.valueOf(i)).dm, 0);
    }

    private String st(JSONObject jSONObject, String str, String str2) {
        String optString = jSONObject.optString(str, str2);
        if (!com.byazt.hv.dm.iy().jz()) {
            return optString;
        }
        String string = ix().getString(str + "_qa_modify_setting", "");
        return TextUtils.isEmpty(string) ? optString : string;
    }

    @Override // com.byazt.kl.eb
    public void st(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("app_common_config")) == null) {
            return;
        }
        this.hx = optJSONObject.optJSONObject("plugin_retry_opt");
        this.br = optJSONObject.optJSONObject("plugin_downloader_settings");
    }

    public <T> T st(String str, T t) {
        try {
            if (this.kj.containsKey(str)) {
                T t2 = (T) this.kj.get(str);
                if (t2 != null) {
                    return t2;
                }
            }
        } catch (Exception unused) {
        }
        return t;
    }

    public void st(int i) {
        this.d = i;
    }

    public boolean st(String str) {
        return iy(str).f;
    }

    public int st(String str, int i) {
        if (i != 0 && i != 9) {
            return sl(str);
        }
        return t(str);
    }

    public long l(String str) {
        return iy(str).g;
    }

    public void l(int i) {
        if (this.cr != i) {
            this.cr = i;
            ix().put("settings_open", this.cr);
        }
    }
}
