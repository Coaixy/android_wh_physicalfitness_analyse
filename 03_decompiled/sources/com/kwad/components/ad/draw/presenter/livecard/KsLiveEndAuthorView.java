package com.kwad.components.ad.draw.presenter.livecard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KsLiveEndAuthorView extends KsLiveAuthorView {
    private boolean eI;

    public KsLiveEndAuthorView(@NonNull Context context) {
        super(context);
    }

    @Override // com.kwad.components.ad.draw.presenter.livecard.KsLiveAuthorView
    public final void A(@NonNull Context context) {
        m.inflate(context, R.layout.ksad_draw_author_end_icon, this);
        this.eq = (ViewGroup) findViewById(R.id.ksad_author_icon_frame);
        this.es = (KSCornerImageView) findViewById(R.id.ksad_author_icon);
        this.er = (KSCornerImageView) findViewById(R.id.ksad_author_icon_outer);
        this.et = (KSCornerImageView) findViewById(R.id.ksad_author_animator);
        this.eu = (KSCornerImageView) findViewById(R.id.ksad_author_animator2);
        this.eA = findViewById(R.id.ksad_author_icon_layout);
    }

    @Override // com.kwad.components.ad.draw.presenter.livecard.KsLiveAuthorView, com.kwad.sdk.utils.cc.a
    public final void a(Message message) {
        if (message.what != 1) {
            return;
        }
        c.d("KsLiveEndAuthorView", "handleMsg MSG_CHECKING");
        final Animator a2 = a((View) this.et, 900L);
        final Animator a3 = a((View) this.eu, 1000L);
        final Animator a4 = KsLiveAuthorView.a((View) this.es, false);
        if (this.eI) {
            return;
        }
        if (a2 == null || a3 == null || a4 == null) {
            this.bV.sendEmptyMessageDelayed(1, 500L);
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(a4, a2, a3);
        animatorSet.start();
        this.eI = true;
        a4.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.draw.presenter.livecard.KsLiveEndAuthorView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(a2, a3, a4);
                animatorSet2.start();
            }
        });
    }

    @Override // com.kwad.components.ad.draw.presenter.livecard.KsLiveAuthorView
    public float getWaveEndSize() {
        return getResources().getDimension(R.dimen.ksad_draw_author_end_icon_width);
    }

    @Override // com.kwad.components.ad.draw.presenter.livecard.KsLiveAuthorView
    public final void j(AdTemplate adTemplate) {
        String ct = com.kwad.sdk.core.response.b.a.ct(e.eM(adTemplate));
        if (!TextUtils.isEmpty(ct)) {
            KSImageLoader.loadImage(this.es, ct, adTemplate);
        }
        this.bV.sendEmptyMessageAtTime(1, 500L);
    }

    public KsLiveEndAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KsLiveEndAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public KsLiveEndAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
