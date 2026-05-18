package com.kwad.components.ad.reward.presenter.platdetail.a;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.presenter.f;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.b implements View.OnClickListener {
    private AdInfo mAdInfo;
    private ImageView zi;
    private TextView zj;
    private boolean zk = false;
    private View zl = null;
    private long zm = -1;
    private final m jL = new m() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.c.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            if (c.this.zm >= 0) {
                if (j2 > Math.min(Math.min(c.this.zm, com.kwad.sdk.core.response.b.a.ak(c.this.mAdInfo)), j)) {
                    c.this.jF();
                }
            }
        }
    };

    /* renamed from: kr, reason: collision with root package name */
    private final com.kwad.components.ad.reward.e.e f6465kr = new com.kwad.components.ad.reward.e.e() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.c.2
        @Override // com.kwad.components.ad.reward.e.e
        public final void ds() {
            c.a(c.this, true);
            c.this.jF();
        }
    };

    /* renamed from: do, reason: not valid java name */
    private void m97do() {
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        this.tM.sc.a(this.jL);
        this.tM.sm.add(this.f6465kr);
        long aj = com.kwad.sdk.core.response.b.a.aj(this.mAdInfo);
        this.zm = aj;
        if (aj == 0) {
            this.zl.setVisibility(0);
        } else {
            this.zl.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jF() {
        if (this.zl.getVisibility() == 0) {
            return;
        }
        this.zl.setAlpha(0.0f);
        this.zl.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.c.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c.this.zl.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.start();
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        m97do();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.zl) {
            f.a(this.tM, this.zk);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.zi = (ImageView) findViewById(R.id.ksad_detail_close_btn);
        this.zj = (TextView) findViewById(R.id.ksad_top_toolbar_close_tip);
        if (TextUtils.isEmpty(com.kwad.components.ad.reward.a.b.hH())) {
            if (com.kwad.components.ad.reward.a.b.hG() == 0) {
                this.zi.setImageResource(R.drawable.ksad_page_close);
            } else {
                this.zi.setImageResource(R.drawable.ksad_video_skip_icon);
            }
            this.zl = this.zi;
        } else {
            this.zj.setText(com.kwad.components.ad.reward.a.b.hH());
            this.zl = this.zj;
        }
        this.zl.setOnClickListener(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.sc.b(this.jL);
        this.tM.sm.remove(this.f6465kr);
        this.zl.setVisibility(8);
    }

    public static /* synthetic */ boolean a(c cVar, boolean z) {
        cVar.zk = true;
        return true;
    }
}
