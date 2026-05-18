package com.byazt.tmb;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 53})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class an {
    public int eb;
    public int ix;
    public int k;
    public String l;
    public boolean re;
    public int st;

    public an(JSONObject jSONObject) {
        this.re = false;
        JSONObject optJSONObject = jSONObject.optJSONObject("reward_live");
        if (optJSONObject != null) {
            this.re = true;
            ix(optJSONObject.optInt("reward_live_type", 1));
            l(optJSONObject.optInt("reward_live_style", 1));
            st(optJSONObject.optString("reward_live_text"));
            st(optJSONObject.optInt("reward_start_time", 5));
            k(optJSONObject.optInt("reward_close_time", 10));
        }
    }

    public static int dm(zw zwVar) {
        an lg = lg(zwVar);
        if (lg == null) {
            return 10;
        }
        return Math.max(lg.eb, 3);
    }

    public static int eb(zw zwVar) {
        an lg = lg(zwVar);
        if (lg == null) {
            return 1;
        }
        return lg.ix;
    }

    public static int ix(zw zwVar) {
        an lg = lg(zwVar);
        if (lg == null) {
            return 1;
        }
        return lg.st;
    }

    public static boolean k(zw zwVar) {
        int i;
        an lg = lg(zwVar);
        return lg != null && lg.re && com.byazt.qd.ix.st().st(zwVar) && ((i = lg.st) == 3 || i == 4);
    }

    public static boolean l(zw zwVar) {
        an lg = lg(zwVar);
        return lg == null || !lg.re || lg.st == 1;
    }

    private static an lg(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.jj();
    }

    public static int mi(zw zwVar) {
        an lg = lg(zwVar);
        if (lg == null) {
            return 5;
        }
        return Math.max(lg.k, 0);
    }

    public static String re(zw zwVar) {
        an lg = lg(zwVar);
        return lg == null ? "去抖音观看直播\n可提前5s获得奖励哦" : lg.l;
    }

    public void st(JSONObject jSONObject) {
        if (this.re) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("reward_live_type", this.st);
                jSONObject2.put("reward_live_style", this.ix);
                jSONObject2.put("reward_live_text", this.l);
                jSONObject2.put("reward_start_time", this.k);
                jSONObject2.put("reward_close_time", this.eb);
                jSONObject.put("reward_live", jSONObject2);
            } catch (JSONException e) {
                com.byazt.hd.ax.st(e);
            }
        }
    }

    private void ix(int i) {
        if (i != 2 && i != 3 && i != 4 && i != 1) {
            i = 1;
        }
        this.st = i;
    }

    private void k(int i) {
        if (i <= 3) {
            i = 3;
        }
        this.eb = i;
    }

    private void l(int i) {
        if (i != 1 && i != 2 && i != 3) {
            i = 1;
        }
        this.ix = i;
    }

    public static boolean st(zw zwVar) {
        an lg = lg(zwVar);
        if (lg == null) {
            return false;
        }
        return lg.re;
    }

    private void st(String str) {
        if (TextUtils.isEmpty(str)) {
            if (this.ix == 3) {
                str = "5s后将为你自动打开抖音\n在抖音观看直播\n可提前5s获得奖励哦";
            } else {
                str = "去抖音观看直播\n可提前5s获得奖励哦";
            }
        }
        this.l = str;
    }

    public void st(int i) {
        this.k = i;
    }
}
