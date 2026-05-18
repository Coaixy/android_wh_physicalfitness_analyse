package com.kwad.components.ad.fullscreen.c.a;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.components.ad.reward.presenter.b implements View.OnClickListener {
    private ImageView ko;
    private TextView kp;
    private View kq = null;

    /* renamed from: kr, reason: collision with root package name */
    private com.kwad.components.ad.reward.e.e f6454kr = new com.kwad.components.ad.reward.e.e() { // from class: com.kwad.components.ad.fullscreen.c.a.d.1
        @Override // com.kwad.components.ad.reward.e.e
        public final void ds() {
            d.this.dr();
        }
    };
    private m jL = new m() { // from class: com.kwad.components.ad.fullscreen.c.a.d.2
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            d.this.k(j2);
        }
    };

    /* renamed from: do, reason: not valid java name */
    private void m91do() {
        this.tM.sc.a(this.jL);
        this.tM.sm.add(this.f6454kr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dr() {
        if (this.kq.getVisibility() == 0) {
            return;
        }
        this.kq.setAlpha(0.0f);
        this.kq.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.fullscreen.c.a.d.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                d.this.kq.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.start();
        this.kq.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        m91do();
    }

    public final void k(long j) {
        if (j >= com.kwad.sdk.core.response.b.a.ap(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate))) {
            dr();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.kq) {
            com.kwad.components.ad.reward.presenter.f.a(this.tM, false);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.ko = (ImageView) findViewById(R.id.ksad_skip_icon);
        this.kp = (TextView) findViewById(R.id.ksad_top_toolbar_close_tip);
        if (!TextUtils.isEmpty(com.kwad.components.ad.fullscreen.a.b.cZ())) {
            this.kp.setText(com.kwad.components.ad.fullscreen.a.b.cZ());
            this.ko.setVisibility(8);
            this.kq = this.kp;
        } else {
            if (com.kwad.components.ad.fullscreen.a.b.cY() == 0) {
                this.ko.setImageResource(R.drawable.ksad_page_close);
            } else {
                this.ko.setImageResource(R.drawable.ksad_video_skip_icon);
            }
            this.kp.setVisibility(8);
            this.kq = this.ko;
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.sm.remove(this.f6454kr);
        this.tM.sc.b(this.jL);
    }
}
