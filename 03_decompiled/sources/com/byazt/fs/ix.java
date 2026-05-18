package com.byazt.fs;

import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.yg.l;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 735, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends com.byazt.yg.st {
    public double ix;
    public String l;
    public final String k = "xgc_prop_volume";
    public volatile int eb = -2;
    public st st = new st(jf.getContext());

    public int eb() {
        return this.eb;
    }

    public void ix(double d) {
        int ix = this.st.ix();
        int st = this.st.st();
        int i = (int) d;
        if (d < ix) {
            ix = d <= ((double) st) ? st : i;
        }
        this.eb = ix;
        this.st.st(ix);
    }

    @Override // com.byazt.yg.st
    public JSONObject k() {
        return jf.ix().ca();
    }

    @Override // com.byazt.yg.st
    public boolean l() {
        int mi = mi();
        return mi >= 94 || mi <= 6;
    }

    public int mi() {
        int re = re();
        int ix = this.st.ix() - this.st.st();
        if (ix != 0) {
            return Math.round((re * 100.0f) / ix);
        }
        return -1;
    }

    public int re() {
        return (int) l.st().re();
    }

    public void st(double d) {
        this.ix = d;
    }

    public void st(String str) {
        this.l = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x001f, code lost:
    
        if (r5 >= 1.0d) goto L9;
     */
    @Override // com.byazt.yg.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean st(int r10) {
        /*
            r9 = this;
            org.json.JSONObject r0 = r9.k()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            r2 = 0
            r4 = 1
            if (r10 != r4) goto L22
            java.lang.String r10 = "value"
            double r5 = r0.optDouble(r10, r2)
            r7 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 > 0) goto L1b
        L19:
            r5 = r7
            goto L29
        L1b:
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 < 0) goto L29
            goto L19
        L22:
            r5 = 2
            if (r10 != r5) goto L4d
            double r5 = r9.st(r0)
        L29:
            int r10 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r10 == 0) goto L4d
            r2 = -4611686018427387904(0xc000000000000000, double:-2.0)
            int r10 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r10 != 0) goto L34
            goto L4d
        L34:
            com.byazt.fs.st r10 = r9.st
            int r10 = r10.ix()
            com.byazt.fs.st r0 = r9.st
            int r0 = r0.st()
            int r10 = r10 - r0
            double r0 = (double) r10
            double r0 = r0 * r5
            int r10 = r9.re()
            double r2 = (double) r10
            double r2 = r2 + r0
            r9.ix(r2)
            return r4
        L4d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.fs.ix.st(int):boolean");
    }

    @Override // com.byazt.yg.st
    public void ix(int i) {
        float re = l.st().re();
        if (re != -2.0f) {
            int ix = this.st.ix();
            int st = this.st.st();
            int i2 = (int) re;
            if (re < ix) {
                ix = re <= ((float) st) ? st : i2;
            }
            this.eb = ix;
            this.st.st(ix);
        }
    }

    private double st(JSONObject jSONObject) {
        double d;
        int i;
        double d2;
        int i2;
        if (jSONObject == null) {
            return -2.0d;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("applist");
        double optDouble = jSONObject.optDouble("content_factor", 0.0d);
        double optDouble2 = jSONObject.optDouble("duration_factor", 0.0d);
        double optDouble3 = jSONObject.optDouble("night_factor", 0.0d);
        double optDouble4 = jSONObject.optDouble("week_factor", 0.0d);
        double optDouble5 = jSONObject.optDouble("headset_factor", 0.0d);
        double optDouble6 = jSONObject.optDouble("factor", 0.0d);
        if (optJSONArray == null || TextUtils.isEmpty(this.l) || !optJSONArray.toString().contains(this.l)) {
            d = optDouble6;
            i = -1;
        } else {
            d = optDouble6;
            i = 1;
        }
        int i3 = this.ix >= 10.0d ? 1 : -1;
        int i4 = com.byazt.yg.ix.ix() ? 1 : -1;
        int i5 = com.byazt.yg.ix.st() ? 1 : -1;
        if (this.st.k()) {
            i2 = 1;
            d2 = optDouble5;
        } else {
            d2 = optDouble5;
            i2 = -1;
        }
        return com.byazt.yg.st.st(((i * optDouble) + (i3 * optDouble2) + (i4 * optDouble3) + (optDouble4 * i5) + (i2 * d2)) * d, jSONObject);
    }

    @Override // com.byazt.yg.st
    public boolean ix() {
        return l.st().k();
    }
}
