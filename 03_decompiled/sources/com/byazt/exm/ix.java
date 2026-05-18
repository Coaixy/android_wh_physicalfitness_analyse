package com.byazt.exm;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, AdEventType.AD_INIT_FAIL, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends st {
    public int eb;
    public int k;
    public int l;
    public Paint re;

    public ix(com.byazt.lr.l lVar, JSONObject jSONObject) {
        super(lVar, jSONObject);
        Paint paint = new Paint();
        this.re = paint;
        paint.setAntiAlias(true);
    }

    private void l(Canvas canvas) {
        try {
            if (this.ix.rt() > 0.0f) {
                this.re.setColor(this.l);
                this.re.setAlpha((int) ((1.0f - this.ix.rt()) * 255.0f));
                ((ViewGroup) this.ix.lg().getParent()).setClipChildren(true);
                canvas.drawCircle(this.k, this.eb, Math.min(r0, r2) * 2 * this.ix.rt(), this.re);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.byazt.exm.st
    public void ix() {
        this.l = com.byazt.brl.st.st(this.st.optString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR), -1);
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
        this.k = i / 2;
        this.eb = i2 / 2;
    }

    @Override // com.byazt.exm.st
    public List<PropertyValuesHolder> l() {
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat(k(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ofFloat);
        return arrayList;
    }
}
