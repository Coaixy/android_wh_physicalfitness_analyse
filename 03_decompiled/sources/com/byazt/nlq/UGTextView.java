package com.byazt.nlq;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.TextView;
import com.byazt.gnl.k;
import com.byazt.iwb.dm;
import com.byazt.iwb.mi;
import com.byazt.pvb.eb;

@com.byazt.od.st(st = {0, 1, 15, 936})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UGTextView extends TextView implements eb, mi {
    public float eb;
    public float ix;
    public float k;
    public dm l;
    public float mi;
    public float re;
    public k st;

    public UGTextView(Context context) {
        super(context);
        this.k = -1.0f;
        this.re = 1.0f;
        this.mi = 0.0f;
        this.l = new dm(this);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        k kVar = this.st;
        if (kVar != null) {
            kVar.ix(canvas);
        }
    }

    public float getBorderRadius() {
        return this.l.st();
    }

    @Override // com.byazt.pvb.eb, com.byazt.iwb.mi
    public float getRipple() {
        return this.ix;
    }

    @Override // com.byazt.iwb.mi
    public float getRubIn() {
        return this.l.getRubIn();
    }

    @Override // com.byazt.iwb.mi
    public float getShine() {
        return this.l.getShine();
    }

    @Override // com.byazt.iwb.mi
    public float getStretch() {
        return this.l.getStretch();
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
            kVar.st(canvas, this);
            this.st.st(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(i, i2, i3, i4);
        }
        if (z && this.k > 0.0f) {
            st(((i3 - i) - getCompoundPaddingLeft()) - getCompoundPaddingRight(), ((i4 - i2) - getCompoundPaddingBottom()) - getCompoundPaddingTop());
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        k kVar = this.st;
        if (kVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] st = kVar.st(i, i2);
            super.onMeasure(st[0], st[1]);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        k kVar = this.st;
        if (kVar != null) {
            kVar.ix(i, i2, i3, i3);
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
        this.l.st(i);
    }

    public void setBorderRadius(float f) {
        dm dmVar = this.l;
        if (dmVar != null) {
            dmVar.st(f);
        }
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.re = f2;
        this.mi = f;
    }

    public void setMinTextSize(float f) {
        this.k = f;
    }

    public void setRipple(float f) {
        this.ix = f;
        dm dmVar = this.l;
        if (dmVar != null) {
            dmVar.ix(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        dm dmVar = this.l;
        if (dmVar != null) {
            dmVar.eb(f);
        }
    }

    public void setShine(float f) {
        dm dmVar = this.l;
        if (dmVar != null) {
            dmVar.l(f);
        }
    }

    public void setStretch(float f) {
        dm dmVar = this.l;
        if (dmVar != null) {
            dmVar.k(f);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        this.eb = getTextSize();
    }

    public void st(k kVar) {
        this.st = kVar;
    }

    private void st(int i, int i2) {
        CharSequence text = getText();
        if (text == null || text.length() == 0 || i2 <= 0 || i <= 0 || this.eb == 0.0f) {
            return;
        }
        TextPaint paint = getPaint();
        float f = this.eb;
        int st = st(text, paint, i, f);
        while (st > i2) {
            float f2 = this.k;
            if (f <= f2) {
                break;
            }
            f = Math.max(f - 1.0f, f2);
            st = st(text, paint, i, f);
        }
        setTextSize(0, f);
        setLineSpacing(this.mi, this.re);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.eb = getTextSize();
    }

    private int st(CharSequence charSequence, TextPaint textPaint, int i, float f) {
        TextPaint textPaint2 = new TextPaint(textPaint);
        textPaint2.setTextSize(f);
        return new StaticLayout(charSequence, textPaint2, i, Layout.Alignment.ALIGN_NORMAL, this.re, this.mi, true).getHeight();
    }
}
