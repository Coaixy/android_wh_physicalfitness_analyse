package com.byazt.tmb;

import android.text.TextUtils;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class q {
    public String dm;
    public int eb;
    public int ix;
    public int k;
    public int l;
    public String lg;
    public int m;
    public boolean mi;
    public int re;
    public String st;

    public q(JSONObject jSONObject) {
        this.ix = 0;
        if (jSONObject == null) {
            return;
        }
        int optInt = jSONObject.optInt("reward_browse_type", 0);
        this.ix = optInt;
        if (optInt < 0 || optInt > 3) {
            this.ix = 0;
        }
        if (this.ix == 2) {
            this.ix = 3;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("direct_landing_page_info");
        if (optJSONObject != null) {
            this.st = optJSONObject.optString("direct_landing_url");
            this.l = optJSONObject.optInt("display_duration", 0);
            this.k = optJSONObject.optInt("close_time", 0);
            this.eb = optJSONObject.optInt("page_type");
            this.re = optJSONObject.optInt("show_type");
            this.mi = optJSONObject.optBoolean("is_landing_with_sound", false);
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("reward_browse_banner");
            if (optJSONObject2 != null) {
                this.dm = optJSONObject2.optString("ugen_url");
                this.lg = optJSONObject2.optString("ugen_md5");
            }
            this.m = optJSONObject.optInt("close_btn_position");
        }
    }

    public static com.byazt.rk.st ax(zw zwVar) {
        q f = f(zwVar);
        if (f == null || TextUtils.isEmpty(f.dm)) {
            return null;
        }
        com.byazt.rk.st stVar = new com.byazt.rk.st();
        stVar.l(f.dm);
        stVar.ix(f.lg);
        stVar.st(f.dm);
        return stVar;
    }

    public static String dm(zw zwVar) {
        q f = f(zwVar);
        return f == null ? "" : f.st;
    }

    public static boolean e(zw zwVar) {
        q f = f(zwVar);
        return f != null && f.m == 2;
    }

    public static boolean eb(zw zwVar) {
        q f = f(zwVar);
        if (f == null || f.eb != 4) {
            return false;
        }
        int v = com.byazt.iv.uh.v(zwVar);
        return v == 3 || v == 4 || v == 5 || v == 9;
    }

    public static boolean ek(zw zwVar) {
        q f = f(zwVar);
        return f != null && f.m == 1;
    }

    private static q f(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.px();
    }

    public static boolean ix(zw zwVar) {
        if (st(zwVar)) {
            return lg(zwVar);
        }
        return false;
    }

    public static int iy(zw zwVar) {
        q f = f(zwVar);
        if (f == null) {
            return 0;
        }
        return f.m;
    }

    public static boolean k(zw zwVar) {
        q f = f(zwVar);
        return f != null && st(zwVar) && f.ix == 1 && f.eb == 2;
    }

    public static boolean l(zw zwVar) {
        q f = f(zwVar);
        return f != null && f.ix == 1 && f.eb == 1;
    }

    public static boolean lg(zw zwVar) {
        q f = f(zwVar);
        if (f == null) {
            return false;
        }
        return f.mi;
    }

    public static int m(zw zwVar) {
        q f = f(zwVar);
        if (f == null) {
            return 0;
        }
        return f.ix;
    }

    public static boolean mi(zw zwVar) {
        q f = f(zwVar);
        return f != null && f.re == 3;
    }

    public static boolean re(zw zwVar) {
        q f = f(zwVar);
        return f != null && f.eb == 3;
    }

    public static int sl(zw zwVar) {
        int i;
        q f = f(zwVar);
        if (f != null && (i = f.k) >= 0) {
            return i;
        }
        return 0;
    }

    public static boolean t(zw zwVar) {
        return f(zwVar) != null && m(zwVar) == 3 && st(zwVar);
    }

    public static int v(zw zwVar) {
        int i;
        q f = f(zwVar);
        if (f != null && (i = f.l) >= 0) {
            return i;
        }
        return 0;
    }

    public void st(JSONObject jSONObject) {
        try {
            jSONObject.put("reward_browse_type", this.ix);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("direct_landing_url", this.st);
            jSONObject2.put("display_duration", this.l);
            jSONObject2.put("close_time", this.k);
            jSONObject2.put("page_type", this.eb);
            jSONObject2.put("show_type", this.re);
            jSONObject2.put("close_btn_position", this.m);
            jSONObject2.put("is_landing_with_sound", this.mi);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ugen_url", this.dm);
            jSONObject3.put("ugen_md5", this.lg);
            jSONObject2.put("reward_browse_banner", jSONObject3);
            jSONObject.put("direct_landing_page_info", jSONObject2);
        } catch (Exception e2) {
            com.byazt.hd.ax.st(e2);
        }
    }

    public static boolean st(zw zwVar) {
        q f = f(zwVar);
        return (f == null || m(zwVar) == 0 || TextUtils.isEmpty(f.st)) ? false : true;
    }
}
