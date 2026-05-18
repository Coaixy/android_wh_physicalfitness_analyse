package com.kwad.components.ad.reward.n;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.google.android.exoplayer2.ExoPlayer;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.br;
import com.kwad.sdk.utils.by;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l extends s implements View.OnClickListener {
    private ImageView DC;
    private TextView DD;
    private View DE;
    private Set<ImageView> DF = new HashSet();
    private TextView DG;
    private Animator DH;
    private TextView fB;
    private TextView fC;
    private TextView fD;
    private ImageView ir;
    private com.kwad.components.ad.reward.g tM;

    public l(com.kwad.components.ad.reward.g gVar) {
        this.tM = gVar;
    }

    private void initView() {
        ViewGroup viewGroup = this.wu;
        if (viewGroup == null) {
            return;
        }
        this.DD = (TextView) viewGroup.findViewById(R.id.ksad_reward_live_subscribe_badge);
        this.DC = (ImageView) this.wu.findViewById(R.id.ksad_reward_live_subscribe_kwai_logo);
        this.ir = (ImageView) this.wu.findViewById(R.id.ksad_reward_live_subscribe_icon);
        this.fB = (TextView) this.wu.findViewById(R.id.ksad_reward_live_subscribe_name);
        this.fC = (TextView) this.wu.findViewById(R.id.ksad_reward_live_subscribe_desc);
        this.fD = (TextView) this.wu.findViewById(R.id.ksad_reward_live_subscribe_btn_follow);
        this.DE = this.wu.findViewById(R.id.ksad_reward_live_subscribe_follower_area);
        ImageView imageView = (ImageView) this.wu.findViewById(R.id.ksad_reward_live_subscribe_follower_icon1);
        ImageView imageView2 = (ImageView) this.wu.findViewById(R.id.ksad_reward_live_subscribe_follower_icon2);
        ImageView imageView3 = (ImageView) this.wu.findViewById(R.id.ksad_reward_live_subscribe_follower_icon3);
        this.DF.add(imageView);
        this.DF.add(imageView2);
        this.DF.add(imageView3);
        this.DG = (TextView) this.wu.findViewById(R.id.ksad_reward_live_subscribe_count);
        this.wu.setOnClickListener(this);
        this.fD.setOnClickListener(this);
    }

    private void lB() {
        this.DD.postDelayed(new bi() { // from class: com.kwad.components.ad.reward.n.l.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                l lVar = l.this;
                lVar.DH = l.a(lVar, lVar.DD, 100L, 8.0f);
                l.this.DH.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.n.l.1.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (l.this.DH != null) {
                            l.this.DH.start();
                        }
                    }
                });
                l.this.DH.start();
            }
        }, 500L);
    }

    private void lC() {
        by.runOnUiThreadDelay(new bi() { // from class: com.kwad.components.ad.reward.n.l.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                l lVar = l.this;
                l.a(lVar, lVar.DE).start();
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    private static Animator t(View view) {
        Interpolator create = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", view.getResources().getDimension(R.dimen.ksad_live_subscribe_card_count_area_trans_y)).setDuration(250L);
        duration.setInterpolator(create);
        return duration;
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void ad(boolean z) {
        super.ad(z);
        Context context = this.wu.getContext();
        if (as.VD()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.wu.getLayoutParams();
        layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.ksad_live_subscribe_card_width_horizontal);
        this.wu.setLayoutParams(layoutParams);
    }

    public final void j(ViewGroup viewGroup) {
        super.a(viewGroup, R.id.ksad_reward_live_subscribe_stub, R.id.ksad_reward_live_subscribe_root);
        initView();
    }

    public final void lA() {
        lB();
        lC();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.fD)) {
            this.tM.a(1, view.getContext(), 29, 1);
        } else if (view.equals(this.wu)) {
            this.tM.a(1, view.getContext(), 53, 2);
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void onUnbind() {
        super.onUnbind();
        Animator animator = this.DH;
        if (animator != null) {
            animator.cancel();
            this.DH = null;
        }
    }

    public static /* synthetic */ Animator a(l lVar, View view) {
        return t(view);
    }

    public static /* synthetic */ Animator a(l lVar, View view, long j, float f) {
        return a(view, 100L, 8.0f);
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void a(r rVar) {
        super.a(rVar);
        AdTemplate adTemplate = rVar.getAdTemplate();
        if (adTemplate != null) {
            a(com.kwad.components.ad.reward.model.a.S(adTemplate));
        }
    }

    private void a(com.kwad.components.ad.reward.model.a aVar) {
        this.fB.setText(aVar.getTitle());
        this.fC.setText(aVar.iy());
        this.fD.setText(aVar.iv());
        String hv = aVar.hv();
        Drawable drawable = this.ir.getResources().getDrawable(R.drawable.ksad_ic_default_user_avatar);
        KSImageLoader.loadCircleIcon(this.ir, hv, drawable);
        String aE = com.kwad.components.ad.e.b.aE();
        if (!br.isNullString(aE)) {
            KSImageLoader.loadImage(this.DC, aE, aVar.ip());
        }
        if (aVar.iw()) {
            this.DE.setVisibility(0);
            String iu = aVar.iu();
            if (!TextUtils.isEmpty(iu)) {
                this.DG.setText(String.format("%s已预约直播", iu));
            }
            if (aVar.ix() != null) {
                List<String> ix = aVar.ix();
                int i = 0;
                for (ImageView imageView : this.DF) {
                    if (i < ix.size()) {
                        imageView.setVisibility(0);
                        KSImageLoader.loadCircleIcon(imageView, ix.get(i), drawable);
                    }
                    i++;
                }
                return;
            }
            return;
        }
        this.DE.setVisibility(8);
    }

    private static Animator a(View view, long j, float f) {
        if (view == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Interpolator create = PathInterpolatorCompat.create(0.22f, 0.59f, 0.36f, 1.0f);
        view.setPivotX(0.0f);
        view.setPivotY(view.getHeight());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f);
        ofFloat.setDuration(100L);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "rotation", 0.0f, f).setDuration(j);
        float f2 = -f;
        long j2 = j * 2;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "rotation", f, f2).setDuration(j2);
        duration2.setInterpolator(create);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "rotation", f2, f).setDuration(j2);
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(view, "rotation", f, f2).setDuration(j2);
        duration4.setInterpolator(create);
        animatorSet.playSequentially(ofFloat, duration, duration2, duration3, duration4, ObjectAnimator.ofFloat(view, "rotation", f2, 0.0f).setDuration(j));
        return animatorSet;
    }
}
