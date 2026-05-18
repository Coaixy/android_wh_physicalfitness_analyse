package com.kwad.components.ad.interstitial.aggregate;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ViewPagerIndicator extends View {
    private int lC;
    private int lD;
    private int lE;
    private float lF;
    private float lG;
    private Paint lH;
    private float lI;
    private float lJ;
    private float lK;
    private int lL;
    private Paint lM;
    private float lN;
    private a lO;
    private ValueAnimator lP;
    private int lx;
    private final Context mContext;

    public interface a {
        void I(int i);
    }

    public ViewPagerIndicator(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(final int i) {
        if (this.lL <= 0) {
            setVisibility(8);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.lK, this.lJ);
        this.lP = ofFloat;
        ofFloat.setDuration(this.lL * 1000);
        this.lP.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.interstitial.aggregate.ViewPagerIndicator.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewPagerIndicator.this.lN = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewPagerIndicator.this.invalidate();
            }
        });
        this.lP.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.interstitial.aggregate.ViewPagerIndicator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (ViewPagerIndicator.this.lO != null) {
                    ViewPagerIndicator.this.lO.I(i);
                }
            }
        });
        this.lP.start();
    }

    private void dG() {
        Paint paint = new Paint(1);
        this.lH = paint;
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        this.lH.setStrokeWidth(1.0f);
        this.lH.setColor(this.lD);
        Paint paint2 = new Paint(1);
        this.lM = paint2;
        paint2.setStyle(style);
        this.lM.setStrokeWidth(1.0f);
        this.lM.setColor(this.lC);
    }

    @RequiresApi(api = 19)
    public final void dH() {
        ValueAnimator valueAnimator = this.lP;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @RequiresApi(api = 19)
    public final void dI() {
        ValueAnimator valueAnimator = this.lP;
        if (valueAnimator != null) {
            valueAnimator.resume();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a(canvas);
        b(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? (int) this.lI : 0;
        }
        if (mode != 1073741824) {
            if (mode == Integer.MIN_VALUE) {
                size = this.lE > 1 ? (int) (this.lJ + ((r6 - 1) * (this.lG + this.lK))) : (int) this.lJ;
            } else {
                size = 0;
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void setAdShowTime(int i) {
        this.lL = i;
    }

    public void setPlayProgressListener(a aVar) {
        this.lO = aVar;
    }

    public void setViewPager(ViewPager viewPager) {
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter == null) {
            return;
        }
        int count = adapter.getCount();
        this.lE = count;
        if (count <= 1) {
            return;
        }
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.kwad.components.ad.interstitial.aggregate.ViewPagerIndicator.3
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                ViewPagerIndicator.this.lN = 0.0f;
                ViewPagerIndicator.this.lx = i;
                ViewPagerIndicator.this.lF = f;
                ViewPagerIndicator.this.invalidate();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                ViewPagerIndicator.this.lx = i;
                ViewPagerIndicator.this.lF = 1.0f;
                ViewPagerIndicator.this.invalidate();
                if (i < ViewPagerIndicator.this.lE - 1) {
                    ViewPagerIndicator.this.K(i);
                }
            }
        });
        K(this.lx);
    }

    public ViewPagerIndicator(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewPagerIndicator(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        setWillNotDraw(false);
        a(context, attributeSet, i);
        dG();
    }

    @SuppressLint({"CustomViewStyleable"})
    private void a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ksad_ViewPagerIndicator, i, 0);
        this.lG = obtainStyledAttributes.getDimension(R.styleable.ksad_ViewPagerIndicator_ksad_dot_distance, com.kwad.sdk.c.a.a.a(this.mContext, 5.0f));
        this.lI = obtainStyledAttributes.getDimension(R.styleable.ksad_ViewPagerIndicator_ksad_dot_height, com.kwad.sdk.c.a.a.a(this.mContext, 6.0f));
        this.lJ = obtainStyledAttributes.getDimension(R.styleable.ksad_ViewPagerIndicator_ksad_dot_selected_width, com.kwad.sdk.c.a.a.a(this.mContext, 50.0f));
        this.lK = obtainStyledAttributes.getDimension(R.styleable.ksad_ViewPagerIndicator_ksad_dot_unselected_width, com.kwad.sdk.c.a.a.a(this.mContext, 6.0f));
        this.lD = obtainStyledAttributes.getColor(R.styleable.ksad_ViewPagerIndicator_ksad_default_color, getResources().getColor(R.color.ksad_88_white));
        this.lC = obtainStyledAttributes.getColor(R.styleable.ksad_ViewPagerIndicator_ksad_height_color, getResources().getColor(R.color.ksad_white));
        obtainStyledAttributes.recycle();
    }

    private void b(Canvas canvas) {
        if (this.lN > 0.0f) {
            int i = this.lx;
            float f = this.lG;
            float f2 = this.lK;
            RectF rectF = new RectF(i * (f + f2), 0.0f, (i * (f + f2)) + this.lN, this.lI);
            float f3 = this.lI;
            canvas.drawRoundRect(rectF, f3 / 2.0f, f3 / 2.0f, this.lM);
        }
    }

    private void a(Canvas canvas) {
        RectF rectF = new RectF();
        for (int i = 0; i < this.lE; i++) {
            int i2 = this.lx;
            if (i < i2 && i != i2 - 1) {
                float f = this.lG;
                float f2 = this.lK;
                float f3 = i * (f + f2);
                rectF.left = f3;
                rectF.right = f3 + f2;
                this.lH.setColor(this.lD);
            } else if (i == i2 - 1) {
                float f4 = this.lG;
                float f5 = this.lK;
                float f6 = i * (f4 + f5);
                rectF.left = f6;
                rectF.right = f6 + f5 + ((this.lJ - f5) * (1.0f - this.lF));
                this.lH.setColor(this.lD);
            } else if (i == i2) {
                float f7 = i2 != 0 ? this.lF : 1.0f;
                float f8 = this.lG;
                float f9 = this.lK;
                float f10 = this.lJ;
                float f11 = ((i - 1) * (f8 + f9)) + f9 + ((f10 - f9) * (1.0f - f7)) + f8;
                rectF.left = f11;
                rectF.right = f11 + (f7 * (f10 - f9)) + f9;
                this.lH.setColor(this.lD);
            } else {
                float f12 = this.lG;
                float f13 = this.lK;
                float f14 = ((i - 1) * (f12 + f13)) + f12 + this.lJ;
                rectF.left = f14;
                rectF.right = f14 + f13;
                this.lH.setColor(this.lD);
            }
            rectF.top = 0.0f;
            float f15 = this.lI;
            rectF.bottom = 0.0f + f15;
            canvas.drawRoundRect(rectF, f15 / 2.0f, f15 / 2.0f, this.lH);
        }
    }
}
