package com.byazt.tmb;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 1860})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ja {
    public boolean ax;
    public int dm;
    public boolean e;
    public int eb;
    public int ek;
    public int ix;
    public int k;
    public boolean l;
    public int lg;
    public int m;
    public boolean mi;
    public int re;
    public String sl;
    public boolean st;
    public int t;
    public String v;

    public ja(JSONObject jSONObject) {
        this.m = 0;
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("reward_draw");
        if (optJSONObject != null) {
            this.ix = optJSONObject.optInt("max_draw_play_time", 10);
            this.k = optJSONObject.optInt("draw_rewarded_play_time", 30);
            this.eb = optJSONObject.optInt("skip_btn_left_style", 0);
            this.re = optJSONObject.optInt("skip_btn_right_style", 0);
            this.mi = optJSONObject.optBoolean("auto_slide", false);
            this.dm = optJSONObject.optInt("show_time_type", 0);
            this.lg = optJSONObject.optInt("tip_time", 0);
            this.m = optJSONObject.optInt("show_type", 0);
            this.l = optJSONObject.optBoolean("single_max_countdown", false);
            this.v = optJSONObject.optString("top_template_url");
            this.sl = optJSONObject.optString("top_template_md5");
            this.t = optJSONObject.optInt("top_template_timeout");
            this.ax = optJSONObject.optBoolean("can_cancel");
            this.ek = optJSONObject.optInt("init_status_time", 0);
            this.e = optJSONObject.optBoolean("is_pause_tip_by_express", false);
        } else {
            this.ix = 10;
            this.k = 30;
        }
        if (jSONObject.optJSONObject(com.umeng.analytics.pro.f.K) != null) {
            this.st = !TextUtils.isEmpty(r6.optString("group_id"));
        }
    }

    public static boolean ax(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return false;
        }
        return iy.ax;
    }

    public static boolean dm(zw zwVar) {
        ja iy = iy(zwVar);
        return iy != null && st(zwVar) && iy.m == 1;
    }

    public static boolean e(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return false;
        }
        return iy.e;
    }

    public static int eb(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return 0;
        }
        return iy.re;
    }

    public static int ek(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return 0;
        }
        return iy.ek;
    }

    public static int ix(zw zwVar) {
        int i;
        ja iy = iy(zwVar);
        if (iy != null && (i = iy.ix) > 0) {
            return i;
        }
        return 10;
    }

    private static ja iy(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.ze();
    }

    public static int k(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return 0;
        }
        return iy.eb;
    }

    public static int l(zw zwVar) {
        int i;
        ja iy = iy(zwVar);
        if (iy != null && (i = iy.k) > 0) {
            return i;
        }
        return 30;
    }

    public static int lg(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return 25;
        }
        return iy.lg;
    }

    public static boolean m(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return false;
        }
        return iy.l;
    }

    public static int mi(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return 10;
        }
        return iy.dm == 1 ? Math.min((int) Math.max(ez.mi(zwVar), l(zwVar)), 60) : l(zwVar);
    }

    public static boolean re(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return false;
        }
        return iy.mi;
    }

    public static String sl(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return null;
        }
        return iy.sl;
    }

    public static int t(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return 0;
        }
        return iy.t;
    }

    public static String v(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return null;
        }
        return iy.v;
    }

    public void st(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("max_draw_play_time", this.ix);
            jSONObject2.put("draw_rewarded_play_time", this.k);
            jSONObject2.put("skip_btn_left_style", this.eb);
            jSONObject2.put("skip_btn_right_style", this.re);
            jSONObject2.put("auto_slide", this.mi);
            jSONObject2.put("show_time_type", this.dm);
            jSONObject2.put("show_type", this.m);
            jSONObject2.put("tip_time", this.lg);
            jSONObject2.put("single_max_countdown", this.l);
            jSONObject2.put("top_template_url", this.v);
            jSONObject2.put("top_template_md5", this.sl);
            jSONObject2.put("top_template_timeout", this.t);
            jSONObject2.put("can_cancel", this.ax);
            jSONObject2.put("init_status_time", this.ek);
            jSONObject2.put("is_pause_tip_by_express", this.e);
            jSONObject.put("reward_draw", jSONObject2);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static boolean st(zw zwVar) {
        ja iy = iy(zwVar);
        if (iy == null) {
            return false;
        }
        return iy.st;
    }
}
