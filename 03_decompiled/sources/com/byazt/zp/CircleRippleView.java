package com.byazt.zp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1551})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class CircleRippleView extends View {
    public int ax;
    public List<Integer> dm;
    public float eb;
    public int ix;
    public int k;
    public float l;
    public List<Integer> lg;
    public Paint m;
    public boolean mi;
    public int re;
    public float sl;
    public int st;
    public float t;
    public Paint v;

    public CircleRippleView(Context context) {
        this(context, null);
    }

    private void l() {
        Paint paint = new Paint();
        this.m = paint;
        paint.setAntiAlias(true);
        this.m.setStrokeWidth(this.ax);
        this.dm.add(255);
        this.lg.add(0);
        Paint paint2 = new Paint();
        this.v = paint2;
        paint2.setAntiAlias(true);
        this.v.setColor(Color.parseColor("#0FFFFFFF"));
        this.v.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    public void ix() {
        this.mi = false;
        this.lg.clear();
        this.dm.clear();
        this.dm.add(255);
        this.lg.add(0);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.m.setShader(new LinearGradient(this.sl, 0.0f, this.t, getMeasuredHeight(), -1, ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP));
        int i = 0;
        while (true) {
            if (i >= this.dm.size()) {
                break;
            }
            Integer num = this.dm.get(i);
            this.m.setAlpha(num.intValue());
            Integer num2 = this.lg.get(i);
            if (this.l + num2.intValue() < this.eb) {
                canvas.drawCircle(this.sl, this.t, this.l + num2.intValue(), this.m);
            }
            if (num.intValue() > 0 && num2.intValue() < this.eb) {
                this.dm.set(i, Integer.valueOf(num.intValue() - this.re > 0 ? num.intValue() - (this.re * 3) : 1));
                this.lg.set(i, Integer.valueOf(num2.intValue() + this.re));
            }
            i++;
        }
        List<Integer> list = this.lg;
        if (list.get(list.size() - 1).intValue() >= this.eb / this.k) {
            this.dm.add(255);
            this.lg.add(0);
        }
        if (this.lg.size() >= 3) {
            this.lg.remove(0);
            this.dm.remove(0);
        }
        this.m.setAlpha(255);
        this.m.setColor(this.ix);
        canvas.drawCircle(this.sl, this.t, this.l, this.v);
        if (this.mi) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i / 2.0f;
        this.sl = f;
        this.t = i2 / 2.0f;
        float f2 = f - (this.ax / 2.0f);
        this.eb = f2;
        this.l = f2 / 4.0f;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            invalidate();
        }
    }

    public void setColor(int i) {
        this.st = i;
    }

    public void setCoreColor(int i) {
        this.ix = i;
    }

    public void setCoreRadius(int i) {
        this.l = i;
    }

    public void setDiffuseSpeed(int i) {
        this.re = i;
    }

    public void setDiffuseWidth(int i) {
        this.k = i;
    }

    public void setMaxWidth(int i) {
        this.eb = i;
    }

    public void st() {
        this.mi = true;
        invalidate();
    }

    public CircleRippleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CircleRippleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.st = -1;
        this.ix = SupportMenu.CATEGORY_MASK;
        this.l = 18.0f;
        this.k = 3;
        this.eb = 50.0f;
        this.re = 2;
        this.mi = false;
        this.dm = new ArrayList();
        this.lg = new ArrayList();
        this.ax = 24;
        l();
    }
}
