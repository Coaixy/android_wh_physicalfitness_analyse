package com.byazt.me;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.widget.ImageView;
import com.byazt.hd.ax;
import com.makeramen.roundedimageview.RoundedDrawable;
import defpackage.oO00o000;
import java.util.HashSet;

@com.byazt.od.st(st = {0, 1, 1064, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends Drawable {
    public boolean ax;
    public final RectF dm;
    public final boolean[] e;
    public final Paint eb;
    public float ek;
    public float f;
    public ImageView.ScaleType g;
    public boolean iy;
    public final Bitmap k;
    public final RectF l;
    public final Paint lg;
    public final Matrix m;
    public final int mi;
    public ColorStateList q;
    public final int re;
    public Shader.TileMode sl;
    public Shader.TileMode t;
    public final RectF v;
    public final RectF st = new RectF();
    public final RectF ix = new RectF();

    @com.byazt.od.st(st = {0, 1, 1064, 146})
    /* renamed from: com.byazt.me.st$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            st = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                st[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                st[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                st[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                st[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public st(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.l = rectF;
        this.dm = new RectF();
        this.m = new Matrix();
        this.v = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.sl = tileMode;
        this.t = tileMode;
        this.ax = true;
        this.ek = 0.0f;
        this.e = new boolean[]{true, true, true, true};
        this.iy = false;
        this.f = 0.0f;
        this.q = ColorStateList.valueOf(-16777216);
        this.g = ImageView.ScaleType.FIT_CENTER;
        this.k = bitmap;
        int width = bitmap.getWidth();
        this.re = width;
        int height = bitmap.getHeight();
        this.mi = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.eb = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.lg = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.q.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.f);
    }

    public static Bitmap ix(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Throwable th) {
            ax.st(th);
            ax.ix(RoundedDrawable.TAG, "Failed to create bitmap from drawable!");
            return null;
        }
    }

    public static st st(Bitmap bitmap) {
        if (bitmap != null) {
            return new st(bitmap);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.ax) {
            BitmapShader bitmapShader = new BitmapShader(this.k, this.sl, this.t);
            Shader.TileMode tileMode = this.sl;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.t == tileMode2) {
                bitmapShader.setLocalMatrix(this.m);
            }
            this.eb.setShader(bitmapShader);
            this.ax = false;
        }
        if (this.iy) {
            if (this.f <= 0.0f) {
                canvas.drawOval(this.ix, this.eb);
                return;
            } else {
                canvas.drawOval(this.ix, this.eb);
                canvas.drawOval(this.dm, this.lg);
                return;
            }
        }
        if (!st(this.e)) {
            canvas.drawRect(this.ix, this.eb);
            if (this.f > 0.0f) {
                canvas.drawRect(this.dm, this.lg);
                return;
            }
            return;
        }
        float f = this.ek;
        if (this.f <= 0.0f) {
            canvas.drawRoundRect(this.ix, f, f, this.eb);
            st(canvas);
        } else {
            canvas.drawRoundRect(this.ix, f, f, this.eb);
            canvas.drawRoundRect(this.dm, f, f, this.lg);
            st(canvas);
            ix(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.eb.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.eb.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mi;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.re;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.q.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.st.set(rect);
        st();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState = this.q.getColorForState(iArr, 0);
        if (this.lg.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.lg.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.eb.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.eb.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.eb.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.eb.setFilterBitmap(z);
        invalidateSelf();
    }

    public static Drawable st(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof st) {
                return drawable;
            }
            if (Build.VERSION.SDK_INT >= 28 && oO00o000.OooO00o(drawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), st(layerDrawable.getDrawable(i)));
                }
                return layerDrawable;
            }
        }
        Bitmap ix = ix(drawable);
        return ix != null ? new st(ix) : drawable;
    }

    private void ix(Canvas canvas) {
        float f;
        if (ix(this.e) || this.ek == 0.0f) {
            return;
        }
        RectF rectF = this.ix;
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width() + f2;
        float height = f3 + this.ix.height();
        float f4 = this.ek;
        float f5 = this.f / 2.0f;
        if (!this.e[0]) {
            canvas.drawLine(f2 - f5, f3, f2 + f4, f3, this.lg);
            canvas.drawLine(f2, f3 - f5, f2, f3 + f4, this.lg);
        }
        if (!this.e[1]) {
            canvas.drawLine((width - f4) - f5, f3, width, f3, this.lg);
            canvas.drawLine(width, f3 - f5, width, f3 + f4, this.lg);
        }
        if (this.e[2]) {
            f = f4;
        } else {
            f = f4;
            canvas.drawLine((width - f4) - f5, height, width + f5, height, this.lg);
            canvas.drawLine(width, height - f, width, height, this.lg);
        }
        if (this.e[3]) {
            return;
        }
        canvas.drawLine(f2 - f5, height, f2 + f, height, this.lg);
        canvas.drawLine(f2, height - f, f2, height, this.lg);
    }

    private void st() {
        float width;
        float height;
        int i = AnonymousClass1.st[this.g.ordinal()];
        if (i == 1) {
            this.dm.set(this.st);
            RectF rectF = this.dm;
            float f = this.f;
            rectF.inset(f / 2.0f, f / 2.0f);
            this.m.reset();
            this.m.setTranslate((int) (((this.dm.width() - this.re) * 0.5f) + 0.5f), (int) (((this.dm.height() - this.mi) * 0.5f) + 0.5f));
        } else if (i == 2) {
            this.dm.set(this.st);
            RectF rectF2 = this.dm;
            float f2 = this.f;
            rectF2.inset(f2 / 2.0f, f2 / 2.0f);
            this.m.reset();
            float f3 = 0.0f;
            if (this.re * this.dm.height() > this.dm.width() * this.mi) {
                width = this.dm.height() / this.mi;
                height = 0.0f;
                f3 = (this.dm.width() - (this.re * width)) * 0.5f;
            } else {
                width = this.dm.width() / this.re;
                height = (this.dm.height() - (this.mi * width)) * 0.5f;
            }
            this.m.setScale(width, width);
            Matrix matrix = this.m;
            float f4 = this.f;
            matrix.postTranslate(((int) (f3 + 0.5f)) + (f4 / 2.0f), ((int) (height + 0.5f)) + (f4 / 2.0f));
        } else if (i == 3) {
            this.m.reset();
            float min = (((float) this.re) > this.st.width() || ((float) this.mi) > this.st.height()) ? Math.min(this.st.width() / this.re, this.st.height() / this.mi) : 1.0f;
            float width2 = (int) (((this.st.width() - (this.re * min)) * 0.5f) + 0.5f);
            float height2 = (int) (((this.st.height() - (this.mi * min)) * 0.5f) + 0.5f);
            this.m.setScale(min, min);
            this.m.postTranslate(width2, height2);
            this.dm.set(this.l);
            this.m.mapRect(this.dm);
            RectF rectF3 = this.dm;
            float f5 = this.f;
            rectF3.inset(f5 / 2.0f, f5 / 2.0f);
            this.m.setRectToRect(this.l, this.dm, Matrix.ScaleToFit.FILL);
        } else if (i == 5) {
            this.dm.set(this.l);
            this.m.setRectToRect(this.l, this.st, Matrix.ScaleToFit.END);
            this.m.mapRect(this.dm);
            RectF rectF4 = this.dm;
            float f6 = this.f;
            rectF4.inset(f6 / 2.0f, f6 / 2.0f);
            this.m.setRectToRect(this.l, this.dm, Matrix.ScaleToFit.FILL);
        } else if (i == 6) {
            this.dm.set(this.l);
            this.m.setRectToRect(this.l, this.st, Matrix.ScaleToFit.START);
            this.m.mapRect(this.dm);
            RectF rectF5 = this.dm;
            float f7 = this.f;
            rectF5.inset(f7 / 2.0f, f7 / 2.0f);
            this.m.setRectToRect(this.l, this.dm, Matrix.ScaleToFit.FILL);
        } else if (i != 7) {
            this.dm.set(this.l);
            this.m.setRectToRect(this.l, this.st, Matrix.ScaleToFit.CENTER);
            this.m.mapRect(this.dm);
            RectF rectF6 = this.dm;
            float f8 = this.f;
            rectF6.inset(f8 / 2.0f, f8 / 2.0f);
            this.m.setRectToRect(this.l, this.dm, Matrix.ScaleToFit.FILL);
        } else {
            this.dm.set(this.st);
            RectF rectF7 = this.dm;
            float f9 = this.f;
            rectF7.inset(f9 / 2.0f, f9 / 2.0f);
            this.m.reset();
            this.m.setRectToRect(this.l, this.dm, Matrix.ScaleToFit.FILL);
        }
        this.ix.set(this.dm);
        this.ax = true;
    }

    public st ix(Shader.TileMode tileMode) {
        if (this.t != tileMode) {
            this.t = tileMode;
            this.ax = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean ix(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return false;
            }
        }
        return true;
    }

    private void st(Canvas canvas) {
        if (ix(this.e) || this.ek == 0.0f) {
            return;
        }
        RectF rectF = this.ix;
        float f = rectF.left;
        float f2 = rectF.top;
        float width = rectF.width() + f;
        float height = this.ix.height() + f2;
        float f3 = this.ek;
        if (!this.e[0]) {
            this.v.set(f, f2, f + f3, f2 + f3);
            canvas.drawRect(this.v, this.eb);
        }
        if (!this.e[1]) {
            this.v.set(width - f3, f2, width, f3);
            canvas.drawRect(this.v, this.eb);
        }
        if (!this.e[2]) {
            this.v.set(width - f3, height - f3, width, height);
            canvas.drawRect(this.v, this.eb);
        }
        if (this.e[3]) {
            return;
        }
        this.v.set(f, height - f3, f3 + f, height);
        canvas.drawRect(this.v, this.eb);
    }

    public st st(float f, float f2, float f3, float f4) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f));
        hashSet.add(Float.valueOf(f2));
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (!hashSet.isEmpty()) {
                float floatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (!Float.isInfinite(floatValue) && !Float.isNaN(floatValue) && floatValue >= 0.0f) {
                    this.ek = floatValue;
                } else {
                    throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(floatValue)));
                }
            } else {
                this.ek = 0.0f;
            }
            boolean[] zArr = this.e;
            zArr[0] = f > 0.0f;
            zArr[1] = f2 > 0.0f;
            zArr[2] = f3 > 0.0f;
            zArr[3] = f4 > 0.0f;
            return this;
        }
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public st st(float f) {
        this.f = f;
        this.lg.setStrokeWidth(f);
        return this;
    }

    public st st(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.q = colorStateList;
        this.lg.setColor(colorStateList.getColorForState(getState(), -16777216));
        return this;
    }

    public st st(boolean z) {
        this.iy = z;
        return this;
    }

    public st st(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.g != scaleType) {
            this.g = scaleType;
            st();
        }
        return this;
    }

    public st st(Shader.TileMode tileMode) {
        if (this.sl != tileMode) {
            this.sl = tileMode;
            this.ax = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean st(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }
}
