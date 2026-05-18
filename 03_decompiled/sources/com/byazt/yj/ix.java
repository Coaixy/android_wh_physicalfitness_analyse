package com.byazt.yj;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.tmb.a;
import com.byazt.tmb.an;
import com.byazt.tmb.ez;
import com.byazt.tmb.g;
import com.byazt.tmb.mp;
import com.byazt.tmb.q;
import com.byazt.tmb.s;
import com.byazt.tmb.vz;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.huawei.hms.ads.ClickAreaSource;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.connect.common.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 34, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static Map<String, String> eb(zw zwVar) {
        HashMap hashMap = null;
        if (zwVar == null) {
            return null;
        }
        List<mp> r = zwVar.r();
        if (r != null && r.size() > 0) {
            hashMap = new HashMap();
            for (mp mpVar : r) {
                if (mpVar != null) {
                    hashMap.put(mpVar.st(), mpVar.mi());
                }
            }
        }
        return hashMap;
    }

    public static JSONObject ix(zw zwVar) {
        int[] eb;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", zwVar.vf());
            if (zwVar.nx() != null) {
                jSONObject.put("icon", zwVar.nx().st());
            }
            JSONArray jSONArray = new JSONArray();
            if (zwVar.r() != null) {
                for (int i = 0; i < zwVar.r().size(); i++) {
                    mp mpVar = zwVar.r().get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", mpVar.l());
                    jSONObject2.put("width", mpVar.ix());
                    jSONObject2.put("url", mpVar.st());
                    jSONObject2.put("image_key", mpVar.mi());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", zwVar.lx());
            jSONObject.put("interaction_type", zwVar.hb());
            jSONObject.put("is_compliance_template", l(zwVar));
            jSONObject.put("title", zwVar.af());
            jSONObject.put("description", zwVar.gc());
            jSONObject.put("source", zwVar.ce());
            if (zwVar.iv() != null) {
                jSONObject.put("comment_num", zwVar.iv().re());
                jSONObject.put("score", zwVar.iv().eb());
                jSONObject.put("app_size", zwVar.iv().mi());
                jSONObject.put("app", zwVar.iv().dm());
            }
            if (ez.ek(zwVar) != null) {
                JSONObject jsonObj = ez.ax(zwVar).toJsonObj();
                if (zwVar.rr() > 0 && ez.mi(zwVar) > zwVar.rr()) {
                    jsonObj.put("video_duration", zwVar.rr());
                }
                if (com.byazt.agh.st.st(zwVar) && (eb = ez.eb(zwVar)) != null && eb.length >= 2 && !com.byazt.agh.st.mi(zwVar)) {
                    jsonObj.put("cover_width", eb[0]);
                    jsonObj.put("cover_height", eb[1]);
                }
                ez.mi(zwVar);
                jSONObject.put("video", jsonObj);
            }
            if (s.iy(zwVar)) {
                jSONObject.put("reward_full_play_time", s.ek(zwVar));
                jSONObject.put("reward_full_time_type", 1);
            }
            jSONObject.put("reward_need_click", s.gi(zwVar));
            if (a.re(zwVar) != null) {
                jSONObject.put("dynamic_creative", a.re(zwVar).mi());
            }
            jSONObject.put("live_ad", re(zwVar));
            st(zwVar, jSONObject);
            if (com.byazt.qd.ix.st().ix(zwVar)) {
                jSONObject.put("live_interaction_type", 2);
            } else {
                jSONObject.put("live_interaction_type", 1);
            }
            jSONObject.put("adx_name", zwVar.ht());
            jSONObject.put("can_show_interactive", zwVar.ev());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String k(zw zwVar) {
        if (a.re(zwVar) == null) {
            return null;
        }
        return a.re(zwVar).ix();
    }

    public static boolean l(zw zwVar) {
        return zwVar != null && g.t(zwVar) == 2;
    }

    private static JSONObject re(zw zwVar) {
        JSONObject jSONObject = new JSONObject();
        if (zwVar != null && com.byazt.sqp.st.st(zwVar)) {
            try {
                jSONObject.put("live_show_time", yq.ix(zwVar));
                jSONObject.put("live_author_nickname", yq.l(zwVar));
                if (yq.k(zwVar) > 0) {
                    jSONObject.put("live_author_follower_count", yq.k(zwVar));
                }
                if (yq.eb(zwVar) > 0) {
                    jSONObject.put("live_watch_count", yq.eb(zwVar));
                }
                jSONObject.put("live_description", yq.re(zwVar));
                jSONObject.put("live_feed_url", yq.mi(zwVar));
                jSONObject.put("live_cover_image_url", yq.dm(zwVar));
                jSONObject.put("live_avatar_url", yq.lg(zwVar));
                jSONObject.put("live_cover_image_width", yq.sl(zwVar));
                jSONObject.put("live_cover_image_height", yq.t(zwVar));
                jSONObject.put("live_avatar_width", yq.m(zwVar));
                jSONObject.put("live_avatar_height", yq.v(zwVar));
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    public static JSONObject st(float f, float f2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", f);
            jSONObject.put("height", f2);
            if (z) {
                jSONObject.put("isLandscape", true);
            }
            return jSONObject;
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }

    public static JSONObject st(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return null;
        }
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            Context context = jf.getContext();
            jSONObject.put("width", tp.k(context, width) * 1.0f);
            jSONObject.put("height", tp.k(context, height) * 1.0f);
            return jSONObject;
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }

    public static JSONObject st(zw zwVar) {
        vz mi = a.mi(zwVar);
        if (mi == null) {
            return null;
        }
        String k = mi.k();
        try {
            if (!TextUtils.isEmpty(k)) {
                return new JSONObject(k);
            }
            String st = com.byazt.bo.ix.st().st("ad", mi.st(), mi.ix());
            if (!TextUtils.isEmpty(st)) {
                return new JSONObject(st);
            }
            ax.k("TemplateUtils", "template is null");
            return null;
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }

    public static JSONObject st(zw zwVar, JSONObject jSONObject, JSONObject jSONObject2, boolean z, String str, boolean z2) {
        JSONObject cb = zwVar.cb();
        try {
            cb.put("xSetting", com.byazt.hv.mp.st(zwVar, (AtomicBoolean) null));
            cb.put("xAdInfo", st(zwVar, str));
            JSONObject jSONObject3 = new JSONObject();
            com.byazt.hv.mp.st(jSONObject3, uh.v(zwVar));
            jSONObject3.put(Constants.PARAM_PLATFORM, "android");
            cb.put("xAppInfo", jSONObject3);
            cb.put("xCreative", ix(zwVar));
            if (jSONObject2 != null) {
                cb.put("xTemplate", jSONObject2);
            }
            if (jSONObject != null) {
                float optDouble = (float) jSONObject.optDouble("width");
                float optDouble2 = (float) jSONObject.optDouble("height");
                boolean optBoolean = jSONObject.optBoolean("isLandscape");
                if (!Float.isNaN(optDouble) && !Float.isNaN(optDouble2)) {
                    if (z2 && jf.ix().fm()) {
                        float f = jf.getContext().getResources().getDisplayMetrics().density;
                        float f2 = Resources.getSystem().getDisplayMetrics().density;
                        jSONObject.put("width", tp.ix(f2, tp.st(f, optDouble)));
                        jSONObject.put("height", tp.ix(f2, tp.st(f, optDouble2)));
                    } else {
                        if (!z2 && jf.ix().ai() && !optBoolean) {
                            jSONObject.put("width", Math.min(optDouble, tp.k(jf.getContext(), tp.k(jf.getContext()))));
                        }
                        jSONObject.put("height", optDouble2);
                    }
                } else {
                    jSONObject.put("width", 0.0d);
                    jSONObject.put("height", 0.0d);
                }
                cb.put("xSize", jSONObject);
            }
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            Context context = jf.getContext();
            jSONObject5.put("width", tp.k(context, tp.k(context)));
            jSONObject5.put("height", tp.k(context, tp.eb(context)));
            jSONObject4.put("screen_size", jSONObject5);
            jSONObject4.put("content_size", jSONObject);
            jSONObject4.put(Constants.PARAM_PLATFORM, "android");
            cb.put("xEnvInfo", jSONObject4);
            cb.put("gesture_through_enable", z && jf.ix().ow());
        } catch (Exception e) {
            ax.st(e);
        }
        return cb;
    }

    public static String ix(zw zwVar, String str) {
        List<mp> r;
        if (zwVar != null && (r = zwVar.r()) != null && r.size() > 0) {
            for (mp mpVar : r) {
                if (mpVar != null && TextUtils.equals(str, mpVar.st())) {
                    return mpVar.mi();
                }
            }
        }
        return null;
    }

    public static JSONObject st(zw zwVar, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            String yj = zwVar.yj();
            if (!TextUtils.isEmpty(yj)) {
                jSONObject.put(ba.D, yj);
            }
            String oe = zwVar.oe();
            if (!TextUtils.isEmpty(oe)) {
                jSONObject.put("log_extra", oe);
            }
            String q = uh.q(zwVar);
            if (!TextUtils.isEmpty(q)) {
                jSONObject.put("download_url", q);
            }
            jSONObject.put("isDirectDownload", zwVar.q());
            jSONObject.put("dynamic_configs", zwVar.kj());
            if (!TextUtils.isEmpty(str) && str.contains("advance_reward")) {
                jSONObject.put(com.umeng.socialize.tracker.a.h, str);
            }
            if (q.t(zwVar)) {
                jSONObject.put("voice_btn_position", q.iy(zwVar));
            }
            jSONObject.put("if_show_win", zwVar.fq());
            String mn = zwVar.mn();
            if (!TextUtils.isEmpty(mn) && mn.contains(",")) {
                jSONObject.put("isMultAd", 1);
            }
            jSONObject.put("is_derive_image", com.byazt.agh.st.k(zwVar));
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject;
    }

    public static JSONObject st(float f, float f2, boolean z, zw zwVar, boolean z2) {
        String str;
        String str2;
        com.byazt.oq.ix st;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.PARAM_PLATFORM, "android");
            JSONObject jSONObject2 = new JSONObject();
            if (z2 && jf.ix().fm()) {
                float f3 = jf.getContext().getResources().getDisplayMetrics().density;
                float f4 = Resources.getSystem().getDisplayMetrics().density;
                jSONObject2.put("width", tp.ix(f4, tp.st(f3, f)));
                jSONObject2.put("height", tp.ix(f4, tp.st(f3, f2)));
            } else {
                jSONObject2.put("width", f);
                jSONObject2.put("height", f2);
            }
            if (z) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            jSONObject.put(ClickAreaSource.CREATIVE, ix(zwVar));
            if (a.re(zwVar) != null) {
                str = a.re(zwVar).eb();
                str2 = a.re(zwVar).re();
            } else {
                str = null;
                str2 = null;
            }
            if (TextUtils.isEmpty(str)) {
                str = (a.re(zwVar) == null || (st = com.byazt.to.ix.st(a.re(zwVar).ix())) == null) ? null : st.eb();
            }
            jSONObject.put("template_Plugin", str);
            jSONObject.put("diff_template_Plugin", str2);
            jSONObject.put("dynamic_configs", zwVar.kj());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject st(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray optJSONArray = jSONObject2.optJSONArray("keys");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String optString = optJSONArray.optString(i);
                    if (jSONObject.has(optString)) {
                        jSONObject3.put(optString, jSONObject.opt(optString));
                    }
                }
                jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                jSONObject3.put("xSize", jSONObject.opt("xSize"));
                jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                return jSONObject3;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void st(zw zwVar, JSONObject jSONObject) {
        if (uh.v(zwVar) == 7 && an.st(zwVar)) {
            zwVar.jj().st(jSONObject);
        }
    }
}
