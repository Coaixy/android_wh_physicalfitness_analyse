package com.byazt.tmb;

import android.text.TextUtils;
import com.byazt.tmb.aa;
import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.components.offline.api.IOfflineCompo;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 1615})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class zw {

    /* renamed from: a, reason: collision with root package name */
    public g f3809a;
    public String aa;
    public long ab;
    public String af;
    public int ai;
    public s an;
    public String aq;
    public com.byazt.cy.ix au;
    public boolean b;
    public String bn;
    public i bq;
    public y br;
    public int bv;
    public boolean by;
    public String c;
    public int cb;
    public int ce;
    public boolean co;
    public JSONObject cr;
    public gi cz;
    public int d;
    public JSONObject dl;
    public String dm;
    public String dq;
    public int ds;
    public String dv;
    public String dw;
    public long e;
    public mp eb;
    public com.byazt.ow.st ed;
    public String eg;
    public String ek;
    public String eu;
    public a ey;
    public int ez;
    public String f;
    public ax fh;
    public jz fi;
    public int fk;
    public int fm;
    public int fq;
    public uh gc;
    public JSONObject gi;
    public int hb;
    public boolean hf;
    public String hn;
    public o hp;
    public f ht;
    public String hu;
    public z hx;
    public jf i;
    public int id;
    public d ik;

    /* renamed from: io, reason: collision with root package name */
    public int f3810io;
    public long iv;
    public String ix;
    public String iy;
    public re iz;
    public Map<String, Object> ja;
    public eb jf;
    public volatile String jj;
    public int jm;
    public ek jx;
    public int k;
    public String kj;

    /* renamed from: kr, reason: collision with root package name */
    public vr f3811kr;
    public com.byazt.su.ix l;
    public JSONObject lg;
    public boolean lu;
    public String lv;
    public int lx;
    public JSONObject m;
    public int mp;
    public int mr;
    public long nb;
    public ja nh;
    public JSONObject nr;
    public int nx;
    public int oc;
    public boolean od;
    public q oe;
    public String or;
    public tf ow;
    public iy p;
    public c pc;
    public v pg;
    public oj ph;
    public gu po;
    public an pr;
    public b ps;
    public JSONObject qe;
    public boolean qh;
    public int qi;
    public String qj;
    public String qk;
    public JSONObject qm;
    public String r;
    public String re;
    public long rh;
    public ut rr;
    public yq s;
    public String sl;
    public int sn;
    public id st;
    public boolean su;
    public String sv;
    public String sw;
    public dw sx;
    public int tk;
    public int to;

    /* renamed from: tv, reason: collision with root package name */
    public int f3812tv;
    public int ub;
    public int us;
    public boolean ut;
    public String vc;
    public px vf;
    public int vr;
    public int vu;
    public aa w;
    public String wd;
    public boolean we;
    public JSONObject wg;
    public String wp;
    public int ws;
    public int wy;
    public int x;
    public j xb;
    public com.byazt.rk.st xe;
    public volatile JSONObject xr;
    public int xv;
    public ez y;
    public JSONObject yb;
    public String yi;
    public oy yj;
    public long z;
    public String za;
    public qj zg;
    public String zh;
    public JSONObject zo;
    public int mi = -1;
    public List<mp> v = new ArrayList();
    public List<String> t = new ArrayList();
    public List<String> ax = new ArrayList();
    public String q = "0";
    public String g = "0";
    public int j = -1;
    public long yq = -1;
    public long uh = -1;
    public int tp = -1;
    public int zw = 1;
    public long gu = System.currentTimeMillis();
    public String rt = UUID.randomUUID().toString();
    public int oj = 1;
    public String jz = "";
    public int sp = IOfflineCompo.Priority.HIGHEST;
    public int px = 0;
    public int o = 1;
    public int n = 0;
    public int tf = 0;
    public int oy = 0;
    public int vz = 1;
    public int uj = 0;
    public int gh = 0;
    public int jn = 0;
    public int el = 1;
    public boolean ca = false;
    public int mj = 1;
    public float lk = 100.0f;
    public int zr = 0;
    public int u = 2;
    public int yx = 0;
    public int h = 100;
    public int gv = 2;
    public int er = 2;
    public float sj = 0.07f;
    public float jr = 0.0f;
    public long kg = 0;
    public boolean ci = true;
    public int lo = -1;
    public int eo = 0;
    public int ww = 0;
    public long zc = 0;
    public int ye = 0;
    public List<wy> td = new ArrayList();
    public int dk = -1;

    private float wn() {
        if (this.w == null) {
            return 5.0f;
        }
        return r0.ek();
    }

    public int a() {
        return this.n;
    }

    public int aa() {
        return this.o;
    }

    public int ab() {
        if (q.k(this)) {
            return 0;
        }
        return this.qi;
    }

    public String af() {
        return this.ek;
    }

    public c ai() {
        return this.pc;
    }

    public b an() {
        return this.ps;
    }

    public long aq() {
        return this.yq;
    }

    public d au() {
        return this.ik;
    }

    public boolean ax() {
        return t() == 1;
    }

    public y b() {
        return this.br;
    }

    public gu bg() {
        if (this.po == null) {
            this.po = new gu(this);
        }
        return this.po;
    }

    public JSONObject bh() {
        return this.dl;
    }

    public int bn() {
        return this.j;
    }

    public String bq() {
        return this.g;
    }

    public int br() {
        if (this.mj != 2) {
            this.mj = 1;
        }
        return this.mj;
    }

    public ut bv() {
        return this.rr;
    }

    public String by() {
        return this.dv;
    }

    public boolean c() {
        return this.we;
    }

    public int ca() {
        aa aaVar = this.w;
        if (aaVar == null) {
            return 56;
        }
        return aaVar.mi();
    }

    public JSONObject cb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("s_sig_ts", ww());
            jSONObject.put("ad_rec_stamp", hf());
            jSONObject.put("interaction_type", hb());
            jSONObject.put("target_url", oc());
            jSONObject.put("use_media_video_player", oj());
            jSONObject.put("landing_scroll_percentage", sj());
            jSONObject.put("gecko_id", jr());
            jSONObject.put("extension", hp());
            jSONObject.put("overlay", tk());
            jSONObject.put("ad_id", yj());
            jSONObject.put("source", ce());
            jSONObject.put("package_name", lv());
            jSONObject.put("screenshot", to());
            jSONObject.put("play_bar_style", n());
            jSONObject.put("play_bar_show_time", vz());
            jSONObject.put("if_block_lp", a());
            jSONObject.put("cache_sort", wg());
            jSONObject.put("if_sp_cache", vu());
            jSONObject.put("splash_timeout_stage", uj());
            jSONObject.put("is_from_local_cache", pg());
            jSONObject.put("is_from_cache_type", bn());
            jSONObject.put("correct_action_code", aq());
            jSONObject.put("correct_result_code", mr());
            jSONObject.putOpt("applist_info", ot());
            jSONObject.put("meta_hashcode", dm());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cta", gu());
            jSONObject2.put("other", zw());
            jSONObject.put("set_click_type", jSONObject2);
            mp nx = nx();
            if (nx != null && !TextUtils.isEmpty(nx.st())) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("url", nx.st());
                jSONObject3.put("height", nx.l());
                jSONObject3.put("width", nx.ix());
                jSONObject.put("icon", jSONObject3);
            }
            Object we = we();
            if (we != null) {
                jSONObject.put("session_params", we);
            }
            Object xr = xr();
            if (xr != null) {
                jSONObject.put("cache_control", xr);
            }
            com.byazt.cy.ix tf = tf();
            if (tf != null) {
                jSONObject.put("adslot", com.byazt.iv.wy.st(tf));
            }
            List<mp> r = r();
            if (r != null) {
                JSONArray jSONArray = new JSONArray();
                for (mp mpVar : r) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("url", mpVar.st());
                    jSONObject4.put("height", mpVar.l());
                    jSONObject4.put("width", mpVar.ix());
                    jSONObject4.put("image_preview", mpVar.re());
                    jSONObject4.put("image_key", mpVar.mi());
                    jSONArray.put(jSONObject4);
                }
                jSONObject.put("image", jSONArray);
            }
            List<String> jm = jm();
            if (jm != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = jm.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> jx = jx();
            if (jx != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it2 = jx.iterator();
                while (it2.hasNext()) {
                    jSONArray3.put(it2.next());
                }
                jSONObject.put("click_url", jSONArray3);
            }
            jSONObject.put("phone_num", us());
            jSONObject.put("title", af());
            jSONObject.put("download_num", fh());
            jSONObject.put("description", gc());
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, oe());
            jSONObject.put("req_id", kr());
            jSONObject.put("image_mode", lx());
            jSONObject.put("intercept_flag", oy());
            jSONObject.put("web_inspector", qm());
            jSONObject.put("button_text", vf());
            jSONObject.put("ad_logo", aa());
            jSONObject.put("video_adaptation", o());
            jSONObject.put("feed_video_opentype", ds());
            jSONObject.put("feed_reward_type", d());
            jSONObject.put("orientation", br());
            jSONObject.put("aspect_ratio", po());
            jSONObject.put("aspect_margin", qe());
            jSONObject.put("corner_radius", qh());
            eb iv = iv();
            if (iv != null) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("app_name", iv.l());
                jSONObject5.put("package_name", iv.k());
                jSONObject5.put("download_url", iv.ix());
                jSONObject5.put("score", iv.eb());
                jSONObject5.put("comment_num", iv.re());
                jSONObject5.put("quick_app_url", iv.st());
                jSONObject5.put("app_size", iv.mi());
                jSONObject.put("app", jSONObject5);
            }
            jf ey = ey();
            if (ey != null) {
                jSONObject.put("download_sdk_conf", ey.l());
            }
            if (jz() != null) {
                jz().ix(jSONObject);
            }
            if (ze() != null) {
                ze().st(jSONObject);
            }
            if (ps() != null) {
                ps().st(jSONObject);
            }
            if (vc() != null) {
                vc().st(jSONObject);
            }
            if (nh() != null) {
                nh().ix(jSONObject);
            }
            if (an() != null) {
                an().st(jSONObject);
            }
            if (px() != null) {
                px().st(jSONObject);
            }
            if (io() != null) {
                io().st(jSONObject);
            }
            if (au() != null) {
                au().st(jSONObject);
            }
            if (bv() != null) {
                bv().st(jSONObject);
            }
            if (jj() != null) {
                jj().st(jSONObject);
            }
            if (b() != null) {
                b().ix(jSONObject);
            }
            jSONObject.put("count_down", kg());
            jSONObject.put("expiration_time", sn());
            jSONObject.put("client_expiration_time", sn());
            jSONObject.put("_child_metas", mn());
            jSONObject.put("_meta_life_record", bg().st());
            jSONObject.put("src_req_id", su());
            jSONObject.put("player_type", xe());
            jSONObject.put("video_encode_type", gv());
            jSONObject.put("feed_video_finish_type", rt());
            jSONObject.put("video_voice_control", er());
            jSONObject.put("if_show_win", fq());
            if (xb() != null) {
                xb().st(jSONObject);
            }
            if (or() != null) {
                or().st(jSONObject);
            }
            jSONObject.put("if_both_open", pc());
            jSONObject.put("if_double_deeplink", eo());
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("splash_clickarea", gh());
            jSONObject6.put("splash_clicktext", jn());
            jSONObject6.put("area_height", id());
            jSONObject6.put("area_width", w());
            jSONObject6.put("area_blank_height", el());
            jSONObject6.put("half_blank_height", ca());
            jSONObject6.put("splash_style_id", rh());
            jSONObject6.put("btn_background_dest_color", yi());
            jSONObject6.put("top_splash_clicktext", zh());
            jSONObject6.put("splash_load_time_optimization", co());
            jSONObject6.put("text_config", hu() != null ? hu().st() : null);
            jSONObject6.put("top_text_config", nb() != null ? nb().st() : null);
            jSONObject6.put("sliding_distance", wn());
            jSONObject6.put("slide_area", dv() != null ? dv().eb() : null);
            jSONObject.put("splash_control", jSONObject6);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("position", od());
            jSONObject7.put("left_or_right_margin", qk());
            jSONObject7.put("top_or_bottom_margin", eg());
            tf tfVar = this.ow;
            jSONObject7.put("skip_style", tfVar == null ? 1 : tfVar.k());
            tf tfVar2 = this.ow;
            jSONObject7.put("hide_native_skip_logo", tfVar2 == null ? 0 : tfVar2.eb());
            jSONObject.put("skip_control", jSONObject7);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("show_type", ws());
            jSONObject8.put("blank", mj());
            jSONObject8.put("half_blank", lk());
            jSONObject.put("splash_compliance_bar", jSONObject8);
            if (hn() != null) {
                JSONObject jSONObject9 = new JSONObject();
                Set<Map.Entry<String, Object>> entrySet = hn().entrySet();
                if (entrySet != null && !entrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : entrySet) {
                        jSONObject9.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject9);
            }
            jSONObject.put("isDirectDownload", q());
            jSONObject.put("page_render_type", ab());
            jSONObject.put("promotion_type", tp());
            jSONObject.put("if_lpua_package", this.bv);
            jSONObject.put("click_freq", this.ww);
            com.byazt.rk.st wy = wy();
            if (wy != null) {
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("id", wy.st());
                jSONObject10.put("md5", wy.ix());
                jSONObject10.put("url", wy.l());
                jSONObject10.put(a.InterfaceC0463a.hnadsd, wy.k());
                jSONObject.put("ugeno", jSONObject10);
            }
            com.byazt.ow.st mp = mp();
            if (mp != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("product_infos", mp.st());
                jSONObject11.put("coupon", mp.ix());
                jSONObject11.put("render_config", mp.l());
                jSONObject11.put("live_room_data", mp.k());
                jSONObject11.putOpt("ec_mall_conf", mp.eb());
                jSONObject.put("dylite_info", jSONObject11);
            }
            jSONObject.put("native_lp_data", jf());
            jSONObject.put("native_lp_tpl_id", i());
            jSONObject.put("native_lp_ugen_url", p());
            jSONObject.put("native_lp_ugen_md5", x());
            jSONObject.put("download_url", g());
            jSONObject.put("native_lp_is_preload", c());
            if (c()) {
                jSONObject.put("native_lp_content", dw());
            }
            jSONObject.put("market_url", dq());
            jSONObject.put("close_on_dislike", pu());
            re yx = yx();
            if (yx != null) {
                JSONObject jSONObject12 = new JSONObject();
                jSONObject12.put("developer_name", yx.mi());
                jSONObject12.put("app_version", yx.eb());
                jSONObject12.put("permissions", yx.sl());
                jSONObject12.put("privacy_policy_url", yx.dm());
                jSONObject12.put("package_name", yx.t());
                jSONObject12.put("app_name", yx.ax());
                jSONObject12.put("score", yx.l());
                jSONObject12.put("creative_tags", yx.k());
                jSONObject12.put("permissions_url", yx.ix());
                jSONObject12.put("desc_url", yx.lg());
                jSONObject12.put("reg_number", yx.m());
                jSONObject12.put("reg_url", yx.v());
                jSONObject.put("app_manage", jSONObject12);
            }
            c ai = ai();
            if (ai != null) {
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("ugen_dialog_url", ai.ix());
                jSONObject13.put("ugen_dialog_md5", ai.l());
                jSONObject13.put("dialog_style", ai.st());
                jSONObject.put("easy_dl_dialog", jSONObject13);
            }
            if (fm() != null) {
                jSONObject.put("easy_pl_material", fm());
            }
            jSONObject.put("micro_app_type", k());
            jSONObject.put("app_manage_type", fi());
            jSONObject.put("lp_down_rule", pr() == 1 ? 1 : 0);
            jSONObject.put("auction_price", cr());
            jSONObject.put(OapsKey.KEY_PRICE, yq());
            jSONObject.put("ad_info", hx());
            jSONObject.put("adx_name", ht());
            jSONObject.put("no_default_ttdsp_price", dl());
            jSONObject.put("endcard_close_time", ub());
            jSONObject.put("proportion_watching", fk());
            jSONObject.put("video_skip_result", dp());
            jSONObject.put("shake_value", cz());
            jSONObject.put("deep_shake_value", fc());
            jSONObject.put("rotation_angle", ph());
            jSONObject.put("calculation_method", eu());
            jSONObject.put("calculation_method_twist", wd());
            jSONObject.put("show_poll_time", pf());
            jSONObject.put("dynamic_join_type", ik());
            jSONObject.put("dynamic_join_duration", rr());
            jSONObject.put("cache_ext", qj());
            jSONObject.put("cache_time", gi());
            jSONObject.put("req_id", y());
            jSONObject.put("is_cache", vr());
            jSONObject.put("log_ext", ut());
            jSONObject.put("material_key", by());
            jSONObject.put("need_get_materials", j());
            jSONObject.put("s_send_ts", uh());
            jSONObject.put("parse_material_ts", z());
            id idVar = this.st;
            if (idVar != null) {
                jSONObject.put("wc_miniapp_info", idVar.lg());
            }
            v vd = vd();
            if (vd != null) {
                JSONObject jSONObject14 = new JSONObject();
                jSONObject14.put("click_trigger_type", vd.st());
                jSONObject14.put("shake_start_time", vd.ix());
                jSONObject14.put("shake_end_time", vd.l());
                jSONObject.put("click_trigger_config", jSONObject14);
            }
            jSONObject.put("web_monitor_rate", eb());
        } catch (Exception unused) {
        }
        if (ur() != null) {
            ur().st(jSONObject);
        }
        try {
            jSONObject.put("live_room_id", ld());
            jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.hnadsc, fj());
            jSONObject.put("live_interaction_type", tj());
            jSONObject.put("ec_schema", s());
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        try {
            jSONObject.put("ecom_live_params", mm());
        } catch (JSONException e2) {
            com.byazt.hd.ax.st(e2);
        }
        vr vt = vt();
        if (vt != null) {
            vt.st(jSONObject);
        }
        i gf = gf();
        if (gf != null) {
            gf.st(jSONObject);
        }
        j dk = dk();
        if (dk != null) {
            try {
                JSONObject jSONObject15 = new JSONObject();
                jSONObject15.put("reward_live_deep_link_user_id", dk.st());
                jSONObject15.put("reward_live_deep_link_request_id", dk.re());
                jSONObject15.put("reward_live_deep_link_room_id", dk.ix());
                jSONObject15.put("reward_live_last_time", dk.eb());
                jSONObject15.put("reawrd_live_short_touch_params", dk.l());
                jSONObject15.put("reawrd_live_extra_pangle_scheme_params", dk.k());
                jSONObject.put("reward_live_deep_link_params", jSONObject15);
            } catch (Exception unused2) {
            }
        }
        ek wl = wl();
        if (wl != null) {
            try {
                JSONObject jSONObject16 = new JSONObject();
                jSONObject16.put("style_type", wl.st());
                jSONObject16.put("image_url", wl.ix());
                jSONObject16.put("position", wl.l());
                jSONObject16.put("image_height", wl.k());
                jSONObject16.put("image_scale_rate", wl.re());
                jSONObject16.put("image_gif_url", wl.eb());
                jSONObject16.put("image_gif_aspect_ratio", wl.mi());
                jSONObject.put("dynamic_join_coupon_style", jSONObject16);
            } catch (Exception unused3) {
            }
        }
        ax sc = sc();
        if (sc != null) {
            try {
                jSONObject.put("coupon", sc.st());
            } catch (JSONException e3) {
                com.byazt.hd.ax.st(e3);
            }
        }
        uh vn = vn();
        if (vn != null) {
            try {
                jSONObject.put("live_info", vn.st());
            } catch (JSONException unused4) {
            }
        }
        px np = np();
        if (np != null) {
            try {
                jSONObject.put("saas_info", np.st());
            } catch (JSONException unused5) {
            }
        }
        Object zr = zr();
        if (zr != null) {
            try {
                jSONObject.put(com.umeng.analytics.pro.f.K, zr);
            } catch (Exception unused6) {
            }
        }
        oy oa = oa();
        if (oa != null) {
            try {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put("video_adapter_type", oa.st());
                jSONObject17.put("video_mute_type", oa.ix());
                jSONObject.put("video_config", jSONObject17);
            } catch (Exception unused7) {
            }
        }
        try {
            jSONObject.put("not_valid_download_url", qi());
        } catch (JSONException e4) {
            com.byazt.hd.ax.st(e4);
        }
        try {
            jSONObject.put("dynamic_configs", kj());
            String zv = zv();
            if (!TextUtils.isEmpty(zv)) {
                jSONObject.put("gnd_prefetch_cache_key", zv);
                jSONObject.put("gnd_prefetch_timing", ng());
            }
        } catch (JSONException e5) {
            com.byazt.hd.ax.st(e5);
        }
        try {
            jSONObject.put("twist_config", vg());
            jSONObject.put("shake_interact_conf", pj());
            jSONObject.put("twist_interact_conf", bh());
        } catch (JSONException e6) {
            com.byazt.hd.ax.st(e6);
        }
        try {
            z zVar = this.hx;
            if (zVar != null) {
                zVar.ix(jSONObject);
            }
        } catch (Throwable unused8) {
        }
        try {
            y yVar = this.br;
            if (yVar != null) {
                yVar.ix(jSONObject);
            }
        } catch (Throwable unused9) {
        }
        f f = f();
        if (f != null) {
            try {
                JSONObject jSONObject18 = new JSONObject();
                jSONObject18.put("lottie_tmp_url", f.l());
                JSONArray jSONArray4 = new JSONArray();
                List<mp> st = f.st();
                if (st != null) {
                    for (mp mpVar2 : st) {
                        if (mpVar2 != null) {
                            JSONObject jSONObject19 = new JSONObject();
                            jSONObject19.put("width", mpVar2.ix());
                            jSONObject19.put("height", mpVar2.l());
                            jSONObject19.put("url", mpVar2.st());
                            jSONArray4.put(jSONObject19);
                        }
                    }
                }
                JSONArray jSONArray5 = new JSONArray();
                List<com.byazt.o.k> ix = f.ix();
                if (ix != null) {
                    for (com.byazt.o.k kVar : ix) {
                        if (kVar != null) {
                            JSONObject jSONObject20 = new JSONObject();
                            jSONObject20.put("file_hash", kVar.getFileHash());
                            jSONObject20.put("resolution", kVar.getResolution());
                            jSONObject20.put("video_duration", kVar.getVideo_duration());
                            jSONObject20.put("video_url", kVar.getVideo_url());
                            jSONArray5.put(jSONObject20);
                        }
                    }
                }
                JSONObject jSONObject21 = new JSONObject();
                jSONObject21.put("bg_anim_img_android", jSONArray4);
                jSONObject21.put("bg_videos", jSONArray5);
                JSONObject jSONObject22 = new JSONObject();
                jSONObject22.put("sdk_template_info", jSONObject18);
                jSONObject22.put("aigc", jSONObject21);
                jSONObject.put("sdk_derive_info", jSONObject22);
            } catch (JSONException unused10) {
            }
        }
        try {
            jSONObject.put("disable_video_join", lg());
            jSONObject.put("disable_top_bar", t());
            jSONObject.put("disable_rtn_button", ek());
            jSONObject.put("disable_safe_area", mi());
            jSONObject.put("disable_slide_return", v());
        } catch (Throwable unused11) {
        }
        try {
            jSONObject.put("_ad_index", sw());
            return jSONObject;
        } catch (JSONException e7) {
            throw new RuntimeException(e7);
        }
    }

    public String ce() {
        return this.c;
    }

    public long ci() {
        return this.gu;
    }

    public int co() {
        aa aaVar = this.w;
        if (aaVar == null) {
            return 0;
        }
        return aaVar.dm();
    }

    public String cr() {
        return this.eg;
    }

    public int cz() {
        return this.fq;
    }

    public int d() {
        return this.lo;
    }

    public String db() {
        JSONObject jSONObject = this.qm;
        String optString = jSONObject != null ? jSONObject.optString("session_id") : "";
        return TextUtils.isEmpty(optString) ? um() : optString;
    }

    public j dk() {
        return this.xb;
    }

    public int dl() {
        return this.ws;
    }

    public int dp() {
        return this.u;
    }

    public String dq() {
        return this.aa;
    }

    public int ds() {
        return this.oy;
    }

    public aa.st dv() {
        aa aaVar = this.w;
        if (aaVar != null) {
            return aaVar.ax();
        }
        return null;
    }

    public JSONObject dw() {
        return this.xr;
    }

    public boolean e() {
        return ek() == 1;
    }

    public int eb() {
        return this.f3812tv;
    }

    public tf ed() {
        return this.ow;
    }

    public z ef() {
        return this.hx;
    }

    public int eg() {
        tf tfVar = this.ow;
        if (tfVar == null) {
            return 30;
        }
        return tfVar.l();
    }

    public int ek() {
        return this.ai;
    }

    public int el() {
        aa aaVar = this.w;
        if (aaVar == null) {
            return 82;
        }
        return aaVar.re();
    }

    public int eo() {
        return this.gh;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zw zwVar = (zw) obj;
            if (this.q.equals(zwVar.q) && this.dw.equals(zwVar.dw)) {
                return true;
            }
        }
        return false;
    }

    public int er() {
        int i = this.tp;
        if (i != -1) {
            return i;
        }
        if (com.byazt.iv.uh.v(this) == 7) {
            return 0;
        }
        return (com.byazt.iv.uh.v(this) == 8 && po() == 100.0f) ? 0 : 1;
    }

    public int eu() {
        return this.nx;
    }

    public boolean ev() {
        return this.ci;
    }

    public jf ey() {
        return this.i;
    }

    public boolean ez() {
        aa aaVar = this.w;
        return aaVar == null || aaVar.l();
    }

    public f f() {
        return this.ht;
    }

    public int fc() {
        if (this.k == 4 && TextUtils.isEmpty(this.aa)) {
            return this.hb;
        }
        return 0;
    }

    public long fh() {
        return this.e;
    }

    public int fi() {
        return this.lx;
    }

    public int fj() {
        return this.us;
    }

    public int fk() {
        return this.h;
    }

    public JSONObject fm() {
        return this.zo;
    }

    public int fq() {
        return this.zw;
    }

    public String g() {
        return this.dq;
    }

    public String gc() {
        return this.iy;
    }

    public i gf() {
        return this.bq;
    }

    public int gh() {
        aa aaVar = this.w;
        if (aaVar == null) {
            return 1;
        }
        return aaVar.st();
    }

    public long gi() {
        return this.rh;
    }

    public o gn() {
        return this.hp;
    }

    public int gu() {
        return this.gv;
    }

    public int gv() {
        return this.vr;
    }

    public qj gy() {
        return this.zg;
    }

    public String h() {
        return this.za;
    }

    public int hashCode() {
        return (this.q.hashCode() * 31) + this.dw.hashCode();
    }

    public int hb() {
        return this.k;
    }

    public long hf() {
        return this.kg;
    }

    public Map<String, Object> hn() {
        return this.ja;
    }

    public JSONObject hp() {
        return this.lg;
    }

    public String ht() {
        if (!TextUtils.isEmpty(this.or)) {
            this.or = this.or.trim();
        }
        return this.or;
    }

    public aa.ix hu() {
        aa aaVar = this.w;
        if (aaVar != null) {
            return aaVar.sl();
        }
        return null;
    }

    public String hx() {
        return this.qk;
    }

    public int i() {
        return this.mr;
    }

    public int id() {
        aa aaVar = this.w;
        if (aaVar == null) {
            return 50;
        }
        return aaVar.k();
    }

    public int ik() {
        return this.ez;
    }

    public jz io() {
        return this.fi;
    }

    public eb iv() {
        return this.jf;
    }

    public boolean ix() {
        return this.lu;
    }

    public String iy() {
        return this.sw;
    }

    public JSONObject iz() {
        if (this.gi == null) {
            try {
                if (!TextUtils.isEmpty(this.dw)) {
                    this.gi = new JSONObject(this.dw);
                }
            } catch (JSONException unused) {
            }
        }
        return this.gi;
    }

    public boolean j() {
        return this.od;
    }

    public boolean ja() {
        return this.n == 1;
    }

    public String jf() {
        return this.aq;
    }

    public an jj() {
        return this.pr;
    }

    public List<String> jm() {
        return this.t;
    }

    public String jn() {
        aa aaVar = this.w;
        return aaVar == null ? "" : aaVar.ix();
    }

    public String jr() {
        return this.dm;
    }

    public List<String> jx() {
        return this.ax;
    }

    public s jz() {
        return this.an;
    }

    public int k() {
        return this.dk;
    }

    public int kg() {
        return this.wy;
    }

    public String kj() {
        return this.bn;
    }

    public String kr() {
        return this.qj;
    }

    public boolean l() {
        return this.dk == 3;
    }

    public String ld() {
        return this.r;
    }

    public int lg() {
        return this.ub;
    }

    public int lk() {
        o oVar = this.hp;
        if (oVar == null) {
            return 90;
        }
        return oVar.l();
    }

    public boolean lo() {
        return (TextUtils.isEmpty(com.byazt.iv.uh.t(this)) || TextUtils.isEmpty(this.jz) || com.byazt.iv.uh.t(this).contains(this.jz)) ? false : true;
    }

    public int lu() {
        return q.m(this);
    }

    public String lv() {
        return this.ix;
    }

    public int lx() {
        return this.x;
    }

    public boolean m() {
        return lg() == 1;
    }

    public int mj() {
        o oVar = this.hp;
        if (oVar == null) {
            return 90;
        }
        return oVar.ix();
    }

    public String mm() {
        return this.af;
    }

    public String mn() {
        return this.kj;
    }

    public oj mo() {
        return this.ph;
    }

    public com.byazt.ow.st mp() {
        return this.ed;
    }

    public long mr() {
        return this.uh;
    }

    public int n() {
        if (po() != 100.0f || a.st(this) == 2) {
            return 0;
        }
        return this.px;
    }

    public aa.ix nb() {
        aa aaVar = this.w;
        if (aaVar != null) {
            return aaVar.t();
        }
        return null;
    }

    public int ng() {
        return this.eo;
    }

    public a nh() {
        return this.ey;
    }

    public px np() {
        return this.vf;
    }

    public String nr() {
        return this.rt;
    }

    public mp nx() {
        return this.eb;
    }

    public int o() {
        return this.tf;
    }

    public oy oa() {
        return this.yj;
    }

    public String oc() {
        return this.re;
    }

    public int od() {
        tf tfVar = this.ow;
        if (tfVar == null) {
            return 2;
        }
        return tfVar.st();
    }

    public String oe() {
        return this.dw;
    }

    public int oj() {
        return this.jn;
    }

    public g or() {
        return this.f3809a;
    }

    public JSONObject ot() {
        return this.qe;
    }

    public boolean ow() {
        return this.zw == 1;
    }

    public int oy() {
        return this.ds;
    }

    public String p() {
        return this.sv;
    }

    public int pc() {
        return this.uj;
    }

    public int pf() {
        return this.tk;
    }

    public boolean pg() {
        return this.by;
    }

    public int ph() {
        return this.ce;
    }

    public JSONObject pj() {
        return this.yb;
    }

    public float po() {
        if (this.lk <= 0.0f) {
            this.lk = 100.0f;
        }
        return (this.lk * 1000.0f) / 1000.0f;
    }

    public int pr() {
        return this.sn;
    }

    public iy ps() {
        return this.p;
    }

    public boolean pu() {
        return this.ca;
    }

    public q px() {
        return this.oe;
    }

    public boolean q() {
        return this.hf;
    }

    public float qe() {
        float f = this.sj;
        if (f < 0.07f || f > 0.175f) {
            this.sj = 0.07f;
        }
        return this.sj;
    }

    public float qh() {
        float f = this.jr;
        if (f < 0.0f || f > 50.0f) {
            this.jr = 0.0f;
        }
        return this.jr;
    }

    public boolean qi() {
        return this.su;
    }

    public String qj() {
        return this.yi;
    }

    public int qk() {
        tf tfVar = this.ow;
        if (tfVar == null) {
            return 16;
        }
        return tfVar.ix();
    }

    public int qm() {
        return this.d;
    }

    public List<mp> r() {
        return this.v;
    }

    public int re() {
        return this.xv;
    }

    public int rh() {
        aa aaVar = this.w;
        if (aaVar == null) {
            return 0;
        }
        return aaVar.lg();
    }

    public int rr() {
        return this.id;
    }

    public int rt() {
        return this.mp;
    }

    public String s() {
        return this.vc;
    }

    public ax sc() {
        return this.fh;
    }

    public int sj() {
        return this.mi;
    }

    public boolean sl() {
        return this.fk == 1;
    }

    public long sn() {
        return this.z;
    }

    public int sp() {
        return this.f3810io;
    }

    public void st(wy wyVar) {
        if (wyVar == null) {
            return;
        }
        if (this.td == null) {
            this.td = new ArrayList();
        }
        this.td.add(wyVar);
    }

    public String su() {
        return this.jz;
    }

    public boolean sv() {
        return this.b;
    }

    public int sw() {
        return this.oj;
    }

    public boolean sx() {
        return pc() == 1;
    }

    public int t() {
        return this.fm;
    }

    public int td() {
        JSONObject jSONObject = this.lg;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    public com.byazt.cy.ix tf() {
        return this.au;
    }

    public int tj() {
        return this.jm;
    }

    public JSONObject tk() {
        return this.m;
    }

    public boolean to() {
        return this.ut;
    }

    public int tp() {
        return this.to;
    }

    public dw tv() {
        return this.sx;
    }

    public aa u() {
        return this.w;
    }

    public int ub() {
        return this.zr;
    }

    public long uh() {
        return this.nb;
    }

    public int uj() {
        return this.el;
    }

    public String um() {
        return hashCode() + kr() + z();
    }

    public gi un() {
        return this.cz;
    }

    public yq ur() {
        return this.s;
    }

    public String us() {
        return this.sl;
    }

    public String ut() {
        return this.eu;
    }

    public int v() {
        return this.fk;
    }

    public com.byazt.su.ix vc() {
        com.byazt.on.ix.st();
        return this.l;
    }

    public v vd() {
        return this.pg;
    }

    public String vf() {
        return this.f;
    }

    public JSONObject vg() {
        return this.cr;
    }

    public uh vn() {
        return this.gc;
    }

    public boolean vr() {
        return this.co;
    }

    public vr vt() {
        return this.f3811kr;
    }

    public int vu() {
        return this.vu;
    }

    public int vz() {
        return this.sp;
    }

    public int w() {
        aa aaVar = this.w;
        return aaVar == null ? TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS : aaVar.eb();
    }

    public int wd() {
        return this.oc;
    }

    public JSONObject we() {
        return this.qm;
    }

    public int wg() {
        return this.vz;
    }

    public ek wl() {
        return this.jx;
    }

    public long wp() {
        return this.ab;
    }

    public int ws() {
        o oVar = this.hp;
        if (oVar == null) {
            return 0;
        }
        return oVar.st();
    }

    public String ww() {
        return this.wp;
    }

    public com.byazt.rk.st wy() {
        return this.xe;
    }

    public String x() {
        return this.hn;
    }

    public ez xb() {
        return this.y;
    }

    public int xe() {
        return this.yx;
    }

    public JSONObject xr() {
        return this.wg;
    }

    public id xv() {
        return this.st;
    }

    public String y() {
        return this.zh;
    }

    public boolean yb() {
        return dl() != 1;
    }

    public boolean ye() {
        if (vc() != null) {
            return vc().re();
        }
        return false;
    }

    public String yi() {
        aa aaVar = this.w;
        return aaVar == null ? "#008DEA" : aaVar.m();
    }

    public String yj() {
        return this.q;
    }

    public String yq() {
        return this.hu;
    }

    public re yx() {
        return this.iz;
    }

    public long z() {
        return this.iv;
    }

    public String za() {
        try {
            return iz().optString("convert_id", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean zc() {
        if (com.byazt.sqp.st.st(this)) {
            return true;
        }
        if (this.v.isEmpty()) {
            return false;
        }
        if (this.x == 4 && this.v.size() < 3) {
            return false;
        }
        Iterator<mp> it = this.v.iterator();
        while (it.hasNext()) {
            if (!it.next().eb()) {
                return false;
            }
        }
        return true;
    }

    public ja ze() {
        return this.nh;
    }

    public boolean zg() {
        int iy = com.byazt.iv.uh.iy(this);
        return iy == 3 || iy == 6;
    }

    public String zh() {
        aa aaVar = this.w;
        return aaVar == null ? "点击查看" : aaVar.v();
    }

    public boolean zo() {
        return eo() == 1;
    }

    public JSONObject zr() {
        return this.nr;
    }

    public String zv() {
        return this.lv;
    }

    public int zw() {
        return this.er;
    }

    public void a(int i) {
        if (i < 0 || i > 180) {
            this.ce = 50;
        } else {
            this.ce = i;
        }
    }

    public void aa(int i) {
        this.bv = i;
    }

    public void an(int i) {
        if (i < 0 || i > 100) {
            return;
        }
        this.h = i;
    }

    public void au(int i) {
        if (i <= 0 || i > 9) {
            this.u = 3;
        } else {
            this.u = i;
        }
    }

    public void ax(int i) {
        this.n = i;
    }

    public void b(int i) {
        if (i < 12) {
            i = 12;
        }
        if (i > 20) {
            i = 20;
        }
        this.fq = i;
    }

    public void by(int i) {
        this.ez = i;
    }

    public void c(int i) {
        this.vu = i;
    }

    public void d(int i) {
        this.eo = i;
    }

    public int dm() {
        return this.cb;
    }

    public void ds(int i) {
        this.hb = i;
    }

    public void dw(int i) {
        this.el = i;
    }

    public void e(int i) {
        this.oy = i;
    }

    public void eb(int i) {
        if (this.cb == 0) {
            this.cb = i;
        }
    }

    public void ek(int i) {
        this.f3810io = i;
    }

    public void f(int i) {
        this.tf = i;
    }

    public void g(int i) {
        this.px = i;
    }

    public void gi(int i) {
        this.nx = i;
    }

    public void gu(int i) {
        this.uj = i;
    }

    public void i(int i) {
        this.d = i;
    }

    public void ix(int i) {
        this.f3812tv = i;
    }

    public void iy(int i) {
        this.lo = i;
    }

    public void j(int i) {
        this.id = Math.max(0, i);
    }

    public void ja(int i) {
        this.zr = i;
    }

    public void jf(int i) {
        this.ds = i;
    }

    public void jz(int i) {
        this.mj = i;
    }

    public void k(int i) {
        this.ub = i;
    }

    public void l(int i) {
        this.xv = i;
    }

    public void lg(int i) {
        this.mr = i;
    }

    public void m(int i) {
        this.qi = i;
    }

    public boolean mi() {
        return this.qh && ax();
    }

    public void mp(int i) {
        this.tp = i;
    }

    public void nh(int i) {
        this.yx = i;
    }

    public void o(int i) {
        this.ww = i;
    }

    public void oj(int i) {
        this.ws = i;
    }

    public void p(int i) {
        this.sp = i;
    }

    public void px(int i) {
        this.jm = i;
    }

    public void q(int i) {
        this.o = i;
    }

    public void qj(int i) {
        this.oc = i;
    }

    public void re(int i) {
        this.fk = i;
    }

    public void rt(int i) {
        this.gh = i;
    }

    public void s(int i) {
        int i2 = 500;
        if (i == Integer.MIN_VALUE) {
            i = com.byazt.iv.uh.v(this) == 3 ? 500 : 1000;
        }
        if (i >= 500) {
            i2 = 3000;
            if (i <= 3000) {
                i2 = i;
            }
        }
        this.tk = i2;
    }

    public void sl(String str) {
        this.wd = str;
    }

    public void sp(int i) {
        this.us = i;
    }

    public void t(int i) {
        this.jn = i;
    }

    public void tp(int i) {
        this.oj = i;
    }

    public void uh(int i) {
        this.wy = i;
    }

    public void ut(int i) {
        this.mi = i;
    }

    public void v(String str) {
        this.hu = str;
    }

    public void vr(int i) {
        this.k = i;
    }

    public void wy(int i) {
        this.vr = i;
    }

    public void x(int i) {
        this.vz = i;
    }

    public void y(int i) {
        this.zw = i;
    }

    public void yq(int i) {
        this.x = i;
    }

    public void z(int i) {
        this.lx = i;
    }

    public void zw(int i) {
        this.j = i;
    }

    public void ab(int i) {
        if (i != 1) {
            i = 0;
        }
        this.sn = i;
    }

    public void ax(String str) {
        this.za = str;
    }

    public void by(String str) {
        this.af = str;
    }

    public void c(String str) {
        this.g = str;
    }

    public void dm(int i) {
        this.ai = i;
    }

    public void dw(String str) {
        this.rt = str;
    }

    public void e(String str) {
        this.re = str;
    }

    public void ek(String str) {
        this.c = str;
    }

    public void f(String str) {
        this.sl = str;
    }

    public void g(String str) {
        this.iy = str;
    }

    public void gi(String str) {
        this.jz = str;
    }

    public void i(String str) {
        this.q = str;
    }

    public void ix(boolean z) {
        this.qh = z;
    }

    public void iy(String str) {
        this.dm = str;
    }

    public void j(String str) {
        this.kj = str;
    }

    public void jf(String str) {
        this.f = str;
    }

    public void k(String str) {
        this.aq = str;
    }

    public void l(boolean z) {
        this.hf = z;
    }

    public void lg(String str) {
        this.eu = str;
    }

    public void m(String str) {
        this.dv = str;
    }

    public void mi(int i) {
        this.fm = i;
    }

    public void mp(String str) {
        this.wp = str;
    }

    public void p(String str) {
        this.dw = str;
    }

    public void q(String str) {
        this.ek = str;
    }

    public void qj(String str) {
        this.aa = str;
    }

    public void re(String str) {
        this.hn = str;
    }

    public void sl(int i) {
        this.mp = i;
    }

    public void t(String str) {
        this.vc = str;
    }

    public void ut(String str) {
        this.r = str;
    }

    public void v(int i) {
        this.to = i;
    }

    public void vr(String str) {
        this.bn = str;
    }

    public void wy(String str) {
        this.qk = str;
    }

    public void x(String str) {
        this.qj = str;
    }

    public void y(String str) {
        this.or = str;
    }

    public void yq(String str) {
        this.lv = str;
    }

    public void z(String str) {
        this.ix = str;
    }

    public void ab(String str) {
        this.eg = str;
    }

    public void dm(String str) {
        this.zh = str;
    }

    public void eb(String str) {
        this.sv = str;
    }

    public void ix(String str) {
        this.sw = str;
    }

    public void k(boolean z) {
        this.we = z;
    }

    public void l(String str) {
        this.dq = str;
    }

    public void lg(long j) {
        this.uh = j;
    }

    public void m(long j) {
        if (j != 0) {
            this.kg = j;
        } else {
            this.kg = System.currentTimeMillis() / 1000;
        }
    }

    public void mi(String str) {
        this.yi = str;
    }

    public void re(boolean z) {
        this.od = z;
    }

    public void sl(boolean z) {
        this.ci = z;
    }

    public wy st(String str) {
        List<wy> list = this.td;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.td.size(); i++) {
                wy wyVar = this.td.get(i);
                if (wyVar != null) {
                    String st = wyVar.st();
                    if (!TextUtils.isEmpty(st) && st.equals(str)) {
                        return wyVar;
                    }
                }
            }
        }
        return null;
    }

    public void t(JSONObject jSONObject) {
        this.qe = jSONObject;
    }

    public void v(boolean z) {
        this.ca = z;
    }

    public static boolean l(zw zwVar) {
        try {
            if (zwVar.we() != null) {
                if (zwVar.we().optInt("parent_type") == 1) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void dm(boolean z) {
        this.by = z;
    }

    public void eb(boolean z) {
        this.co = z;
    }

    public void ix(JSONObject jSONObject) {
        this.xr = jSONObject;
    }

    public void k(JSONObject jSONObject) {
        this.lg = jSONObject;
    }

    public void lg(boolean z) {
        this.b = z;
    }

    public void mi(boolean z) {
        this.ut = z;
    }

    public void re(long j) {
        this.ab = j;
    }

    public void sl(JSONObject jSONObject) {
        this.po = new gu(this, jSONObject);
    }

    public void v(JSONObject jSONObject) {
        this.dl = jSONObject;
    }

    public static boolean ix(zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        return zwVar.lx() == 5 || zwVar.lx() == 15 || zwVar.lx() == 166;
    }

    public void dm(long j) {
        this.yq = j;
    }

    public void eb(JSONObject jSONObject) {
        this.m = jSONObject;
    }

    public void k(long j) {
        this.e = j;
    }

    public void l(long j) {
        this.nb = j;
    }

    public void lg(JSONObject jSONObject) {
        this.cr = jSONObject;
    }

    public void m(boolean z) {
        this.su = z;
    }

    public void mi(long j) {
        this.gu = j;
    }

    public void re(JSONObject jSONObject) {
        this.qm = jSONObject;
    }

    public static boolean k(zw zwVar) {
        return zwVar != null && zwVar.bv == 1;
    }

    public static void re(zw zwVar) {
        if (zwVar == null) {
            return;
        }
        zwVar.zc = System.currentTimeMillis();
    }

    public void dm(JSONObject jSONObject) {
        this.zo = jSONObject;
    }

    public void eb(long j) {
        this.z = j;
    }

    public void l(JSONObject jSONObject) {
        this.nr = jSONObject;
    }

    public void m(JSONObject jSONObject) {
        this.yb = jSONObject;
    }

    public void mi(JSONObject jSONObject) {
        this.wg = jSONObject;
    }

    public static boolean eb(zw zwVar) {
        if (zwVar == null || zwVar.zc <= 0 || zwVar.ww <= 0) {
            return false;
        }
        boolean z = System.currentTimeMillis() - zwVar.zc < ((long) zwVar.ww);
        if (z) {
            zwVar.ye++;
            com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.tmb.zw.1
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.Q0, zw.this.ye);
                    jSONObject.put("click_freq", zw.this.ww);
                    return com.byazt.ir.ix.ix().st("click_intercept").dm(zw.this.oe()).ix(jSONObject.toString());
                }
            }, "click_intercept");
        }
        return z;
    }

    public void l(float f) {
        this.jr = f;
    }

    public void ix(long j) {
        this.iv = j;
    }

    public synchronized String st() {
        try {
            if (TextUtils.isEmpty(this.jj)) {
                String t = com.byazt.iv.uh.t(this);
                String bq = bq();
                String yj = yj();
                if (TextUtils.isEmpty(t)) {
                    t = "0";
                }
                if (TextUtils.isEmpty(yj)) {
                    yj = "0";
                }
                if (TextUtils.isEmpty(bq)) {
                    bq = "0";
                }
                this.jj = t + BundleUtil.UNDERLINE_TAG + bq + BundleUtil.UNDERLINE_TAG + yj;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.jj;
    }

    public void ix(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.gv = 2;
        } else {
            this.gv = (int) d;
        }
    }

    public void ix(mp mpVar) {
        this.v.add(mpVar);
    }

    public void ix(float f) {
        this.sj = f;
    }

    public void st(boolean z) {
        this.lu = z;
    }

    public void st(int i) {
        this.dk = i;
    }

    public void st(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.ht = new f();
            JSONObject optJSONObject = jSONObject.optJSONObject("sdk_template_info");
            if (optJSONObject != null) {
                this.ht.st(optJSONObject.optString("lottie_tmp_url"));
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("aigc");
            if (optJSONObject2 != null) {
                JSONArray optJSONArray = optJSONObject2.optJSONArray("bg_anim_img_android");
                if (optJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    this.ht.st(arrayList);
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONObject optJSONObject3 = optJSONArray.optJSONObject(i);
                        if (optJSONObject3 != null) {
                            mp mpVar = new mp();
                            mpVar.st(optJSONObject3.optInt("width"));
                            mpVar.ix(optJSONObject3.optInt("height"));
                            mpVar.st(optJSONObject3.optString("url"));
                            arrayList.add(mpVar);
                        }
                    }
                }
                JSONArray optJSONArray2 = optJSONObject2.optJSONArray("bg_videos");
                if (optJSONArray2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    this.ht.ix(arrayList2);
                    for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                        JSONObject optJSONObject4 = optJSONArray2.optJSONObject(i2);
                        if (optJSONObject4 != null) {
                            com.byazt.o.k kVar = new com.byazt.o.k();
                            kVar.setFileHash(optJSONObject4.optString("file_hash"));
                            kVar.setResolution(optJSONObject4.optString("resolution"));
                            kVar.setVideo_duration(optJSONObject4.optDouble("video_duration"));
                            kVar.setVideo_url(optJSONObject4.optString("video_url"));
                            arrayList2.add(kVar);
                        }
                    }
                }
            }
        }
    }

    public static boolean st(zw zwVar) {
        return zwVar != null && zwVar.oj() == 1;
    }

    public void st(long j) {
        this.rh = j;
    }

    public void st(com.byazt.rk.st stVar) {
        this.xe = stVar;
    }

    public void st(com.byazt.ow.st stVar) {
        this.ed = stVar;
    }

    public void st(double d) {
        if (d != 2.0d && d != 1.0d) {
            this.er = 2;
        } else {
            this.er = (int) d;
        }
    }

    public void st(s sVar) {
        this.an = sVar;
    }

    public void st(y yVar) {
        this.br = yVar;
    }

    public void st(b bVar) {
        this.ps = bVar;
    }

    public void st(a aVar) {
        this.ey = aVar;
    }

    public void st(q qVar) {
        this.oe = qVar;
    }

    public void st(d dVar) {
        this.ik = dVar;
    }

    public void st(com.byazt.cy.ix ixVar) {
        if (ixVar == null) {
            com.byazt.cy.ix ixVar2 = this.au;
            if (ixVar2 != null) {
                this.au = new l(ixVar2);
                return;
            }
            return;
        }
        this.au = ixVar;
    }

    public void st(g gVar) {
        this.f3809a = gVar;
    }

    public void st(aa aaVar) {
        this.w = aaVar;
    }

    public void st(re reVar) {
        this.iz = reVar;
    }

    public void st(ez ezVar) {
        this.y = ezVar;
    }

    public void st(mp mpVar) {
        this.eb = mpVar;
    }

    public void st(eb ebVar) {
        this.jf = ebVar;
    }

    public void st(jf jfVar) {
        this.i = jfVar;
    }

    public void st(iy iyVar) {
        this.p = iyVar;
    }

    public void st(Map<String, Object> map) {
        this.ja = map;
    }

    public void st(com.byazt.su.ix ixVar) {
        this.l = ixVar;
    }

    public void st(jz jzVar) {
        this.fi = jzVar;
    }

    public void st(ut utVar) {
        this.rr = utVar;
    }

    public void st(float f) {
        this.lk = f;
    }

    public void st(c cVar) {
        this.pc = cVar;
        if (cVar != null) {
            String ix = cVar.ix();
            String l = this.pc.l();
            if (TextUtils.isEmpty(ix)) {
                return;
            }
            com.byazt.gx.m.st(ix, l, (com.byazt.gx.l) null);
        }
    }

    public void st(dw dwVar) {
        this.sx = dwVar;
    }

    public void st(an anVar) {
        this.pr = anVar;
    }

    public void st(j jVar) {
        this.xb = jVar;
    }

    public void st(id idVar) {
        this.st = idVar;
    }

    public void st(tf tfVar) {
        this.ow = tfVar;
    }

    public void st(o oVar) {
        this.hp = oVar;
    }

    public void st(ja jaVar) {
        this.nh = jaVar;
    }

    public void st(ax axVar) {
        this.fh = axVar;
    }

    public void st(uh uhVar) {
        this.gc = uhVar;
    }

    public void st(px pxVar) {
        this.vf = pxVar;
    }

    public void st(ek ekVar) {
        this.jx = ekVar;
    }

    public void st(oy oyVar) {
        this.yj = oyVar;
    }

    public void st(v vVar) {
        this.pg = vVar;
    }

    public void st(yq yqVar) {
        this.s = yqVar;
    }

    public void st(com.byazt.o.k kVar) {
        if (this.y == null) {
            this.y = new ez();
        }
        this.y.st(kVar);
    }

    public void st(vr vrVar) {
        this.f3811kr = vrVar;
    }

    public void st(i iVar) {
        this.bq = iVar;
    }

    public void st(z zVar) {
        this.hx = zVar;
    }

    public void st(gi giVar) {
        this.cz = giVar;
    }

    public void st(oj ojVar) {
        this.ph = ojVar;
    }

    public void st(qj qjVar) {
        this.zg = qjVar;
    }
}
