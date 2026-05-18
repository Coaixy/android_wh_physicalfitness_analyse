package com.huawei.openalliance.ad.views;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.ads.fh;
import com.huawei.hms.ads.uiengine.common.IProgressButton;
import com.huawei.openalliance.ad.download.app.AppStatus;
import com.huawei.openalliance.ad.utils.bg;
import com.huawei.openalliance.ad.utils.z;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ProgressButton extends View implements View.OnClickListener, IProgressButton {
    private long A;
    String B;
    int C;
    protected Rect Code;
    protected final byte[] D;
    private Paint E;
    protected Drawable F;
    private boolean G;
    private IProgressButton.ProgressButtonResetListener H;
    protected CharSequence I;
    protected int L;
    int S;
    protected Paint V;

    /* renamed from: a, reason: collision with root package name */
    protected int f5829a;
    protected int b;
    protected int c;
    protected boolean d;
    protected boolean e;
    protected int f;
    private String n;
    private int o;
    private boolean p;
    private boolean q;
    private int r;
    private int s;
    private int t;
    private int u;
    private float v;
    private Float w;
    private int x;
    private int y;
    private Drawable z;

    public ProgressButton(Context context) {
        this(context, null);
        V();
    }

    private void B() {
        synchronized (this.D) {
            try {
                int[] drawableState = getDrawableState();
                Drawable drawable = this.F;
                if (drawable != null && drawable.isStateful()) {
                    this.F.setState(drawableState);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private float Code(CharSequence charSequence, float f) {
        fh.Code(this.n, "startSize:%s", Float.valueOf(f));
        int paddingSize = getPaddingSize();
        int buttonSize = getButtonSize();
        int Code = z.Code(getContext(), f);
        while (Code > 9 && !Code(charSequence, Code, paddingSize, buttonSize)) {
            Code--;
        }
        float Z = z.Z(getContext(), Code);
        fh.Code(this.n, "resultSize:%s", Float.valueOf(Z));
        return Z;
    }

    private void I() {
        if (this.d) {
            int i = this.t;
            if (i <= 0) {
                i = getMeasuredHeight();
            }
            if (i <= 0) {
                return;
            }
            boolean z = i < this.L;
            this.f5829a = z.V(getContext(), z ? 24 : 36);
            this.b = z.V(getContext(), z ? 8 : 16);
            this.c = (i / 2) + (z.V(getContext(), 12) / 2) + z.V(getContext(), z ? 4 : 8);
            fh.Code(this.n, "update text safe padding, start: %s, end: %s", Integer.valueOf(this.b), Integer.valueOf(this.c));
        }
    }

    private void V() {
        Paint paint = new Paint();
        this.V = paint;
        paint.setAntiAlias(true);
        this.V.setTextSize(this.v);
        this.V.setColor(this.u);
        Paint paint2 = new Paint();
        this.E = paint2;
        paint2.setTextSize(this.v);
        int i = this.S;
        if (i != -1) {
            this.B = null;
        }
        Code(this.B, this.C, i);
        setClickable(true);
        Paint paint3 = new Paint();
        paint3.setTextSize(this.v);
        Rect rect = new Rect();
        paint3.getTextBounds("...", 0, 3, rect);
        this.o = rect.width();
        this.G = bg.C();
        this.L = z.V(getContext(), 40.0f);
    }

    private void Z() {
        Paint paint = new Paint();
        paint.setTextSize(this.v);
        Rect rect = new Rect();
        paint.getTextBounds("...", 0, 3, rect);
        this.o = rect.width();
    }

    private int getButtonSize() {
        if (!this.p) {
            return this.r;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int width = getWidth();
        return width <= 0 ? layoutParams.width : width;
    }

    private int getPaddingSize() {
        return Code(getPaddingStart(), getPaddingLeft(), this.b) + Code(getPaddingEnd(), getPaddingRight(), this.c);
    }

    private void setOriginTextSize(Float f) {
        if (f != null) {
            Float f2 = this.w;
            if (f2 == null || f2.floatValue() == 0.0f) {
                this.w = f;
            }
        }
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        fh.Code(this.n, "drawableStateChanged");
        super.drawableStateChanged();
        B();
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public int getCancelBtnHeight(int i) {
        return i;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public int getProgress() {
        int i;
        synchronized (this.D) {
            i = this.x;
        }
        return i;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public View getProgressBtn() {
        return this;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public Drawable getProgressDrawable() {
        Drawable drawable;
        synchronized (this.D) {
            drawable = this.F;
        }
        return drawable;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public Rect getPromptRect() {
        Rect rect;
        synchronized (this.D) {
            rect = this.Code;
        }
        return rect;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public AppStatus getStatus() {
        return null;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public CharSequence getText() {
        CharSequence charSequence;
        synchronized (this.D) {
            charSequence = this.I;
        }
        return charSequence;
    }

    public int getTextStart() {
        if (bg.C()) {
            return this.c;
        }
        int width = ((getWidth() - this.Code.width()) - this.f5829a) / 2;
        int i = this.b;
        if (width < i) {
            width = i;
        }
        fh.Code(this.n, "safeTextStart: %s", Integer.valueOf(width));
        return width;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public final void incrementProgressBy(int i) {
        synchronized (this.D) {
            setProgress(this.x + i);
        }
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public boolean isFastClick() {
        if (System.currentTimeMillis() - this.A < 500) {
            return true;
        }
        this.A = System.currentTimeMillis();
        return false;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        synchronized (this.D) {
            try {
                super.jumpDrawablesToCurrentState();
                Drawable drawable = this.F;
                if (drawable != null) {
                    drawable.jumpToCurrentState();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        synchronized (this.D) {
            try {
                super.onDraw(canvas);
                Drawable drawable = this.z;
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                if (Code(drawable)) {
                    canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, getHeight() / 2.0f);
                }
                Code(canvas);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        try {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            setProgress(savedState.Code);
        } catch (ClassCastException unused) {
            fh.I("ProgressBtn", "onRestoreInstanceState ClassCastException");
        } catch (Throwable th) {
            fh.I("ProgressBtn", "onRestoreInstanceState err: %s", th.getClass().getSimpleName());
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState Code;
        synchronized (this.D) {
            Code = SavedState.Code(super.onSaveInstanceState());
            Code.Code = this.x;
        }
        return Code;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        Code(i, i2);
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setCancelBtnHeight(int i) {
        this.f = i;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setFixedWidth(boolean z) {
        this.p = z;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setFontFamily(String str) {
        this.B = str;
        Code(str, this.C, this.S);
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setMax(int i) {
        synchronized (this.D) {
            if (i < 0) {
                i = 0;
            }
            try {
                if (i != this.y) {
                    this.y = i;
                    postInvalidate();
                    if (this.x > i) {
                        this.x = i;
                    }
                    V(this.x, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setMaxWidth(int i) {
        synchronized (this.D) {
            this.r = i;
        }
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setMinWidth(int i) {
        synchronized (this.D) {
            this.s = i;
        }
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setPaintTypeface(Typeface typeface) {
        synchronized (this.D) {
            this.V.setTypeface(typeface);
        }
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setProgress(int i) {
        synchronized (this.D) {
            Code(i, false);
        }
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setProgressDrawable(Drawable drawable) {
        setProgressDrawable(drawable, 0);
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setResetListener(IProgressButton.ProgressButtonResetListener progressButtonResetListener) {
        this.H = progressButtonResetListener;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setResetWidth(boolean z) {
        this.q = z;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setShowCancelBtn(boolean z) {
        this.e = z;
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setText(CharSequence charSequence) {
        fh.Code(this.n, "setText:%s, need safepadding: %s", charSequence, Boolean.valueOf(this.d));
        synchronized (this.D) {
            try {
                I();
                this.I = String.valueOf(charSequence).toUpperCase(Locale.getDefault());
                Float f = this.w;
                float Code = Code(this.I, f != null ? f.floatValue() : this.v);
                if (!TextUtils.isEmpty(charSequence) && Math.abs(Code - this.v) >= 0.5f) {
                    setTextSize(Code);
                }
                if (getWidth() <= 0 && !this.q) {
                    post(new Runnable() { // from class: com.huawei.openalliance.ad.views.ProgressButton.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (fh.Code()) {
                                fh.Code(ProgressButton.this.n, "view post, resetButtonSize");
                            }
                            ProgressButton.this.Code();
                        }
                    });
                    postInvalidate();
                }
                Code();
                postInvalidate();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setTextColor(int i) {
        this.u = i;
        Paint paint = this.V;
        if (paint != null) {
            paint.setColor(i);
        }
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setTextInner(CharSequence charSequence, boolean z) {
        this.d = z;
        setText(charSequence);
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setTextSize(float f) {
        this.v = f;
        setOriginTextSize(Float.valueOf(f));
        Paint paint = this.V;
        if (paint != null) {
            paint.setAntiAlias(true);
            this.V.setTextSize(this.v);
        }
        Z();
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void updateLayoutHeight() {
        this.t = ((int) this.v) + getPaddingTop() + getPaddingBottom();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        boolean z;
        synchronized (this.D) {
            try {
                z = drawable == this.F || super.verifyDrawable(drawable);
            } finally {
            }
        }
        return z;
    }

    public static final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.huawei.openalliance.ad.views.ProgressButton.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: Code, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: Code, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        private static SavedState V;
        int Code;

        private SavedState(Parcel parcel) {
            super(parcel);
            this.Code = parcel.readInt();
        }

        public static SavedState Code(Parcelable parcelable) {
            if (V == null) {
                V = new SavedState(parcelable);
            }
            return V;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.Code);
        }

        private SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public ProgressButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.progressBarStyle);
        Code(context, attributeSet);
        V();
    }

    private int Code(int i, int i2, int i3) {
        if (i <= 0) {
            i = i2;
        }
        return (!this.d || i3 <= 0 || i >= i3) ? i : i3;
    }

    private void V(int i, ViewGroup.LayoutParams layoutParams) {
        int width = getWidth();
        if (width <= 0 && this.q) {
            width = layoutParams.width;
        }
        if (i > width && width > 0) {
            CharSequence Code = Code(this.I, i, width);
            this.I = Code;
            this.V.getTextBounds(Code.toString(), 0, this.I.length(), this.Code);
        } else {
            if (width > 0 || !this.q) {
                return;
            }
            layoutParams.width = i;
        }
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setPaintTypeface(Typeface typeface, int i) {
        if (i <= 0) {
            this.V.setFakeBoldText(false);
            this.V.setTextSkewX(0.0f);
            setPaintTypeface(typeface);
        } else {
            Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i) : Typeface.create(typeface, i);
            setPaintTypeface(defaultFromStyle);
            int i2 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i;
            this.V.setFakeBoldText((i2 & 1) != 0);
            this.V.setTextSkewX((i2 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // com.huawei.hms.ads.uiengine.common.IProgressButton
    public void setProgressDrawable(Drawable drawable, int i) {
        boolean z;
        synchronized (this.D) {
            try {
                Drawable drawable2 = this.F;
                if (drawable2 == null || drawable == drawable2) {
                    z = false;
                } else {
                    drawable2.setCallback(null);
                    this.F.setState(new int[0]);
                    z = true;
                }
                if (drawable != null) {
                    drawable.setCallback(this);
                }
                this.F = drawable;
                this.z = drawable;
                if (z) {
                    Code(getWidth(), getHeight());
                    if (i < 0) {
                        i = 0;
                    }
                    int i2 = this.y;
                    if (i > i2) {
                        i = i2;
                    }
                    this.x = i;
                    Code(i, false, false);
                } else {
                    setProgress(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ProgressButton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        Code(context, attributeSet);
        V();
    }

    private CharSequence Code(CharSequence charSequence, int i, int i2) {
        int length = getText().length();
        int ceil = (int) Math.ceil(((i - i2) / getPromptRect().width()) * length);
        int ceil2 = (int) Math.ceil((this.o * length) / getPromptRect().width());
        int i3 = length - ceil;
        if (i3 - ceil2 <= 0) {
            return i3 > 0 ? charSequence.toString().substring(0, i3) : charSequence;
        }
        return charSequence.toString().substring(0, length - (ceil + ceil2)) + "...";
    }

    private void V(int i, boolean z) {
        synchronized (this.D) {
            Code(i, z, true);
        }
    }

    public ProgressButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.n = "ProgressBtn_" + hashCode();
        this.Code = new Rect();
        this.p = false;
        this.q = true;
        this.u = -1;
        this.v = 12.0f;
        this.w = null;
        this.B = null;
        this.C = -1;
        this.S = -1;
        this.x = 0;
        this.y = 100;
        this.D = new byte[0];
        this.d = false;
        setOnClickListener(this);
        Code(context, attributeSet);
        V();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081 A[Catch: all -> 0x004f, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x000f, B:11:0x004d, B:14:0x0051, B:16:0x0055, B:17:0x0057, B:19:0x005b, B:20:0x006a, B:22:0x006e, B:23:0x0071, B:24:0x007d, B:26:0x0081, B:27:0x0088, B:29:0x0075, B:31:0x0079, B:32:0x008a), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Code() {
        /*
            r6 = this;
            byte[] r0 = r6.D
            monitor-enter(r0)
            java.lang.CharSequence r1 = r6.I     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L8a
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L4f
            if (r1 != 0) goto Lf
            goto L8a
        Lf:
            android.graphics.Paint r1 = r6.V     // Catch: java.lang.Throwable -> L4f
            java.lang.CharSequence r2 = r6.I     // Catch: java.lang.Throwable -> L4f
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L4f
            java.lang.CharSequence r3 = r6.I     // Catch: java.lang.Throwable -> L4f
            int r3 = r3.length()     // Catch: java.lang.Throwable -> L4f
            android.graphics.Rect r4 = r6.Code     // Catch: java.lang.Throwable -> L4f
            r5 = 0
            r1.getTextBounds(r2, r5, r3, r4)     // Catch: java.lang.Throwable -> L4f
            int r1 = r6.getPaddingStart()     // Catch: java.lang.Throwable -> L4f
            int r2 = r6.getPaddingLeft()     // Catch: java.lang.Throwable -> L4f
            int r3 = r6.b     // Catch: java.lang.Throwable -> L4f
            int r1 = r6.Code(r1, r2, r3)     // Catch: java.lang.Throwable -> L4f
            int r2 = r6.getPaddingEnd()     // Catch: java.lang.Throwable -> L4f
            int r3 = r6.getPaddingRight()     // Catch: java.lang.Throwable -> L4f
            int r4 = r6.c     // Catch: java.lang.Throwable -> L4f
            int r2 = r6.Code(r2, r3, r4)     // Catch: java.lang.Throwable -> L4f
            android.graphics.Rect r3 = r6.Code     // Catch: java.lang.Throwable -> L4f
            int r3 = r3.width()     // Catch: java.lang.Throwable -> L4f
            int r3 = r3 + r1
            int r3 = r3 + r2
            android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()     // Catch: java.lang.Throwable -> L4f
            if (r1 != 0) goto L51
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            return
        L4f:
            r1 = move-exception
            goto L8c
        L51:
            int r2 = r6.t     // Catch: java.lang.Throwable -> L4f
            if (r2 <= 0) goto L57
            r1.height = r2     // Catch: java.lang.Throwable -> L4f
        L57:
            int r2 = r1.height     // Catch: java.lang.Throwable -> L4f
            if (r2 > 0) goto L6a
            float r2 = r6.v     // Catch: java.lang.Throwable -> L4f
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L4f
            int r4 = r6.getPaddingTop()     // Catch: java.lang.Throwable -> L4f
            int r2 = r2 + r4
            int r4 = r6.getPaddingBottom()     // Catch: java.lang.Throwable -> L4f
            int r2 = r2 + r4
            r1.height = r2     // Catch: java.lang.Throwable -> L4f
        L6a:
            boolean r2 = r6.p     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L75
            r6.V(r3, r1)     // Catch: java.lang.Throwable -> L4f
        L71:
            r6.setLayoutParams(r1)     // Catch: java.lang.Throwable -> L4f
            goto L7d
        L75:
            int r2 = r1.width     // Catch: java.lang.Throwable -> L4f
            if (r3 == r2) goto L7d
            r6.Code(r3, r1)     // Catch: java.lang.Throwable -> L4f
            goto L71
        L7d:
            com.huawei.hms.ads.uiengine.common.IProgressButton$ProgressButtonResetListener r2 = r6.H     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L88
            int r3 = r1.width     // Catch: java.lang.Throwable -> L4f
            int r1 = r1.height     // Catch: java.lang.Throwable -> L4f
            r2.onSizeReset(r3, r1)     // Catch: java.lang.Throwable -> L4f
        L88:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            return
        L8a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            return
        L8c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.openalliance.ad.views.ProgressButton.Code():void");
    }

    public void Code(float f, boolean z) {
    }

    public void Code(int i, int i2) {
        synchronized (this.D) {
            try {
                Drawable drawable = this.F;
                if (drawable != null) {
                    drawable.setBounds(0, 0, i, i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void Code(int i, ViewGroup.LayoutParams layoutParams) {
        int i2 = this.r;
        if (i <= i2 || i2 <= 0) {
            int i3 = this.s;
            if (i < i3) {
                i = i3;
            }
        } else {
            CharSequence Code = Code(this.I, i, i2);
            this.I = Code;
            this.V.getTextBounds(Code.toString(), 0, this.I.length(), this.Code);
            i = this.r;
        }
        layoutParams.width = i;
    }

    public void Code(int i, boolean z) {
        synchronized (this.D) {
            if (i < 0) {
                i = 0;
            }
            try {
                int i2 = this.y;
                if (i > i2) {
                    i = i2;
                }
                if (i != this.x) {
                    this.x = i;
                    V(i, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void Code(int i, boolean z, boolean z2) {
        synchronized (this.D) {
            try {
                int i2 = this.y;
                float f = i2 > 0 ? i / i2 : 0.0f;
                Drawable drawable = this.z;
                if (drawable != null) {
                    drawable.setLevel((int) (10000.0f * f));
                } else {
                    invalidate();
                }
                if (z2) {
                    Code(f, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void Code(Context context, AttributeSet attributeSet) {
        synchronized (this.D) {
            if (attributeSet != null) {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.huawei.hms.ads.nativead.R.styleable.hiad_progress_button);
                TypedArray typedArray = null;
                try {
                    typedArray = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_height});
                    int dimensionPixelSize = typedArray.getDimensionPixelSize(0, -2);
                    this.t = dimensionPixelSize;
                    fh.Code(this.n, "layoutHeight: %s", Integer.valueOf(dimensionPixelSize));
                } catch (Throwable th) {
                    try {
                        fh.I(this.n, "get layout height ex: %s", th.getClass().getSimpleName());
                    } finally {
                        if (typedArray != null) {
                            typedArray.recycle();
                        }
                    }
                }
                try {
                    try {
                        try {
                            this.p = obtainStyledAttributes.getBoolean(com.huawei.hms.ads.nativead.R.styleable.hiad_progress_button_hiad_fixedWidth, false);
                            this.q = obtainStyledAttributes.getBoolean(com.huawei.hms.ads.nativead.R.styleable.hiad_progress_button_hiad_resetWidth, true);
                            this.r = obtainStyledAttributes.getDimensionPixelSize(com.huawei.hms.ads.nativead.R.styleable.hiad_progress_button_hiad_maxWidth, 0);
                            this.s = obtainStyledAttributes.getDimensionPixelSize(com.huawei.hms.ads.nativead.R.styleable.hiad_progress_button_hiad_minWidth, 0);
                            float dimension = obtainStyledAttributes.getDimension(com.huawei.hms.ads.nativead.R.styleable.hiad_progress_button_hiad_textSize, 0.0f);
                            this.v = dimension;
                            setOriginTextSize(Float.valueOf(dimension));
                            this.u = obtainStyledAttributes.getColor(com.huawei.hms.ads.nativead.R.styleable.hiad_progress_button_hiad_textColor, -1);
                            this.B = obtainStyledAttributes.getString(com.huawei.hms.ads.nativead.R.styleable.hiad_progress_button_hiad_fontFamily);
                            this.S = obtainStyledAttributes.getInt(com.huawei.hms.ads.nativead.R.styleable.hiad_progress_button_hiad_styleIndex, -1);
                            this.C = obtainStyledAttributes.getInt(com.huawei.hms.ads.nativead.R.styleable.hiad_progress_button_hiad_typefaceIndex, -1);
                        } finally {
                            obtainStyledAttributes.recycle();
                        }
                    } catch (Exception unused) {
                        fh.I(this.n, "initButtonAttr error");
                    }
                } catch (RuntimeException unused2) {
                    fh.I(this.n, "initButtonAttr RuntimeException");
                }
                if (this.t <= 0) {
                    this.t = ((int) this.v) + getPaddingTop() + getPaddingBottom();
                }
            }
        }
    }

    public void Code(Canvas canvas) {
        Rect rect;
        synchronized (this.D) {
            try {
                CharSequence charSequence = this.I;
                if (charSequence != null && charSequence.length() > 0) {
                    if (this.V != null && (rect = this.Code) != null && rect.width() <= 0) {
                        this.V.getTextBounds(this.I.toString(), 0, this.I.length(), this.Code);
                    }
                    String intern = this.I.toString().intern();
                    int width = (getWidth() / 2) - this.Code.centerX();
                    if (this.d && width < this.f5829a) {
                        width = getTextStart();
                    }
                    canvas.drawText((CharSequence) intern, 0, intern.length(), width, (getHeight() / 2) - this.Code.centerY(), this.V);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void Code(String str, int i, int i2) {
        Typeface typeface;
        fh.Code(this.n, "setTypefaceFromAttrs");
        if (str != null) {
            typeface = Typeface.create(str, i2);
            if (typeface != null) {
                fh.Code(this.n, "setTypeface");
                setPaintTypeface(typeface);
                this.V.setTypeface(typeface);
                return;
            }
        } else {
            typeface = null;
        }
        if (i == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i == 2) {
            typeface = Typeface.SERIF;
        } else if (i == 3) {
            typeface = Typeface.MONOSPACE;
        }
        setPaintTypeface(typeface, i2);
    }

    private boolean Code(Drawable drawable) {
        Drawable findDrawableByLayerId;
        if (drawable == null || !(drawable instanceof LayerDrawable) || (findDrawableByLayerId = ((LayerDrawable) drawable).findDrawableByLayerId(R.id.progress)) == null) {
            return false;
        }
        if ((findDrawableByLayerId instanceof f) || (findDrawableByLayerId instanceof g)) {
            return this.G;
        }
        return false;
    }

    private boolean Code(CharSequence charSequence, int i, int i2, int i3) {
        float Z = z.Z(getContext(), i);
        fh.Code(this.n, "currentSize:%s", Float.valueOf(Z));
        fh.Code(this.n, "buttonSize:%s", Integer.valueOf(i3));
        if (i3 < 0) {
            return true;
        }
        this.E.setTextSize(Z);
        this.E.getTextBounds(charSequence.toString(), 0, charSequence.length(), this.Code);
        int width = this.Code.width() + i2;
        fh.Code(this.n, "textWidth:%s, btnWidth:%s", Integer.valueOf(width), Integer.valueOf(i3));
        return width <= i3;
    }
}
