package com.kwad.components.ad.reward.n;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.ad.widget.KsPriceView;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.core.widget.KsStyledTextButton;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.CouponInfo;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i extends d implements View.OnClickListener {
    private ViewGroup CZ;

    @Nullable
    private KsPriceView Da;

    @Nullable
    private TextView Db;

    @Nullable
    private KsStyledTextButton Dc;

    @Nullable
    private TextView Dd;

    @Nullable
    private TextView De;

    @Nullable
    private View Df;

    @Nullable
    private ImageView Dg;

    @Nullable
    private TextView fC;

    @Nullable
    private TextView ku;

    @Nullable
    private KsLogoView mLogoView;

    @Nullable
    private KSCornerImageView nX;
    private com.kwad.components.ad.reward.g tM;
    private ViewGroup wu;

    public static class a {
        private String Dq;

        @Nullable
        private String Dr;
        private String Ds;
        private String Dt;
        private String nC;
        private String rating;
        private String title;
        private String tw;
        private String tx;
        private String vr;

        private a() {
        }

        private void R(String str) {
            this.vr = str;
        }

        public static a ac(AdTemplate adTemplate) {
            CouponInfo firstCouponList;
            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
            AdProductInfo da = com.kwad.sdk.core.response.b.a.da(eM);
            a aVar = new a();
            String name = da.getName();
            aVar.title = name;
            if (TextUtils.isEmpty(name)) {
                aVar.title = com.kwad.sdk.core.response.b.a.aB(eM);
            }
            aVar.Ds = com.kwad.sdk.core.response.b.a.aI(eM);
            aVar.tw = da.getIcon();
            aVar.tx = com.kwad.sdk.core.response.b.a.ay(eM);
            aVar.Dq = da.getPrice();
            aVar.nC = da.getOriginPrice();
            aVar.Dt = da.getVolume();
            aVar.rating = da.getRating();
            if (!da.isCouponListEmpty() && (firstCouponList = da.getFirstCouponList()) != null) {
                aVar.Dr = CouponInfo.jinniuFormatCoupon(firstCouponList);
                aVar.R(firstCouponList.getFormattedJinniuPrefix());
            }
            return aVar;
        }

        public final String eD() {
            return this.nC;
        }

        public final String getRating() {
            return this.rating;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String hv() {
            return this.tw;
        }

        public final String hw() {
            return this.tx;
        }

        public final String io() {
            return this.vr;
        }

        public final String lw() {
            return this.Dq;
        }

        public final String lx() {
            return this.Dr;
        }

        public final String ly() {
            return this.Ds;
        }

        public final String lz() {
            return this.Dt;
        }
    }

    public i(com.kwad.components.ad.reward.g gVar, ViewGroup viewGroup, KsLogoView ksLogoView) {
        this.tM = gVar;
        this.mLogoView = ksLogoView;
        this.CZ = viewGroup;
        initView();
    }

    public static /* synthetic */ Animator a(i iVar, View view, float f) {
        return a(view, f);
    }

    private void initView() {
        this.wu = (ViewGroup) this.CZ.findViewById(R.id.ksad_reward_jinniu_root);
        this.nX = (KSCornerImageView) this.CZ.findViewById(R.id.ksad_reward_jinniu_icon);
        this.ku = (TextView) this.CZ.findViewById(R.id.ksad_reward_jinniu_title);
        this.fC = (TextView) this.CZ.findViewById(R.id.ksad_reward_jinniu_desc);
        this.Da = (KsPriceView) this.CZ.findViewById(R.id.ksad_reward_jinniu_price);
        this.Db = (TextView) this.CZ.findViewById(R.id.ksad_reward_jinniu_right_label);
        this.Dc = (KsStyledTextButton) this.CZ.findViewById(R.id.ksad_reward_jinniu_btn_buy);
        this.Dg = (ImageView) this.CZ.findViewById(R.id.ksad_reward_jinniu_light_sweep);
        this.Df = this.CZ.findViewById(R.id.ksad_reward_jinniu_coupon_layout);
        this.Dd = (TextView) this.CZ.findViewById(R.id.ksad_reward_jinniu_coupon);
        this.De = (TextView) this.CZ.findViewById(R.id.ksad_reward_jinniu_coupon_prefix);
        this.wu.setOnClickListener(this);
        KsStyledTextButton ksStyledTextButton = this.Dc;
        if (ksStyledTextButton != null) {
            ksStyledTextButton.setOnClickListener(this);
        }
        Context context = this.wu.getContext();
        if (as.VD()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.wu.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = context.getResources().getDimensionPixelSize(R.dimen.ksad_reward_follow_card_width_horizontal);
            this.wu.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final ViewGroup hW() {
        return this.wu;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.wu)) {
            this.tM.a(1, view.getContext(), 118, 2);
        } else if (view.equals(this.Dc)) {
            this.tM.a(1, view.getContext(), 1, 1);
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void a(r rVar) {
        super.a(rVar);
        if (rVar == null) {
            return;
        }
        a(rVar.getAdTemplate(), a.ac(rVar.getAdTemplate()));
        ViewGroup viewGroup = this.wu;
        if (viewGroup != null) {
            viewGroup.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.n.i.1
                @Override // java.lang.Runnable
                public final void run() {
                    i iVar = i.this;
                    Animator a2 = iVar.a(iVar.wu, i.this.Dc, i.this.mLogoView);
                    if (a2 != null) {
                        a2.start();
                    }
                }
            }, 3000L);
            this.wu.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.n.i.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (i.this.Dc == null || i.this.Dc.getWidth() == 0) {
                        return;
                    }
                    float width = i.this.Dc.getWidth();
                    i iVar = i.this;
                    final Animator a2 = i.a(iVar, iVar.Dg, width);
                    if (a2 != null) {
                        a2.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.n.i.2.1
                            private int Di = 1;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                super.onAnimationEnd(animator);
                                if (this.Di >= 3) {
                                    return;
                                }
                                a2.start();
                                this.Di++;
                            }
                        });
                        a2.start();
                    }
                }
            }, 5000L);
        }
    }

    private void a(AdTemplate adTemplate, a aVar) {
        if (aVar == null) {
            return;
        }
        KSImageLoader.loadAppIcon(this.nX, aVar.hv(), adTemplate, 4);
        TextView textView = this.ku;
        if (textView != null) {
            textView.setText(aVar.getTitle());
        }
        TextView textView2 = this.fC;
        if (textView2 != null) {
            textView2.setText(aVar.hw());
        }
        KsPriceView ksPriceView = this.Da;
        if (ksPriceView != null) {
            int dimensionPixelSize = ksPriceView.getResources().getDimensionPixelSize(R.dimen.ksad_reward_jinniu_end_origin_text_size);
            this.Da.getConfig().au(dimensionPixelSize).aw(dimensionPixelSize).av(this.Da.getResources().getColor(R.color.ksad_jinniu_end_origin_color));
            this.Da.d(aVar.lw(), aVar.eD(), true);
        }
        if (this.Db != null) {
            if (!TextUtils.isEmpty(aVar.lz())) {
                this.Db.setText(aVar.lz());
            } else if (!TextUtils.isEmpty(aVar.getRating())) {
                this.Db.setText(aVar.getRating());
            } else {
                this.Db.setVisibility(8);
            }
        }
        if (this.Dd != null && !TextUtils.isEmpty(aVar.lx())) {
            this.Dd.setText(aVar.lx());
        }
        if (this.Dc != null && !TextUtils.isEmpty(aVar.ly())) {
            this.Dc.setText(aVar.ly());
        }
        int i = TextUtils.isEmpty(aVar.lx()) ? 8 : 0;
        View view = this.Df;
        if (view != null) {
            view.setVisibility(i);
        }
        if (this.De == null || TextUtils.isEmpty(aVar.io())) {
            return;
        }
        this.De.setText(aVar.io());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Animator a(final View view, View view2, final View view3) {
        final int height = view.getHeight();
        if (height <= 0 || view.getLayoutParams() == null) {
            return null;
        }
        Interpolator create = PathInterpolatorCompat.create(0.51f, 0.0f, 0.67f, 1.0f);
        ValueAnimator duration = ValueAnimator.ofInt(height, view.getResources().getDimensionPixelSize(R.dimen.ksad_reward_jinniu_card_height_full)).setDuration(500L);
        duration.setInterpolator(create);
        view.getContext();
        if (as.VD() && view3 != null && (view3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            final int i = marginLayoutParams.bottomMargin;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.n.i.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    int i2 = intValue - height;
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                    marginLayoutParams2.bottomMargin = i + i2;
                    view3.setLayoutParams(marginLayoutParams2);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = intValue;
                        view.setLayoutParams(layoutParams);
                    }
                }
            });
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 0.0f).setDuration(200L);
        Interpolator create2 = PathInterpolatorCompat.create(0.86f, 0.0f, 0.83f, 1.0f);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f).setDuration(300L);
        duration3.setInterpolator(create2);
        animatorSet.playSequentially(duration2, duration3);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(duration, animatorSet);
        return animatorSet2;
    }

    @Nullable
    private static Animator a(View view, float f) {
        if (view == null || view.getWidth() <= 0) {
            return null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationX", view.getResources().getDimension(R.dimen.ksad_jinniu_light_sweep_width) + f).setDuration(1000L);
        duration.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f).setDuration(1000L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2);
        return animatorSet;
    }
}
