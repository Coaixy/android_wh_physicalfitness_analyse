package com.byazt.me;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.byazt.gnl.k;
import com.byazt.hd.ax;
import com.byazt.iwb.dm;
import com.byazt.iwb.mi;
import com.byazt.pvb.eb;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.makeramen.roundedimageview.RoundedImageView;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 1064, 1791})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RoundImageView extends ImageView implements eb, mi {
    public static final /* synthetic */ boolean ix = true;
    public final RectF ab;
    public boolean ax;
    public Paint c;
    public float dm;
    public float dw;
    public int e;
    public final float[] eb;
    public int ek;
    public Shader.TileMode f;
    public k g;
    public float gi;
    public boolean i;
    public ImageView.ScaleType iy;
    public dm jf;
    public float l;
    public ColorFilter lg;
    public boolean m;
    public ColorStateList mi;
    public float p;
    public Shader.TileMode q;
    public Canvas qj;
    public Drawable re;
    public boolean sl;
    public boolean t;
    public Drawable v;
    public Path x;
    public Bitmap z;
    public static final Shader.TileMode st = Shader.TileMode.CLAMP;
    public static final ImageView.ScaleType[] k = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    @com.byazt.od.st(st = {0, 1, 1064, 1567})
    /* renamed from: com.byazt.me.RoundImageView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            st = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                st[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                st[ImageView.ScaleType.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                st[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                st[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public RoundImageView(Context context) {
        super(context);
        this.eb = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.mi = ColorStateList.valueOf(-16777216);
        this.dm = 0.0f;
        this.lg = null;
        this.m = false;
        this.sl = false;
        this.t = false;
        this.ax = false;
        Shader.TileMode tileMode = st;
        this.f = tileMode;
        this.q = tileMode;
        this.i = false;
        this.p = 50.0f;
        this.ab = new RectF();
        this.jf = new dm(this);
    }

    private Drawable ix() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.e;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                ax.ix(RoundedImageView.TAG, "Unable to find resource: " + this.e, e);
                this.e = 0;
            }
        }
        return st.st(drawable);
    }

    private void k() {
        Drawable drawable = this.v;
        if (drawable == null || !this.m) {
            return;
        }
        Drawable mutate = drawable.mutate();
        this.v = mutate;
        if (this.sl) {
            mutate.setColorFilter(this.lg);
        }
    }

    private void l() {
        st(this.v, this.iy);
    }

    private Drawable st() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.ek;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                ax.ix(RoundedImageView.TAG, "Unable to find resource: " + this.ek, e);
                this.ek = 0;
            }
        }
        return st.st(drawable);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        k kVar = this.g;
        if (kVar != null) {
            kVar.ix(canvas);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.mi.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.mi;
    }

    public float getBorderRadius() {
        return this.jf.st();
    }

    public float getBorderWidth() {
        return this.dm;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float f = 0.0f;
        for (float f2 : this.eb) {
            f = Math.max(f2, f);
        }
        return f;
    }

    @Override // com.byazt.pvb.eb, com.byazt.iwb.mi
    public float getRipple() {
        return this.l;
    }

    @Override // com.byazt.iwb.mi
    public float getRubIn() {
        return this.jf.getRubIn();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.iy;
    }

    @Override // com.byazt.iwb.mi
    public float getShine() {
        return this.jf.getShine();
    }

    @Override // com.byazt.iwb.mi
    public float getStretch() {
        return this.jf.getStretch();
    }

    public Shader.TileMode getTileModeX() {
        return this.f;
    }

    public Shader.TileMode getTileModeY() {
        return this.q;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.g;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.g;
        if (kVar != null) {
            kVar.re();
        }
        Canvas canvas = this.qj;
        if (canvas != null) {
            canvas.setBitmap(null);
        }
        Bitmap bitmap = this.z;
        if (bitmap != null) {
            bitmap.recycle();
            this.qj = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (!this.i || (canvas2 = this.qj) == null || this.z == null) {
            super.onDraw(canvas);
        } else {
            super.onDraw(canvas2);
            this.qj.drawPath(this.x, this.c);
            canvas.drawBitmap(this.z, 0.0f, 0.0f, (Paint) null);
        }
        k kVar = this.g;
        if (kVar != null) {
            kVar.st(canvas, this);
            this.g.st(canvas);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k kVar = this.g;
        if (kVar != null) {
            kVar.st(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        k kVar = this.g;
        if (kVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] st2 = kVar.st(i, i2);
            super.onMeasure(st2[0], st2[1]);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        k kVar = this.g;
        if (kVar != null) {
            kVar.ix(i, i2, i3, i3);
        }
        if (i <= 0 || i2 <= 0 || !this.i) {
            return;
        }
        this.z = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.qj = new Canvas(this.z);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        if (!this.i) {
            return super.onTouchEvent(motionEvent);
        }
        this.g.eb();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.x.moveTo(x, y);
            this.dw = x;
            this.gi = y;
            HashMap hashMap = new HashMap();
            hashMap.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, 1);
            this.g.st("eraseState", hashMap);
        } else if (action == 1) {
            this.x.computeBounds(this.ab, true);
            try {
                i = (int) (((this.ab.width() * this.ab.height()) / (getWidth() * getHeight())) * 100.0f);
            } catch (Exception unused) {
                i = 0;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, 2);
            hashMap2.put("percent", Integer.valueOf(i));
            this.g.st("eraseState", hashMap2);
        } else if (action == 2 && x > 0.0f && x < getWidth() && y > 0.0f && y < getHeight()) {
            float f = this.dw;
            float f2 = this.gi;
            this.x.quadTo(f, f2, (f + x) / 2.0f, (f2 + y) / 2.0f);
            this.dw = x;
            this.gi = y;
        }
        postInvalidate();
        return true;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        k kVar = this.g;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.re = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.re = drawable;
        st(true);
        super.setBackgroundDrawable(this.re);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (this.e != i) {
            this.e = i;
            Drawable ix2 = ix();
            this.re = ix2;
            setBackgroundDrawable(ix2);
        }
    }

    public void setBorderColor(int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public void setBorderRadius(float f) {
        dm dmVar = this.jf;
        if (dmVar != null) {
            dmVar.st(f);
        }
    }

    public void setBorderWidth(int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.lg != colorFilter) {
            this.lg = colorFilter;
            this.sl = true;
            this.m = true;
            k();
            invalidate();
        }
    }

    public void setCornerRadius(float f) {
        st(f, f, f, f);
    }

    public void setCornerRadiusDimen(int i) {
        float dimension = getResources().getDimension(i);
        st(dimension, dimension, dimension, dimension);
    }

    public void setEraseEnabled(boolean z) {
        if (z) {
            this.x = new Path();
            Paint paint = new Paint();
            this.c = paint;
            paint.setAntiAlias(true);
            this.c.setDither(true);
            this.c.setStyle(Paint.Style.STROKE);
            this.c.setStrokeWidth(this.p * 2.0f);
            this.c.setStrokeCap(Paint.Cap.ROUND);
            this.c.setStrokeJoin(Paint.Join.ROUND);
            this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            this.c.setColor(0);
            this.i = true;
        } else {
            this.i = false;
        }
        postInvalidate();
    }

    public void setEraseRadius(float f) {
        this.p = f;
        Paint paint = this.c;
        if (paint != null) {
            paint.setStrokeWidth(f * 2.0f);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.ek = 0;
        this.v = st.st(bitmap);
        l();
        super.setImageDrawable(this.v);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.ek = 0;
        this.v = st.st(drawable);
        l();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (this.ek != i) {
            this.ek = i;
            this.v = st();
            l();
            super.setImageDrawable(this.v);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z) {
        this.t = z;
        l();
        st(false);
        invalidate();
    }

    public void setRipple(float f) {
        this.l = f;
        dm dmVar = this.jf;
        if (dmVar != null) {
            dmVar.ix(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        dm dmVar = this.jf;
        if (dmVar != null) {
            dmVar.eb(f);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!ix && scaleType == null) {
            throw new AssertionError();
        }
        if (this.iy != scaleType) {
            this.iy = scaleType;
            int i = AnonymousClass1.st[scaleType.ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                super.setScaleType(scaleType);
            } else {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            l();
            st(false);
            invalidate();
        }
    }

    public void setShine(float f) {
        dm dmVar = this.jf;
        if (dmVar != null) {
            dmVar.l(f);
        }
    }

    public void setStretch(float f) {
        dm dmVar = this.jf;
        if (dmVar != null) {
            dmVar.k(f);
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.f == tileMode) {
            return;
        }
        this.f = tileMode;
        l();
        st(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.q == tileMode) {
            return;
        }
        this.q = tileMode;
        l();
        st(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.mi.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.mi = colorStateList;
        l();
        st(false);
        if (this.dm > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f) {
        if (this.dm == f) {
            return;
        }
        this.dm = f;
        l();
        st(false);
        invalidate();
    }

    private void st(boolean z) {
        if (this.ax) {
            if (z) {
                this.re = st.st(this.re);
            }
            st(this.re, ImageView.ScaleType.FIT_XY);
        }
    }

    private void st(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof st) {
            st stVar = (st) drawable;
            stVar.st(scaleType).st(this.dm).st(this.mi).st(this.t).st(this.f).ix(this.q);
            float[] fArr = this.eb;
            if (fArr != null) {
                stVar.st(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            k();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                st(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    public void st(float f, float f2, float f3, float f4) {
        float[] fArr = this.eb;
        if (fArr[0] == f && fArr[1] == f2 && fArr[2] == f4 && fArr[3] == f3) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f2;
        fArr[3] = f3;
        fArr[2] = f4;
        l();
        st(false);
        invalidate();
    }

    public void st(k kVar) {
        this.g = kVar;
    }
}
