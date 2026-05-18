package com.kwad.components.ad.splashscreen.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.components.ad.splashscreen.widget.SkipView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CircleSkipView extends KSFrameLayout implements b {
    private float KA;
    private float Kt;
    private float Ku;
    private int Kv;
    private ValueAnimator Kw;
    private boolean Kx;
    private SkipView.a Ky;
    private long Kz;
    private Paint mPaint;
    private RectF mRectF;
    private int padding;
    private int radius;
    private boolean ww;

    public CircleSkipView(@NonNull Context context) {
        this(context, null, 0);
    }

    private void O(Context context) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        af(context);
        addView(ag(context), layoutParams);
        setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.widget.CircleSkipView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (CircleSkipView.this.Ky != null) {
                    CircleSkipView.this.Ky.mv();
                }
            }
        });
    }

    private void af(Context context) {
        this.Kv = com.kwad.sdk.c.a.a.a(context, 2.0f);
        int a2 = com.kwad.sdk.c.a.a.a(context, 32.0f);
        int i = this.Kv;
        this.radius = a2 - i;
        this.padding = i / 2;
        int i2 = this.padding;
        int i3 = this.radius;
        this.mRectF = new RectF(i2, i2, i3 + i2, i3 + i2);
    }

    private static TextView ag(Context context) {
        TextView textView = new TextView(context);
        textView.setText(context.getString(R.string.ksad_skip_text));
        textView.setTextColor(-1);
        textView.setTextSize(12.0f);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void an(int i) {
        SkipView.a aVar = this.Ky;
        if (aVar != null) {
            aVar.ao(i);
        }
    }

    private void nC() {
        this.Kx = true;
        ValueAnimator valueAnimator = this.Kw;
        if (valueAnimator != null) {
            valueAnimator.setCurrentPlayTime(this.Kz);
            this.Kw.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nD() {
        this.Kx = false;
        ValueAnimator valueAnimator = this.Kw;
        if (valueAnimator != null) {
            this.Kz = valueAnimator.getCurrentPlayTime();
            this.Kw.cancel();
        }
    }

    private void setAnimationPaint(Paint paint) {
        paint.reset();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.Kv);
        paint.setColor(-1);
    }

    private void setBgCirclePaint(Paint paint) {
        paint.reset();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor("#4D000000"));
        paint.setAntiAlias(true);
    }

    private void setOuterCirclePaint(Paint paint) {
        paint.reset();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.Kv);
        paint.setColor(Color.parseColor("#33FFFFFF"));
        paint.setAntiAlias(true);
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public final void B(AdInfo adInfo) {
        by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.CircleSkipView.2
            @Override // java.lang.Runnable
            public final void run() {
                CircleSkipView.this.nD();
            }
        });
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public final void C(AdInfo adInfo) {
        nC();
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public final int aq(int i) {
        getLayoutParams().height = com.kwad.sdk.c.a.a.a(getContext(), 35.0f);
        return getWidth();
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public final void cq() {
        nD();
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        setBgCirclePaint(this.mPaint);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (Math.min(getWidth(), getHeight()) / 2.0f) - this.Kv, this.mPaint);
        setOuterCirclePaint(this.mPaint);
        canvas.drawArc(this.mRectF, 0.0f, 360.0f, false, this.mPaint);
        if (this.Kx) {
            setAnimationPaint(this.mPaint);
            canvas.drawArc(this.mRectF, this.Kt, -this.Ku, false, this.mPaint);
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public void setOnViewListener(SkipView.a aVar) {
        this.Ky = aVar;
    }

    public CircleSkipView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleSkipView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint = new Paint();
        this.Kt = 270.0f;
        this.Ku = 360.0f;
        this.radius = 0;
        this.Kv = 0;
        this.Kx = false;
        this.Kz = 0L;
        this.KA = 0.0f;
        this.padding = 0;
        this.ww = true;
        O(context);
    }

    private void c(final int i, final boolean z) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Kw = ofFloat;
        ofFloat.setDuration(i);
        this.Kw.setInterpolator(new LinearInterpolator());
        this.Kw.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.widget.CircleSkipView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (CircleSkipView.this.KA != 1.0f || CircleSkipView.this.Ky == null) {
                    return;
                }
                CircleSkipView.this.Ky.mw();
            }
        });
        this.Kw.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.splashscreen.widget.CircleSkipView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CircleSkipView.this.KA = floatValue;
                CircleSkipView circleSkipView = CircleSkipView.this;
                circleSkipView.an((int) ((i / 1000) * circleSkipView.KA));
                if (z) {
                    CircleSkipView.a(CircleSkipView.this, true);
                    float f = floatValue * 360.0f;
                    CircleSkipView.this.Kt = 270.0f - f;
                    CircleSkipView.this.Ku = 360.0f - f;
                    CircleSkipView.this.invalidate();
                }
            }
        });
    }

    public static /* synthetic */ boolean a(CircleSkipView circleSkipView, boolean z) {
        circleSkipView.Kx = true;
        return true;
    }

    @Override // com.kwad.components.ad.splashscreen.widget.b
    public final void a(SplashSkipViewModel splashSkipViewModel, AdInfo adInfo) {
        this.ww = com.kwad.sdk.core.response.b.a.cI(adInfo);
        boolean cJ = com.kwad.sdk.core.response.b.a.cJ(adInfo);
        if (this.ww) {
            setVisibility(0);
        }
        c(splashSkipViewModel.skipSecond * 1000, cJ);
    }
}
