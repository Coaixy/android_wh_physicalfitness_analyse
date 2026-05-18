package com.kwad.components.ad.splashscreen.presenter.endcard;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.splashscreen.presenter.e {
    private AnimatorSet Ja;
    private TextView Jb;
    private ViewGroup Jc;
    private ViewGroup Jd;

    private void initView() {
        this.Jb = (TextView) findViewById(R.id.ksad_ad_developer_text);
        this.Jc = (ViewGroup) findViewById(R.id.ksad_splash_end_card_native_view);
        this.Jd = (ViewGroup) findViewById(R.id.ksad_splash_end_card_native_dialog_root);
    }

    private void mV() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.Jd, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.Jb, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.Jc, "scaleX", 0.8f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.Jc, "scaleY", 0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.Ja = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        this.Ja.setDuration(300L);
        this.Ja.start();
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        mV();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        initView();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        AnimatorSet animatorSet = this.Ja;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
