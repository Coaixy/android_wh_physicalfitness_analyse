package com.kwad.components.ad.reward.widget.tailframe;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TailFrameBarH5View extends LinearLayout {
    protected TextView gJ;
    protected TextView gK;
    protected ValueAnimator lP;

    public TailFrameBarH5View(Context context) {
        this(context, null, 0);
    }

    private void f(Context context, int i) {
        m.inflate(context, i, this);
        this.gJ = (TextView) findViewById(R.id.ksad_tf_h5_ad_desc);
        this.gK = (TextView) findViewById(R.id.ksad_tf_h5_open_btn);
    }

    private void lL() {
        if (this.lP != null) {
            lM();
            this.lP.start();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.2f, 1.0f);
        this.lP = ofFloat;
        ofFloat.setDuration(1200L);
        this.lP.setRepeatCount(-1);
        this.lP.setRepeatMode(1);
        this.lP.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.widget.tailframe.TailFrameBarH5View.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TailFrameBarH5View.this.gK.setScaleY(floatValue);
                TailFrameBarH5View.this.gK.setScaleX(floatValue);
            }
        });
        this.lP.start();
    }

    public TextView getH5OpenBtn() {
        return this.gK;
    }

    public final void h(boolean z, boolean z2) {
        f(getContext(), z ? z2 ? R.layout.ksad_video_tf_bar_h5_portrait_vertical : R.layout.ksad_video_tf_bar_h5_portrait_horizontal : R.layout.ksad_video_tf_bar_h5_landscape);
    }

    public final void j(@NonNull AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        this.gJ.setText(com.kwad.sdk.core.response.b.a.ay(eM));
        this.gK.setText(com.kwad.sdk.core.response.b.a.aI(eM));
        lL();
    }

    public final void lM() {
        ValueAnimator valueAnimator = this.lP;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.lP.cancel();
        this.lP.end();
    }

    public TailFrameBarH5View(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TailFrameBarH5View(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
