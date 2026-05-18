package com.byazt.qj;

import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import com.byazt.hv.jf;
import com.byazt.yg.l;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 11, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.yg.st {
    public Window st;
    public final String ix = "xgc_prop_bright";
    public final float l = 255.0f;
    public final int k = -1;

    public ix(Window window) {
        this.st = window;
        if (l.st().eb() == -2.0f) {
            l.st().st(eb() / 255.0f);
        }
    }

    public int eb() {
        return Settings.System.getInt(jf.getContext().getContentResolver(), "screen_brightness", 0);
    }

    @Override // com.byazt.yg.st
    public void ix(int i) {
        ix(-1.0d);
    }

    @Override // com.byazt.yg.st
    public JSONObject k() {
        return jf.ix().rh();
    }

    @Override // com.byazt.yg.st
    public boolean l() {
        if (this.st == null) {
            return true;
        }
        double eb = l.st().eb();
        return eb >= 0.95d || eb <= 0.05d;
    }

    public void st(double d) {
        ix(d);
    }

    private void ix(double d) {
        WindowManager.LayoutParams attributes = this.st.getAttributes();
        if (attributes != null) {
            if (d != -1.0d) {
                d = Math.max(0.0d, Math.min(d, 1.0d));
                if (d == 0.0d) {
                    d = -1.0d;
                }
            }
            attributes.screenBrightness = (float) d;
            this.st.setAttributes(attributes);
        }
    }

    public float st(Window window) {
        return window.getAttributes().screenBrightness;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        if (r5 <= (-1.0d)) goto L9;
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
            com.byazt.yg.l.st()
            r2 = 0
            r4 = 1
            if (r10 != r4) goto L25
            java.lang.String r10 = "value"
            double r5 = r0.optDouble(r10, r2)
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 < 0) goto L1e
        L1c:
            r5 = r7
            goto L37
        L1e:
            r7 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 > 0) goto L37
            goto L1c
        L25:
            r0 = 2
            if (r10 != r0) goto L56
            com.byazt.yg.l r10 = com.byazt.yg.l.st()
            double r5 = r10.ix()
            r7 = -4611686018427387904(0xc000000000000000, double:-2.0)
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 != 0) goto L37
            return r1
        L37:
            int r10 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r10 != 0) goto L3c
            return r1
        L3c:
            android.view.Window r10 = r9.st
            float r10 = r9.st(r10)
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 != 0) goto L55
            int r10 = r9.eb()
            float r10 = (float) r10
            r0 = 1132396544(0x437f0000, float:255.0)
            float r10 = r10 / r0
            double r0 = (double) r10
            double r0 = r0 + r5
            r9.st(r0)
        L55:
            return r4
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.qj.ix.st(int):boolean");
    }

    @Override // com.byazt.yg.st
    public boolean ix() {
        return l.st().l();
    }
}
