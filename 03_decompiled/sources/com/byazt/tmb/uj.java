package com.byazt.tmb;

import android.text.TextUtils;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 471})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class uj extends t {
    public int dm;
    public String eb;
    public int ix;
    public String k;
    public int l;
    public int lg;
    public int m;
    public int mi;
    public String re;
    public int sl;
    public int t;
    public int v;

    public uj(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return;
        }
        this.ix = jSONObject.optInt("render_sequence");
        this.l = jSONObject.optInt("displayAreaAndroid");
        this.k = jSONObject.optString("ugen_md5");
        this.eb = jSONObject.optString("ugen_id");
        this.re = jSONObject.optString("ugen_url");
        this.v = jSONObject.optInt("if_stay_top", 0);
        this.mi = jSONObject.optInt("need_backup_convert_area", 0);
        this.dm = jSONObject.optInt("min_height", 0);
        this.lg = jSONObject.optInt("min_width", 0);
        this.m = jSONObject.optInt("min_ratio", 0);
        this.sl = jSONObject.optInt("mode");
        this.t = jSONObject.optInt("render_control", 0);
        this.st = i;
    }

    public int dm() {
        return this.t;
    }

    @Override // com.byazt.tmb.t
    public String eb() {
        return this.eb;
    }

    @Override // com.byazt.tmb.t
    public int k() {
        return this.l;
    }

    @Override // com.byazt.tmb.t
    public int l() {
        return this.ix;
    }

    public String lg() {
        return this.k;
    }

    public String m() {
        return this.re;
    }

    public int mi() {
        return this.sl;
    }

    public int re() {
        return this.v;
    }

    public boolean sl() {
        return !TextUtils.isEmpty(this.re);
    }

    public boolean st(int i, int i2) {
        int k = com.byazt.iv.tp.k(com.byazt.hv.jf.getContext(), i);
        int k2 = com.byazt.iv.tp.k(com.byazt.hv.jf.getContext(), i2);
        int i3 = this.lg;
        if (i3 != 0 && k < i3) {
            return false;
        }
        int i4 = this.dm;
        if (i4 == 0 || k2 >= i4) {
            return k == 0 || k2 == 0 || ((float) k2) / ((float) k) >= ((float) this.m);
        }
        return false;
    }

    public boolean v() {
        return this.mi == 1;
    }
}
