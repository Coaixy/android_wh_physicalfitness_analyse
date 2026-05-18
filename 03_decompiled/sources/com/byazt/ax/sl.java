package com.byazt.ax;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl extends Drawable {
    public int dm;
    public LinearGradient eb;
    public int ix;
    public float[] k;
    public int[] l;
    public int lg;
    public RectF m;
    public int mi;
    public int re;
    public int st;
    public Paint v;

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 1132})
    public static class st {
        public int dm;
        public LinearGradient eb;
        public float[] k;
        public int[] l;
        public int lg;
        public int st = i.lg(jf.getContext(), "tt_ssxinmian8");
        public int ix = i.lg(jf.getContext(), "tt_ssxinxian3");
        public int re = 10;
        public int mi = 16;

        public st() {
            this.dm = 0;
            this.lg = 0;
            this.dm = 0;
            this.lg = 0;
        }

        public st eb(int i) {
            this.lg = i;
            return this;
        }

        public st ix(int i) {
            this.ix = i;
            return this;
        }

        public st k(int i) {
            this.dm = i;
            return this;
        }

        public st l(int i) {
            this.re = i;
            return this;
        }

        public st st(int i) {
            this.st = i;
            return this;
        }

        public st st(int[] iArr) {
            this.l = iArr;
            return this;
        }

        public sl st() {
            return new sl(this.st, this.l, this.k, this.ix, this.eb, this.re, this.mi, this.dm, this.lg);
        }
    }

    public sl(int i, int[] iArr, float[] fArr, int i2, LinearGradient linearGradient, int i3, int i4, int i5, int i6) {
        this.st = i;
        this.l = iArr;
        this.k = fArr;
        this.ix = i2;
        this.eb = linearGradient;
        this.re = i3;
        this.mi = i4;
        this.dm = i5;
        this.lg = i6;
    }

    private void st() {
        int[] iArr;
        Paint paint = new Paint();
        this.v = paint;
        paint.setAntiAlias(true);
        this.v.setShadowLayer(this.mi, this.dm, this.lg, this.ix);
        if (this.m == null || (iArr = this.l) == null || iArr.length <= 1) {
            this.v.setColor(this.st);
            return;
        }
        float[] fArr = this.k;
        boolean z = fArr != null && fArr.length > 0 && fArr.length == iArr.length;
        Paint paint2 = this.v;
        LinearGradient linearGradient = this.eb;
        if (linearGradient == null) {
            RectF rectF = this.m;
            linearGradient = new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, this.l, z ? this.k : null, Shader.TileMode.CLAMP);
        }
        paint2.setShader(linearGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.m == null) {
            Rect bounds = getBounds();
            int i = bounds.left;
            int i2 = this.mi;
            int i3 = this.dm;
            int i4 = bounds.top + i2;
            int i5 = this.lg;
            this.m = new RectF((i + i2) - i3, i4 - i5, (bounds.right - i2) - i3, (bounds.bottom - i2) - i5);
        }
        if (this.v == null) {
            st();
        }
        RectF rectF = this.m;
        int i6 = this.re;
        canvas.drawRoundRect(rectF, i6, i6, this.v);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.v;
        if (paint != null) {
            paint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.v;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
    }

    public static void st(View view, st stVar) {
        if (view == null || stVar == null) {
            return;
        }
        view.setLayerType(1, null);
        view.setBackground(stVar.st());
    }
}
