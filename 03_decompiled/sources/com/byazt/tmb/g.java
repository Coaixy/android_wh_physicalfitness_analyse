package com.byazt.tmb;

import com.huawei.hms.framework.common.BundleUtil;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class g {
    public int ax;
    public int dm;
    public int e;
    public int eb;
    public int ek;
    public int f;
    public int g;
    public String i;
    public int ix;
    public int iy;
    public String jf;
    public int k;
    public int l;
    public int lg;
    public int m;
    public int mi;
    public int q;
    public int re;
    public int sl;
    public int st;
    public int t;
    public int v;

    public g(JSONObject jSONObject) {
        this.st = 0;
        this.ix = 1;
        this.l = 1;
        this.k = 1;
        this.eb = 1;
        this.re = 1;
        this.mi = 0;
        this.dm = 0;
        this.lg = 0;
        this.m = 300;
        this.v = -1;
        this.sl = 1;
        this.t = 1;
        this.ax = 31457280;
        this.ek = 0;
        this.e = 0;
        this.iy = 0;
        this.f = 0;
        this.q = 0;
        this.g = 0;
        if (jSONObject == null) {
            return;
        }
        this.re = jSONObject.optInt("auto_open", 1);
        this.mi = jSONObject.optInt("download_mode", 0);
        this.dm = jSONObject.optInt("auto_control", 0);
        this.lg = jSONObject.optInt("auto_control_choose", 0);
        this.m = jSONObject.optInt("auto_control_time", 300);
        this.v = jSONObject.optInt("download_type", -1);
        this.sl = jSONObject.optInt("if_suspend_download", 1);
        this.st = jSONObject.optInt("if_send_click", 0);
        this.ix = jSONObject.optInt("dl_popup", 1);
        this.l = jSONObject.optInt("market_popup", 1);
        this.k = jSONObject.optInt("if_pop_lp", 1);
        this.eb = jSONObject.optInt("pop_up_style_id", 1);
        this.t = jSONObject.optInt("dl_network", 1);
        this.ax = jSONObject.optInt("dl_size", 31457280);
        this.ek = jSONObject.optInt("if_toast_market", 0);
        this.e = jSONObject.optInt("enable_download_opt", 0);
        this.g = jSONObject.optInt("show_7factors_card", 0);
        if (com.byazt.zq.ix.l()) {
            this.iy = 0;
        } else {
            this.iy = jSONObject.optInt("dl_suspend_popup", 0);
        }
        this.f = jSONObject.optInt("is_use_obm_convert", 0);
        this.q = jSONObject.optInt("enable_notification", 0);
        this.jf = jSONObject.optString("ugen_url");
        String optString = jSONObject.optString("ugen_md5");
        this.i = optString;
        com.byazt.gx.m.st(this.jf, optString, (com.byazt.gx.l) null);
    }

    public static int ax(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 1;
        }
        return p.l;
    }

    public static boolean dm(zw zwVar) {
        g p = p(zwVar);
        return p != null && p.dm == 1;
    }

    public static int e(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 1;
        }
        return p.t;
    }

    public static int eb(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 1;
        }
        return p.re;
    }

    public static int ek(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 1;
        }
        return p.k;
    }

    public static boolean f(zw zwVar) {
        g p = p(zwVar);
        return p != null && p.ek == 1;
    }

    public static int g(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 0;
        }
        return p.iy;
    }

    public static String i(zw zwVar) {
        g p = p(zwVar);
        return p == null ? "" : p.i;
    }

    public static int ix(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 0;
        }
        return p.eb();
    }

    public static int iy(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 31457280;
        }
        return p.ax * 1048576;
    }

    public static String jf(zw zwVar) {
        g p = p(zwVar);
        return p == null ? "" : p.jf;
    }

    public static String k(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return "close_obm";
        }
        int eb = p.eb();
        String dq = zwVar.dq();
        if (eb == 1 && dq != null) {
            return "open";
        }
        return "close_" + eb + BundleUtil.UNDERLINE_TAG + dq;
    }

    public static int l(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 0;
        }
        return p.re();
    }

    public static boolean lg(zw zwVar) {
        g p = p(zwVar);
        return p != null && p.lg == 1;
    }

    public static int m(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 300;
        }
        return p.m;
    }

    public static int mi(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return -1;
        }
        return p.v;
    }

    private static g p(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.or();
    }

    public static int q(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 1;
        }
        return p.eb;
    }

    public static int re(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 0;
        }
        return p.mi;
    }

    public static int sl(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 0;
        }
        return p.st;
    }

    public static boolean st(zw zwVar) {
        g p = p(zwVar);
        return p != null && p.e == 1;
    }

    public static int t(zw zwVar) {
        g p = p(zwVar);
        if (p == null) {
            return 1;
        }
        return p.ix;
    }

    public static boolean v(zw zwVar) {
        g p = p(zwVar);
        return p != null && p.sl == 1;
    }

    public int eb() {
        return this.f;
    }

    public int ix() {
        return this.mi;
    }

    public boolean l() {
        return this.g == 1;
    }

    public int mi() {
        return this.iy;
    }

    public int re() {
        return this.q;
    }

    public int st() {
        return this.ix;
    }

    public void st(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("auto_open", this.re);
            jSONObject2.put("download_mode", this.mi);
            jSONObject2.put("download_type", this.v);
            jSONObject2.put("auto_control", this.dm);
            jSONObject2.put("auto_control_choose", this.lg);
            jSONObject2.put("auto_control_time", this.m);
            jSONObject2.put("if_suspend_download", this.sl);
            jSONObject2.put("if_send_click", this.st);
            jSONObject2.put("dl_popup", this.ix);
            jSONObject2.put("market_popup", this.l);
            jSONObject2.put("if_pop_lp", this.k);
            jSONObject2.put("pop_up_style_id", this.eb);
            jSONObject2.put("dl_network", this.t);
            jSONObject2.put("dl_size", this.ax);
            jSONObject2.put("if_toast_market", this.ek);
            jSONObject2.put("enable_download_opt", this.e);
            jSONObject2.put("dl_suspend_popup", this.iy);
            jSONObject2.put("is_use_obm_convert", this.f);
            jSONObject2.put("ugen_url", this.jf);
            jSONObject2.put("ugen_md5", this.i);
            jSONObject2.put("enable_notification", this.q);
            jSONObject2.put("show_7factors_card", this.g);
            jSONObject.put("download_conf", jSONObject2);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public boolean k() {
        return this.sl == 1;
    }
}
