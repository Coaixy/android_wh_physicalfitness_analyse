package com.byazt.tmb;

import android.graphics.Color;
import android.text.TextUtils;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 1133})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class aa {
    public st ax;
    public int dm;
    public int eb;
    public int ek;
    public String ix;
    public int k;
    public int mi;
    public int re;
    public ix sl;
    public int st;
    public int t;
    public ix v;
    public boolean l = false;
    public String lg = "#008DEA";
    public String m = "点击查看";
    public float e = 0.0f;
    public int iy = 0;
    public int f = 0;
    public int q = 55;
    public int g = 0;
    public float jf = 0.0f;
    public int i = 100;
    public int p = 0;
    public int x = 0;
    public int c = 0;

    @com.byazt.od.st(st = {0, 1, 167, 2111})
    public class ix {
        public int st;

        public ix(JSONObject jSONObject, int i) {
            this.st = 14;
            if (jSONObject == null) {
                return;
            }
            this.st = jSONObject.optInt("font_size", i);
        }

        public int ix() {
            return this.st;
        }

        public JSONObject st() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("font_size", this.st);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    @com.byazt.od.st(st = {0, 1, 167, 2141})
    public class st {
        public int ix;
        public int k;
        public int l;
        public int st;

        public st(JSONObject jSONObject, int i) {
            this.st = 30;
            this.ix = 30;
            this.l = 150;
            this.k = 40;
            if (jSONObject == null) {
                if (i == 2) {
                    this.l = 40;
                    this.k = 20;
                    return;
                }
                return;
            }
            int optInt = jSONObject.optInt("left_margin", 30);
            this.st = optInt;
            if (optInt < 0 || optInt > aa.this.gi()) {
                this.st = 30;
            }
            int optInt2 = jSONObject.optInt("right_margin", 30);
            this.ix = optInt2;
            if (optInt2 < 0 || optInt2 > aa.this.gi()) {
                this.ix = 30;
            }
            if (i == 2) {
                int optInt3 = jSONObject.optInt("top_margin", 40);
                this.l = optInt3;
                if (optInt3 < 0 || optInt3 > aa.this.dw()) {
                    this.l = 40;
                }
                int optInt4 = jSONObject.optInt("bottom_margin", 20);
                this.k = optInt4;
                if (optInt4 < 0 || optInt4 > aa.this.dw()) {
                    this.k = 20;
                    return;
                }
                return;
            }
            int optInt5 = jSONObject.optInt("top_margin", 150);
            this.l = optInt5;
            if (optInt5 < 0 || optInt5 > aa.this.dw()) {
                this.l = 150;
            }
            int optInt6 = jSONObject.optInt("bottom_margin", 40);
            this.k = optInt6;
            if (optInt6 < 0 || optInt6 > aa.this.dw()) {
                this.k = 40;
            }
        }

        public JSONObject eb() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("left_margin", 30);
                jSONObject.put("right_margin", 30);
                jSONObject.put("top_margin", 150);
                jSONObject.put("bottom_margin", 40);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        public int ix() {
            return this.ix;
        }

        public int k() {
            return this.k;
        }

        public int l() {
            return this.l;
        }

        public int st() {
            return this.st;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int dw() {
        return com.byazt.iv.tp.k(com.byazt.hv.jf.getContext(), com.byazt.iv.tp.eb(com.byazt.hv.jf.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int gi() {
        return com.byazt.iv.tp.k(com.byazt.hv.jf.getContext(), com.byazt.iv.tp.k(com.byazt.hv.jf.getContext()));
    }

    public st ax() {
        return this.ax;
    }

    public float c() {
        return this.jf;
    }

    public int dm() {
        return this.ek;
    }

    public float e() {
        return this.e;
    }

    public int eb() {
        return this.re;
    }

    public int ek() {
        return this.t;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public int i() {
        return this.p;
    }

    public int iy() {
        return this.iy;
    }

    public int jf() {
        return this.i;
    }

    public int k() {
        return this.eb;
    }

    public boolean l() {
        return this.l;
    }

    public int lg() {
        if (this.k == 4 && !com.byazt.hv.dm.iy().st(com.byazt.hv.jf.getContext())) {
            this.k = 0;
        } else if (this.k == 7 && !com.byazt.hv.dm.iy().ix(com.byazt.hv.jf.getContext())) {
            this.k = 0;
        }
        return this.k;
    }

    public String m() {
        return this.lg;
    }

    public int mi() {
        return this.dm;
    }

    public int p() {
        return this.x;
    }

    public int q() {
        return this.q;
    }

    public int re() {
        return this.mi;
    }

    public ix sl() {
        return this.v;
    }

    public ix t() {
        return this.sl;
    }

    public String v() {
        return this.m;
    }

    public int x() {
        return this.c;
    }

    public void ax(int i) {
        this.p = i;
    }

    public void dm(int i) {
        if (i <= 0 || i >= dw()) {
            this.t = 5;
        } else {
            this.t = i;
        }
    }

    public void e(int i) {
        this.c = i;
    }

    public void eb(int i) {
        this.dm = i;
    }

    public void ek(int i) {
        this.x = i;
    }

    public String ix() {
        if (this.k == 4 && !com.byazt.hv.dm.iy().st(com.byazt.hv.jf.getContext())) {
            this.ix = "点击跳转至详情页或第三方应用";
        } else if (this.k == 7 && !com.byazt.hv.dm.iy().ix(com.byazt.hv.jf.getContext())) {
            this.ix = "点击跳转至详情页或第三方应用";
        }
        return this.ix;
    }

    public void k(int i) {
        this.mi = i;
    }

    public void l(int i) {
        this.re = i;
    }

    public void m(int i) {
        this.f = i;
    }

    public void mi(int i) {
        this.k = i;
    }

    public void re(int i) {
        this.ek = i;
    }

    public void sl(int i) {
        this.g = i;
    }

    public int st() {
        return this.st;
    }

    public void t(int i) {
        this.i = i;
    }

    public void v(int i) {
        this.q = i;
    }

    public void l(String str) {
        if (TextUtils.isEmpty(str)) {
            int i = this.k;
            if (i == 7) {
                this.m = "扭动手机";
                return;
            } else if (i == 5) {
                this.m = "向上滑动";
                return;
            } else {
                if (i == 4) {
                    this.m = "摇一摇";
                    return;
                }
                return;
            }
        }
        this.m = str;
    }

    public void st(int i) {
        this.st = i;
    }

    public void st(String str) {
        if (TextUtils.isEmpty(str)) {
            this.l = true;
            int i = this.k;
            if (i == 3) {
                this.ix = "跳转至详情页或第三方应用";
                return;
            }
            if (i == 4) {
                this.ix = "前往详情页或第三方应用";
                return;
            } else if (i != 5 && i != 7) {
                this.ix = "点击跳转至详情页或第三方应用";
                return;
            } else {
                this.ix = "前往详情页或第三方应用";
                return;
            }
        }
        this.ix = str;
    }

    public void lg(int i) {
        this.iy = i;
    }

    public void ix(int i) {
        this.eb = i;
    }

    public void ix(String str) {
        try {
            Color.parseColor(str);
            this.lg = str;
        } catch (Throwable unused) {
            this.lg = "#008DEA";
        }
    }

    public void ix(JSONObject jSONObject) {
        this.sl = new ix(jSONObject, 20);
    }

    public void ix(float f) {
        this.jf = f;
    }

    public void st(JSONObject jSONObject) {
        this.v = new ix(jSONObject, 14);
    }

    public void st(JSONObject jSONObject, int i) {
        this.ax = new st(jSONObject, i);
    }

    public void st(float f) {
        this.e = f;
    }
}
