package com.kwad.components.ad.reward.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.ad.reward.n.d;
import com.kwad.components.ad.reward.n.r;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.CouponInfo;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.wrapper.m;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends d implements View.OnClickListener {
    private TextView fC;
    private TextView ku;
    private final ViewGroup mRootContainer;
    private int[] uj;
    private View uk;
    private ImageView ul;
    private TextView um;
    private Button un;

    @Nullable
    private b uo;

    /* renamed from: com.kwad.components.ad.reward.b.a$1, reason: invalid class name */
    public class AnonymousClass1 extends bi {
        final /* synthetic */ r up;
        final /* synthetic */ long uq;

        public AnonymousClass1(r rVar, long j) {
            this.up = rVar;
            this.uq = j;
        }

        @Override // com.kwad.sdk.utils.bi
        public final void doTask() {
            a aVar = a.this;
            final Animator a2 = a.a(aVar, aVar.uk);
            a2.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.b.a.1.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    a2.removeListener(this);
                    com.kwad.sdk.core.adlog.c.b(AnonymousClass1.this.up.getAdTemplate(), 169, (JSONObject) null);
                    a aVar2 = a.this;
                    a.a(aVar2, aVar2.ul, AnonymousClass1.this.uq).start();
                    by.a(new Runnable() { // from class: com.kwad.components.ad.reward.b.a.1.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.hX();
                        }
                    }, null, AnonymousClass1.this.uq);
                }
            });
            a2.start();
        }
    }

    public interface b {
        void ia();

        void ib();
    }

    public a(Context context, @Nullable ViewGroup viewGroup, @Nullable int[] iArr) {
        this.uj = iArr;
        ViewGroup viewGroup2 = (ViewGroup) m.a(context, R.layout.ksad_reward_coupon_dialog, viewGroup, false);
        this.mRootContainer = viewGroup2;
        f(viewGroup2);
    }

    public static /* synthetic */ Animator a(a aVar, View view) {
        return o(view);
    }

    private void f(ViewGroup viewGroup) {
        this.uk = viewGroup.findViewById(R.id.ksad_coupon_dialog_card);
        this.ul = (ImageView) viewGroup.findViewById(R.id.ksad_coupon_dialog_bg);
        this.ku = (TextView) viewGroup.findViewById(R.id.ksad_coupon_dialog_title);
        this.um = (TextView) viewGroup.findViewById(R.id.ksad_coupon_dialog_content);
        this.fC = (TextView) viewGroup.findViewById(R.id.ksad_coupon_dialog_desc);
        Button button = (Button) viewGroup.findViewById(R.id.ksad_coupon_dialog_btn_action);
        this.un = button;
        button.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hX() {
        final Animator p = p(this.uk);
        p.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.b.a.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                p.removeListener(this);
                if (a.this.uo != null) {
                    a.this.uo.ib();
                }
            }
        });
        p.start();
    }

    private static Animator o(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        return animatorSet;
    }

    private Animator p(View view) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        int[] M;
        Interpolator create = PathInterpolatorCompat.create(0.89f, 0.02f, 0.72f, 1.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f);
        ofFloat.setInterpolator(create);
        ofFloat2.setInterpolator(create);
        int[] iArr = this.uj;
        if (iArr == null || iArr.length < 2 || (M = com.kwad.sdk.c.a.a.M(view)) == null) {
            objectAnimator = null;
            objectAnimator2 = null;
        } else {
            Interpolator create2 = PathInterpolatorCompat.create(0.33f, 0.0f, 0.83f, 1.0f);
            objectAnimator = ObjectAnimator.ofFloat(view, "translationX", this.uj[0] - M[0]);
            objectAnimator2 = ObjectAnimator.ofFloat(view, "translationY", this.uj[1] - M[1]);
            objectAnimator.setInterpolator(create2);
            objectAnimator2.setInterpolator(create2);
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f);
        ofFloat3.setDuration(200L);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        ofFloat4.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(ofFloat3, ofFloat4);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(500L);
        if (objectAnimator != null) {
            animatorSet2.playTogether(ofFloat, ofFloat2, animatorSet, objectAnimator, objectAnimator2);
        } else {
            animatorSet2.playTogether(ofFloat, ofFloat2, animatorSet);
        }
        return animatorSet2;
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final ViewGroup hW() {
        return this.mRootContainer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b bVar;
        if (!view.equals(this.un) || (bVar = this.uo) == null) {
            return;
        }
        bVar.ia();
    }

    public static /* synthetic */ Animator a(a aVar, ImageView imageView, long j) {
        return a(imageView, j);
    }

    public final void a(@Nullable b bVar) {
        this.uo = bVar;
    }

    /* renamed from: com.kwad.components.ad.reward.b.a$a, reason: collision with other inner class name */
    public static class C0668a {
        private CharSequence title;
        private CharSequence uw;
        private CharSequence ux;
        private CharSequence uy;

        private C0668a(@NonNull CouponInfo couponInfo) {
            this.title = couponInfo.displayTitle;
            this.uw = couponInfo.displayValue;
            if (TextUtils.isEmpty(couponInfo.displayBase)) {
                this.ux = "";
            } else {
                this.ux = String.format("满%s可用", couponInfo.displayBase);
            }
            this.uy = couponInfo.displayActionWords;
        }

        @Nullable
        private static C0668a a(CouponInfo couponInfo) {
            if (couponInfo == null) {
                return null;
            }
            return new C0668a(couponInfo);
        }

        public final CharSequence Q(Context context) {
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(R.dimen.ksad_coupon_dialog_value_prefix_text_size));
            SpannableString spannableString = new SpannableString("¥" + ((Object) this.uw));
            spannableString.setSpan(absoluteSizeSpan, 0, 1, 17);
            return spannableString;
        }

        public final CharSequence getTitle() {
            return this.title;
        }

        public final CharSequence hY() {
            return this.ux;
        }

        public final CharSequence hZ() {
            return this.uy;
        }

        @Nullable
        public static C0668a Q(AdTemplate adTemplate) {
            List<CouponInfo> list;
            AdProductInfo da = com.kwad.sdk.core.response.b.a.da(e.eM(adTemplate));
            if (da == null || (list = da.couponList) == null || list.size() <= 0) {
                return null;
            }
            return a(da.couponList.get(0));
        }
    }

    @Override // com.kwad.components.ad.reward.n.d
    public final void a(r rVar) {
        super.a(rVar);
        a(C0668a.Q(rVar.getAdTemplate()));
        this.mRootContainer.post(new AnonymousClass1(rVar, com.kwad.components.ad.reward.a.b.hP()));
    }

    private void a(C0668a c0668a) {
        if (c0668a == null) {
            return;
        }
        TextView textView = this.ku;
        if (textView != null) {
            textView.setText(c0668a.getTitle());
        }
        TextView textView2 = this.um;
        if (textView2 != null) {
            textView2.setText(c0668a.Q(this.mRootContainer.getContext()));
        }
        TextView textView3 = this.fC;
        if (textView3 != null) {
            textView3.setText(c0668a.hY());
        }
        Button button = this.un;
        if (button != null) {
            button.setText(c0668a.hZ());
        }
    }

    private static Animator a(ImageView imageView, long j) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "alpha", imageView.getAlpha(), 0.0f);
        ofFloat.setDuration(j);
        return ofFloat;
    }
}
