package com.byazt.exm;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import com.byazt.hd.ax;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, AdEventType.AD_INIT_FAIL, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends st {
    public Paint dm;
    public float eb;
    public float k;
    public String l;
    public PorterDuffXfermode lg;
    public LinearGradient m;
    public Paint mi;
    public View re;
    public Matrix v;

    public l(com.byazt.lr.l lVar, JSONObject jSONObject) {
        super(lVar, jSONObject);
        this.re = this.ix.lg();
        Paint paint = new Paint();
        this.mi = paint;
        paint.setAntiAlias(true);
        this.re.setLayerType(2, null);
        this.lg = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.dm = new Paint();
        this.v = new Matrix();
    }

    private void l(Canvas canvas) {
        char c;
        try {
            if (this.ix.b() <= 0.0f) {
                this.mi.setXfermode(this.lg);
                canvas.drawRect(0.0f, 0.0f, this.k, this.eb, this.mi);
                return;
            }
            int b = (int) (this.k * this.ix.b());
            int b2 = (int) (this.eb * this.ix.b());
            this.mi.setXfermode(this.lg);
            String str = this.l;
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals("bottom")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 115029:
                    if (str.equals(Constant.MAP_KEY_TOP)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3317767:
                    if (str.equals(TtmlNode.LEFT)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                float f = b;
                canvas.drawRect(f, 0.0f, this.k, this.eb, this.mi);
                this.v.setTranslate(f, this.eb);
                this.m.setLocalMatrix(this.v);
                this.dm.setShader(this.m);
                if (this.ix.b() <= 1.0f && this.ix.b() > 0.9f) {
                    this.dm.setAlpha((int) (255.0f - (this.ix.b() * 255.0f)));
                }
                canvas.drawRect(0.0f, 0.0f, f, this.eb, this.dm);
                return;
            }
            if (c == 1) {
                float f2 = b;
                canvas.drawRect(0.0f, 0.0f, this.k - f2, this.eb, this.mi);
                this.v.setTranslate(this.k - f2, 0.0f);
                this.m.setLocalMatrix(this.v);
                this.dm.setShader(this.m);
                if (this.ix.b() <= 1.0f && this.ix.b() > 0.9f) {
                    this.dm.setAlpha((int) (255.0f - (this.ix.b() * 255.0f)));
                }
                float f3 = this.k;
                canvas.drawRect(f3, this.eb, f3 - f2, 0.0f, this.dm);
                return;
            }
            if (c == 2) {
                float f4 = b2;
                canvas.drawRect(0.0f, f4, this.k, this.eb, this.mi);
                this.v.setTranslate(0.0f, f4);
                this.m.setLocalMatrix(this.v);
                this.dm.setShader(this.m);
                if (this.ix.b() <= 1.0f && this.ix.b() > 0.9f) {
                    this.dm.setAlpha((int) (255.0f - (this.ix.b() * 255.0f)));
                }
                canvas.drawRect(0.0f, 0.0f, this.k, f4, this.dm);
                return;
            }
            if (c != 3) {
                return;
            }
            float f5 = b2;
            canvas.drawRect(0.0f, 0.0f, this.k, this.eb - f5, this.mi);
            this.v.setTranslate(0.0f, this.eb - f5);
            this.m.setLocalMatrix(this.v);
            this.dm.setShader(this.m);
            if (this.ix.b() <= 1.0f && this.ix.b() > 0.9f) {
                this.dm.setAlpha((int) (255.0f - (this.ix.b() * 255.0f)));
            }
            float f6 = this.k;
            float f7 = this.eb;
            canvas.drawRect(f6, f7, 0.0f, f7 - f5, this.dm);
        } catch (Throwable th) {
            ax.k("BaseEffectWrapper", th.getMessage());
        }
    }

    @Override // com.byazt.exm.st
    public void ix() {
        this.l = this.st.optString(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, TtmlNode.LEFT);
    }

    @Override // com.byazt.exm.st
    public void st(Canvas canvas) {
        l(canvas);
    }

    @Override // com.byazt.exm.st
    public void ix(Canvas canvas) {
        l(canvas);
    }

    @Override // com.byazt.exm.st
    public void st(int i, int i2) {
        this.k = i;
        this.eb = i2;
        String str = this.l;
        str.hashCode();
        switch (str) {
            case "bottom":
                this.m = new LinearGradient(0.0f, -this.eb, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "top":
                this.m = new LinearGradient(0.0f, this.eb, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "left":
                this.m = new LinearGradient(this.k, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "right":
                this.m = new LinearGradient(-this.k, 0.0f, 0.0f, this.eb, 0, -1, Shader.TileMode.CLAMP);
                break;
        }
    }

    @Override // com.byazt.exm.st
    public List<PropertyValuesHolder> l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", 0.0f, 1.0f));
        arrayList.add(PropertyValuesHolder.ofFloat(com.byazt.iwb.eb.ALPHA.ix(), 0.0f, 1.0f));
        return arrayList;
    }
}
