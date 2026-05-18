package com.hihonor.adsdk.base.widget.web;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.widget.base.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class WebPermissionsActivity extends d {
    private static final String hnadst = "WebPermissionsActivity";
    private static final String hnadsu = "info_page_type";
    protected ImageView hnadso;
    protected ImageView hnadsp;
    protected ProgressBar hnadsq;
    protected FrameLayout hnadsr;
    protected FrameLayout hnadss;

    public class a extends AnimatorListenerAdapter {
        final /* synthetic */ ObjectAnimator hnadsa;

        public a(ObjectAnimator objectAnimator) {
            this.hnadsa = objectAnimator;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator, boolean z) {
            this.hnadsa.cancel();
        }
    }

    public class b extends AnimatorListenerAdapter {
        final /* synthetic */ ValueAnimator hnadsa;
        final /* synthetic */ int hnadsb;

        public b(ValueAnimator valueAnimator, int i) {
            this.hnadsa = valueAnimator;
            this.hnadsb = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator, boolean z) {
            this.hnadsa.cancel();
            WebPermissionsActivity.this.hnadsd(this.hnadsb);
        }
    }

    private native String hnadsa(BaseAd baseAd, int i);

    public static native void hnadsb(@NonNull BaseAd baseAd, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsc(View view) {
        hnadse(this.hnadsf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void hnadsd(int i);

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsa(int i, String str, String str2);

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsb(int i);

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsc(int i);

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsc(String str);

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsd(String str);

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsf();

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native String hnadsg();

    @Override // com.hihonor.adsdk.base.widget.base.f
    public int hnadsh() {
        return R.layout.activity_honor_ads_web_permissions;
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public FrameLayout hnadsi() {
        return this.hnadss;
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public int hnadsk() {
        return 1;
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsp();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(ValueAnimator valueAnimator) {
        this.hnadsq.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsb(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", 360.0f, 0.0f);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new a(ofFloat));
        ofFloat.start();
        hnadse(this.hnadsf);
    }
}
