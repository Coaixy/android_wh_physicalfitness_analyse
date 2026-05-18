package com.miui.zeus.mimo.sdk.ad.reward.recycler;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.miui.zeus.mimo.sdk.a0;

@SuppressLint({"CustomViewStyleable"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardRecyclerItemView extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    public float f6571a;
    public float b;
    public float c;
    public final Paint d;
    public ImageView e;
    public View f;

    public RewardRecyclerItemView(Context context) {
        super(context);
        this.f6571a = 0.0f;
        this.b = 10.0f;
        this.c = 20.0f;
        this.d = new Paint(1);
    }

    private RectF getRectF() {
        return new RectF(getPaddingLeft() + this.b, getPaddingTop() + this.c, (getWidth() - getPaddingRight()) + this.b, (getHeight() - getPaddingBottom()) + this.c);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable background = getBackground();
        if (background != null && !(background instanceof InsetDrawable)) {
            setBackground(new InsetDrawable(background, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom()));
        }
        RectF rectF = getRectF();
        float f = this.f6571a;
        canvas.drawRoundRect(rectF, f, f, this.d);
        super.draw(canvas);
    }

    public View getAvatarBgView() {
        return this.f;
    }

    public ImageView getAvatarImageView() {
        return this.e;
    }

    @Override // android.view.View
    public boolean isOpaque() {
        return false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.e = (ImageView) findViewById(a0.J3);
        this.f = findViewById(a0.A);
    }

    public RewardRecyclerItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6571a = 0.0f;
        this.b = 10.0f;
        this.c = 20.0f;
        this.d = new Paint(1);
        int argb = Color.argb(38, 0, 0, 0);
        float f = 30.0f;
        try {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.X);
            argb = obtainStyledAttributes.getColor(a0.d4, argb);
            this.f6571a = obtainStyledAttributes.getDimension(a0.V4, this.f6571a);
            f = obtainStyledAttributes.getDimension(a0.R0, 30.0f);
            this.b = obtainStyledAttributes.getDimension(a0.V2, this.b);
            this.c = obtainStyledAttributes.getDimension(a0.S4, this.c);
            obtainStyledAttributes.recycle();
        } catch (Exception unused) {
        }
        setLayerType(1, null);
        this.d.setAntiAlias(true);
        this.d.setColor(argb);
        this.d.setMaskFilter(new BlurMaskFilter(f, BlurMaskFilter.Blur.NORMAL));
    }

    public RewardRecyclerItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6571a = 0.0f;
        this.b = 10.0f;
        this.c = 20.0f;
        this.d = new Paint(1);
    }
}
