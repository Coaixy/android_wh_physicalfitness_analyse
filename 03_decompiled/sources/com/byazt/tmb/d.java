package com.byazt.tmb;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class d {
    public String eb;
    public int ix;
    public String k;
    public int l;
    public int mi;
    public boolean re;
    public boolean st;

    public d(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("splash_card")) == null) {
            return;
        }
        this.re = true;
        this.st = optJSONObject.optBoolean("click_on_close", false);
        this.ix = optJSONObject.optInt("card_stay_count_down", 5);
        this.l = optJSONObject.optInt("card_click_area", 2);
        this.eb = optJSONObject.optString("card_text", "详情页或第三方应用");
        int optInt = optJSONObject.optInt("splash_card_style_id", 0);
        this.mi = optInt;
        if (optInt == 1) {
            this.k = optJSONObject.optString("card_top_text", "摇一摇或点击了解更多");
        } else {
            this.k = optJSONObject.optString("card_top_text", "点击跳转");
        }
    }

    public static boolean dm(zw zwVar) {
        d m = m(zwVar);
        if (m == null) {
            return true;
        }
        return m.st;
    }

    public static int eb(zw zwVar) {
        d m = m(zwVar);
        if (m == null) {
            return 0;
        }
        return m.mi;
    }

    public static void ix(zw zwVar) {
        d m = m(zwVar);
        if (m == null || zwVar.sv() || zwVar.br() == 2 || !m.re || ix() >= com.byazt.hv.jf.ix().lo()) {
            return;
        }
        com.byazt.zc.k.l(zwVar, "splash_ad", "if_splash_card");
        if (lg(zwVar)) {
            return;
        }
        com.byazt.zc.k.l(zwVar, "splash_ad", "card_show_fail");
    }

    public static String k(zw zwVar) {
        d m = m(zwVar);
        return m == null ? "点击跳转" : eb(zwVar) == 1 ? TextUtils.isEmpty(m.k) ? "摇一摇或点击了解更多" : m.k : TextUtils.isEmpty(m.k) ? "点击跳转" : m.k;
    }

    public static String l(zw zwVar) {
        d m = m(zwVar);
        return (m == null || TextUtils.isEmpty(m.eb)) ? "详情页或第三方应用" : m.eb;
    }

    public static boolean lg(zw zwVar) {
        if (zwVar == null || zwVar.nx() == null || !zwVar.nx().eb() || zwVar.r() == null || zwVar.r().isEmpty() || !zwVar.r().get(0).eb() || TextUtils.isEmpty(zwVar.af())) {
            return false;
        }
        if (TextUtils.isEmpty(zwVar.ce())) {
            return (zwVar.iv() == null || TextUtils.isEmpty(zwVar.iv().l())) ? false : true;
        }
        return true;
    }

    private static d m(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.au();
    }

    public static boolean mi(zw zwVar) {
        d m = m(zwVar);
        return m == null || m.l == 1;
    }

    public static int re(zw zwVar) {
        int i;
        d m = m(zwVar);
        if (m != null && (i = m.ix) > 0 && i <= 5) {
            return i;
        }
        return 5;
    }

    public void st(JSONObject jSONObject) {
        try {
            if (this.re) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("click_on_close", this.st);
                jSONObject2.put("card_stay_count_down", this.ix);
                jSONObject2.put("card_click_area", this.l);
                jSONObject2.put("card_text", this.eb);
                jSONObject2.put("card_top_text", this.k);
                jSONObject2.put("splash_card_style_id", this.mi);
                jSONObject.put("splash_card", jSONObject2);
            }
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static int ix() {
        int i = Calendar.getInstance().get(7);
        com.byazt.yk.l st = com.byazt.iv.vr.st(null);
        int i2 = st.get("splash_card_show_day", -1);
        int i3 = st.get("splash_card_show_count", 0);
        if (i2 == i) {
            return i3;
        }
        return 0;
    }

    public static boolean st(zw zwVar) {
        d m = m(zwVar);
        if (m != null && !zwVar.sv() && zwVar.br() != 2 && m.re && ix() < com.byazt.hv.jf.ix().lo() && lg(zwVar)) {
            return m.re;
        }
        return false;
    }

    public static void st() {
        int i = Calendar.getInstance().get(7);
        com.byazt.yk.l st = com.byazt.iv.vr.st(null);
        int i2 = st.get("splash_card_show_day", -1) == i ? st.get("splash_card_show_count", 0) : 0;
        st.put("splash_card_show_day", i);
        st.put("splash_card_show_count", i2 + 1);
    }
}
