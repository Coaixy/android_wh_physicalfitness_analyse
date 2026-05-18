package com.byazt.nlq;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Html;
import android.widget.TextView;
import com.byazt.gnl.k;
import com.byazt.iwb.dm;
import com.byazt.iwb.mi;

@com.byazt.od.st(st = {0, 1, 15, 1741})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RichTextView extends TextView implements mi {
    public dm ix;
    public k st;

    public RichTextView(Context context) {
        super(context);
        this.ix = new dm(this);
    }

    public float getBorderRadius() {
        return this.ix.st();
    }

    @Override // com.byazt.iwb.mi
    public float getRipple() {
        return this.ix.getRipple();
    }

    @Override // com.byazt.iwb.mi
    public float getRubIn() {
        return this.ix.getRubIn();
    }

    @Override // com.byazt.iwb.mi
    public float getShine() {
        return this.ix.getShine();
    }

    @Override // com.byazt.iwb.mi
    public float getStretch() {
        return this.ix.getStretch();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.re();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        k kVar = this.st;
        if (kVar != null) {
            int[] st = kVar.st(i, i2);
            super.onMeasure(st[0], st[1]);
        } else {
            super.onMeasure(i, i2);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        k kVar = this.st;
        if (kVar != null) {
            kVar.ix(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.ix.st(i);
    }

    public void setBorderRadius(float f) {
        dm dmVar = this.ix;
        if (dmVar != null) {
            dmVar.st(f);
        }
    }

    public void setRichText(String str) {
        setText(Html.fromHtml(str, 0));
    }

    public void setRipple(float f) {
        dm dmVar = this.ix;
        if (dmVar != null) {
            dmVar.ix(f);
        }
    }

    public void setRubIn(float f) {
        dm dmVar = this.ix;
        if (dmVar != null) {
            dmVar.eb(f);
        }
    }

    public void setShine(float f) {
        dm dmVar = this.ix;
        if (dmVar != null) {
            dmVar.l(f);
        }
    }

    public void setStretch(float f) {
        dm dmVar = this.ix;
        if (dmVar != null) {
            dmVar.k(f);
        }
    }

    public void st(k kVar) {
        this.st = kVar;
    }
}
