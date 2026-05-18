package com.byazt.exm;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, AdEventType.AD_INIT_FAIL, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends st {
    public boolean dm;
    public Paint eb;
    public float k;
    public float l;
    public boolean lg;
    public Path m;
    public String mi;
    public float re;
    public Path sl;
    public PorterDuffXfermode t;
    public Path v;

    public eb(com.byazt.lr.l lVar, JSONObject jSONObject) {
        super(lVar, jSONObject);
        this.dm = true;
        this.lg = true;
        Paint paint = new Paint();
        this.eb = paint;
        paint.setAntiAlias(true);
        this.ix.lg().setLayerType(2, null);
        this.t = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.m = new Path();
        this.v = new Path();
        this.sl = new Path();
        this.eb.setXfermode(this.t);
    }

    private void l(Canvas canvas) {
        int jz;
        int jz2;
        if (this.ix.jz() <= 0.0f) {
            this.eb.setXfermode(this.t);
            canvas.drawRect(0.0f, 0.0f, this.l, this.k, this.eb);
            return;
        }
        jz = (int) (this.l * this.ix.jz());
        jz2 = (int) (this.k * this.ix.jz());
        this.eb.setXfermode(this.t);
        String str = this.mi;
        str.hashCode();
        switch (str) {
            case "bottom":
                canvas.drawRect(0.0f, jz2, this.l, this.k, this.eb);
                break;
            case "center":
                this.m.reset();
                this.v.reset();
                this.sl.reset();
                Path.Direction direction = Path.Direction.CW;
                this.m.addCircle(this.l / 2.0f, this.k / 2.0f, jz, direction);
                Path path = this.v;
                float f = this.l;
                path.addRect(f / 2.0f, 0.0f, f, this.k, direction);
                Path path2 = this.v;
                Path path3 = this.m;
                Path.Op op = Path.Op.DIFFERENCE;
                path2.op(path3, op);
                this.sl.addRect(0.0f, 0.0f, this.l / 2.0f, this.k, direction);
                this.sl.op(this.m, op);
                canvas.drawPath(this.v, this.eb);
                canvas.drawPath(this.sl, this.eb);
                break;
            case "top":
                canvas.drawRect(0.0f, 0.0f, this.l, this.k - jz2, this.eb);
                break;
            case "left":
                canvas.drawRect(0.0f, 0.0f, this.l - jz, this.k, this.eb);
                break;
            case "right":
                canvas.drawRect(jz, 0.0f, this.l, this.k, this.eb);
                break;
        }
    }

    @Override // com.byazt.exm.st
    public void ix() {
        this.re = (float) this.st.optDouble("start", 0.0d);
        this.mi = this.st.optString(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "center");
    }

    @Override // com.byazt.exm.st
    public void st(Canvas canvas) {
        l(canvas);
    }

    @Override // com.byazt.exm.st
    public void st(int i, int i2) {
        if (i > 0 && this.dm) {
            this.l = i;
            this.dm = false;
        }
        if (i2 <= 0 || !this.lg) {
            return;
        }
        this.k = i2;
        this.lg = false;
    }

    @Override // com.byazt.exm.st
    public void ix(Canvas canvas) {
        l(canvas);
    }

    @Override // com.byazt.exm.st
    public List<PropertyValuesHolder> l() {
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat(k(), this.re, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ofFloat);
        return arrayList;
    }
}
