package com.byazt.tmb;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 153})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class yq {
    public String dm;
    public String eb;
    public String ix;
    public int k;
    public int l;
    public int lg;
    public int m;
    public String mi;
    public String re;
    public int sl;
    public int st;
    public boolean t;
    public int v;

    public yq(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("live_ad")) == null) {
            return;
        }
        this.t = true;
        st(optJSONObject.optInt("live_show_time", 60));
        this.ix = optJSONObject.optString("live_author_nickname");
        this.l = optJSONObject.optInt("live_author_follower_count", -1);
        this.k = optJSONObject.optInt("live_watch_count", -1);
        this.eb = optJSONObject.optString("live_description");
        this.re = optJSONObject.optString("live_feed_url");
        this.mi = optJSONObject.optString("live_cover_image_url");
        this.dm = optJSONObject.optString("live_avatar_url");
        this.lg = optJSONObject.optInt("live_avatar_width");
        this.m = optJSONObject.optInt("live_avatar_height");
        this.v = optJSONObject.optInt("live_cover_width");
        this.sl = optJSONObject.optInt("live_cover_height");
    }

    private static yq ax(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.ur();
    }

    public static String dm(zw zwVar) {
        yq ax = ax(zwVar);
        return ax == null ? "" : ax.mi;
    }

    public static int eb(zw zwVar) {
        yq ax = ax(zwVar);
        if (ax == null) {
            return 0;
        }
        return ax.k;
    }

    public static int ix(zw zwVar) {
        yq ax = ax(zwVar);
        if (ax == null) {
            return 0;
        }
        return ax.st;
    }

    public static int k(zw zwVar) {
        yq ax = ax(zwVar);
        if (ax == null) {
            return 0;
        }
        return ax.l;
    }

    public static String l(zw zwVar) {
        yq ax = ax(zwVar);
        return ax == null ? "" : ax.ix;
    }

    public static String lg(zw zwVar) {
        yq ax = ax(zwVar);
        return ax == null ? "" : ax.dm;
    }

    public static int m(zw zwVar) {
        yq ax = ax(zwVar);
        if (ax == null) {
            return 0;
        }
        return ax.lg;
    }

    public static String mi(zw zwVar) {
        yq ax = ax(zwVar);
        return ax == null ? "" : ax.re;
    }

    public static String re(zw zwVar) {
        yq ax = ax(zwVar);
        return ax == null ? "" : ax.eb;
    }

    public static int sl(zw zwVar) {
        yq ax = ax(zwVar);
        if (ax == null) {
            return 0;
        }
        return ax.v;
    }

    public static int t(zw zwVar) {
        yq ax = ax(zwVar);
        if (ax == null) {
            return 0;
        }
        return ax.sl;
    }

    public static int v(zw zwVar) {
        yq ax = ax(zwVar);
        if (ax == null) {
            return 0;
        }
        return ax.m;
    }

    public boolean st() {
        return this.t;
    }

    public void st(JSONObject jSONObject) {
        if (this.t) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("live_show_time", this.st);
                jSONObject2.put("live_author_nickname", this.ix);
                jSONObject2.put("live_author_follower_count", this.l);
                jSONObject2.put("live_watch_count", this.k);
                jSONObject2.put("live_description", this.eb);
                jSONObject2.put("live_feed_url", this.re);
                jSONObject2.put("live_cover_image_url", this.mi);
                jSONObject2.put("live_avatar_url", this.dm);
                jSONObject2.put("live_cover_width", this.v);
                jSONObject2.put("live_cover_height", this.sl);
                jSONObject2.put("live_avatar_width", this.lg);
                jSONObject2.put("live_avatar_height", this.m);
                jSONObject.put("live_ad", jSONObject2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean st(zw zwVar) {
        yq ax = ax(zwVar);
        if (ax == null) {
            return false;
        }
        return ax.t;
    }

    public void st(int i) {
        if (i <= 0 || i > 300) {
            i = 60;
        }
        this.st = i;
    }
}
