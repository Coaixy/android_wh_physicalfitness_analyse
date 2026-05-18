package com.kwad.components.ad.draw.presenter.livecard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.cc;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KsLiveAuthorView extends FrameLayout implements cc.a {
    public final cc bV;
    protected View eA;
    protected ViewGroup eq;
    protected KSCornerImageView er;
    protected KSCornerImageView es;
    protected KSCornerImageView et;
    protected KSCornerImageView eu;
    private TextView ev;
    private ImageView ew;
    private View ex;
    private View ey;
    private View ez;

    public KsLiveAuthorView(@NonNull Context context) {
        super(context);
        this.bV = new cc(this);
        A(context);
    }

    private static Animator a(View view, int i) {
        if (view == null) {
            return null;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.setPivotX(width / 2.0f);
        view.setPivotY(height);
        AnimatorSet animatorSet = new AnimatorSet();
        Interpolator create = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.1f, 1.0f), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.1f, 1.0f));
        animatorSet.setInterpolator(create);
        animatorSet.setDuration(250L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        Interpolator create2 = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.1f, 1.0f), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.1f, 1.0f));
        animatorSet2.setInterpolator(create2);
        animatorSet2.setDuration(250L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSet, animatorSet2);
        animatorSet3.setDuration(500L);
        return animatorSet3;
    }

    private static ValueAnimator.AnimatorUpdateListener b(final View view, final boolean z) {
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.draw.presenter.livecard.KsLiveAuthorView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    int i = (int) floatValue;
                    layoutParams.width = i;
                    if (!z) {
                        layoutParams.height = i;
                    }
                    view.setLayoutParams(layoutParams);
                }
            }
        };
    }

    public void A(@NonNull Context context) {
        m.inflate(context, R.layout.ksad_draw_author_icon, this);
        this.eq = (ViewGroup) findViewById(R.id.ksad_author_icon_frame);
        this.es = (KSCornerImageView) findViewById(R.id.ksad_author_icon);
        this.er = (KSCornerImageView) findViewById(R.id.ksad_author_icon_outer);
        this.et = (KSCornerImageView) findViewById(R.id.ksad_author_animator);
        this.eu = (KSCornerImageView) findViewById(R.id.ksad_author_animator2);
        this.ev = (TextView) findViewById(R.id.ksad_fans_count);
        this.ew = (ImageView) findViewById(R.id.ksad_author_arrow_down);
        this.ey = findViewById(R.id.ksad_origin_live_bottom_layout);
        this.ex = findViewById(R.id.ksad_top_layout);
        this.eA = findViewById(R.id.ksad_author_icon_layout);
        this.ez = findViewById(R.id.ksad_top_flag_layout);
    }

    public float getWaveEndSize() {
        return getResources().getDimension(R.dimen.ksad_draw_author_icon_width);
    }

    public void j(AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        String ct = com.kwad.sdk.core.response.b.a.ct(eM);
        if (!TextUtils.isEmpty(ct)) {
            KSImageLoader.loadImage(this.es, ct, adTemplate);
        }
        int bk = com.kwad.sdk.core.response.b.a.bk(eM);
        if (com.kwad.sdk.core.response.b.a.cW(e.eM(adTemplate))) {
            this.ev.setText("直播中");
            if (bk == 8) {
                this.ez.setVisibility(8);
                this.ew.setVisibility(8);
                this.ey.setVisibility(0);
            } else {
                this.ew.setVisibility(0);
                this.ey.setVisibility(8);
            }
        } else {
            this.ev.setText(com.kwad.sdk.core.response.b.a.cR(eM));
        }
        this.bV.sendEmptyMessageAtTime(1, 500L);
    }

    public KsLiveAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.bV = new cc(this);
        A(context);
    }

    public KsLiveAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bV = new cc(this);
        A(context);
    }

    @RequiresApi(api = 21)
    public KsLiveAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.bV = new cc(this);
        A(context);
    }

    public static Animator a(View view, boolean z) {
        float width = view.getWidth();
        if (width <= 0.0f) {
            return null;
        }
        float f = 0.9f * width;
        c.d("KsLiveAuthorView", "getIconScaleAnimator size: " + width + ", endSize: " + f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(width, f);
        ofFloat.addUpdateListener(b(view, false));
        Interpolator create = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        ofFloat.setDuration(500L);
        ofFloat.setInterpolator(create);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f, width);
        ofFloat2.addUpdateListener(b(view, false));
        Interpolator create2 = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        ofFloat2.setDuration(500L);
        ofFloat2.setInterpolator(create2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat, ofFloat2);
        return animatorSet;
    }

    public final Animator a(View view, long j) {
        if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(view.getWidth(), getWaveEndSize());
        ofFloat.addUpdateListener(b(view, false));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        Interpolator create = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.setInterpolator(create);
        animatorSet.playTogether(ofFloat, ofFloat2);
        return animatorSet;
    }

    public final void a(com.kwad.components.core.widget.e eVar) {
        com.kwad.components.core.t.m.a(eVar, this);
        this.ew.setImageResource(R.drawable.ksad_draw_follow_arrow_down);
        a(eVar, this.et.getBackground());
        a(eVar, this.er.getBackground());
        a(eVar, this.eu.getBackground());
        a(eVar, this.eq.getBackground());
    }

    private void a(com.kwad.components.core.widget.e eVar, Drawable drawable) {
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setStroke(getResources().getDimensionPixelSize(R.dimen.ksad_draw_author_icon_stroke_width), eVar.zW());
        }
    }

    @Override // com.kwad.sdk.utils.cc.a
    public void a(Message message) {
        if (message.what != 1) {
            return;
        }
        c.d("KsLiveAuthorView", "handleMsg MSG_CHECKING");
        final Animator a2 = a((View) this.et, 900L);
        final Animator a3 = a((View) this.eu, 1000L);
        final Animator a4 = a((View) this.es, false);
        final Animator a5 = a(this.ex, 500);
        if (a5 != null && a2 != null && a3 != null && a4 != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(a4, a2, a3);
            animatorSet.start();
            a4.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.draw.presenter.livecard.KsLiveAuthorView.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(a2, a3, a4, a5);
                    animatorSet2.start();
                }
            });
            return;
        }
        this.bV.sendEmptyMessageDelayed(1, 500L);
    }
}
