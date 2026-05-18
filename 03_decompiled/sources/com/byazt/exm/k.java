package com.byazt.exm;

import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.byazt.brl.dm;
import com.byazt.brl.st;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, AdEventType.AD_INIT_FAIL, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends st {
    public static final float ax;
    public static final float e;
    public static final float ek;
    public static final float iy;
    public int dm;
    public Path eb;
    public float f;
    public Paint k;
    public int l;
    public float lg;
    public int m;
    public int mi;
    public st.C0129st re;
    public boolean sl;
    public Path t;
    public int v;

    static {
        float radians = (float) Math.toRadians(30.0d);
        ax = radians;
        ek = (float) Math.tan(radians);
        e = (float) Math.cos(radians);
        iy = (float) Math.sin(radians);
    }

    public k(com.byazt.lr.l lVar, JSONObject jSONObject) {
        super(lVar, jSONObject);
        this.sl = true;
        Paint paint = new Paint();
        this.k = paint;
        paint.setAntiAlias(true);
        this.eb = new Path();
        this.lg = this.ix.jf();
        this.t = new Path();
    }

    private void l(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.ix.oj() > 0.0f) {
                int i = this.m;
                float f = ek;
                float oj = (i + (i * f)) * this.ix.oj();
                this.t.reset();
                this.t.moveTo(oj, 0.0f);
                int i2 = this.v;
                float f2 = oj - (i2 * f);
                this.t.lineTo(f2, i2);
                this.t.lineTo(f2 + this.l, this.v);
                this.t.lineTo(this.l + oj, 0.0f);
                this.t.close();
                float f3 = this.f;
                float f4 = e * f3;
                float f5 = f3 * iy;
                if (!this.sl || this.re == null) {
                    float f6 = oj + f4;
                    int i3 = this.dm;
                    linearGradient = new LinearGradient(oj, 0.0f, f6, f5, new int[]{i3, this.mi, i3}, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    linearGradient = new LinearGradient(oj, 0.0f, oj + f4, f5, this.re.ix, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.k.setShader(linearGradient);
                Path path = this.eb;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.t, this.k);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.exm.st
    public void ix() {
        this.l = (int) dm.st(this.ix.lg().getContext(), this.st.optInt("shineWidth", 30));
        String optString = this.st.optString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))");
        String str = TextUtils.isEmpty(optString) ? "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))" : optString;
        if (str.startsWith("linear")) {
            this.re = com.byazt.brl.st.ix(str);
        } else {
            int st = com.byazt.brl.st.st(str);
            this.mi = st;
            this.dm = com.byazt.brl.st.st(st, 32);
            this.sl = false;
        }
        this.f = e * this.l;
    }

    @Override // com.byazt.exm.st
    @SuppressLint({"DrawAllocation"})
    public void st(Canvas canvas) {
        l(canvas);
    }

    @Override // com.byazt.exm.st
    public void st(int i, int i2) {
        this.m = i;
        this.v = i2;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            Path path = this.eb;
            float f = this.lg;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.exm.st
    public void ix(Canvas canvas) {
        l(canvas);
    }

    @Override // com.byazt.exm.st
    public List<PropertyValuesHolder> l() {
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat(k(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ofFloat);
        return arrayList;
    }
}
