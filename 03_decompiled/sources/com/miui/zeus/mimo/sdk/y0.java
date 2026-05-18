package com.miui.zeus.mimo.sdk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.MimoBookmarkView;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class y0 extends a1 {
    public MimoBookmarkView w;
    public ImageICP x;

    public y0(Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.a1, com.miui.zeus.mimo.sdk.j0
    public void a(View view) {
        View view2;
        super.a(view);
        this.w = (MimoBookmarkView) view.findViewById(a0.H);
        if (this.k.getResources().getConfiguration().orientation == 2) {
            MimoMediaView mimoMediaView = new MimoMediaView(getContext());
            this.b = mimoMediaView;
            view2 = mimoMediaView;
        } else {
            findViewById(a0.B3).setVisibility(8);
            View inflate = LayoutInflater.from(getContext()).inflate(a0.p1, (ViewGroup) this, false);
            this.b = (MimoMediaView) inflate.findViewById(a0.J0);
            this.q = (i0) inflate.findViewById(a0.d1);
            view2 = inflate;
        }
        this.w.a(view2);
        this.x = (ImageICP) findViewById(a0.a0);
        this.w.setOutlineProvider(new o6(w8.a(getContext(), 14.5f)));
        this.w.setClipToOutline(true);
        this.b.setOutlineProvider(new o6(w8.a(getContext(), 14.5f)));
        this.b.setClipToOutline(true);
    }

    @Override // com.miui.zeus.mimo.sdk.a1, com.miui.zeus.mimo.sdk.j0
    public int getLayoutId() {
        return a0.m3;
    }

    @Override // com.miui.zeus.mimo.sdk.a1, com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        ObjectAnimator objectAnimator;
        float f;
        float f2;
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        this.w.setRecommendText(ijiami_1011.s.s.s.d(new byte[]{-123, -114, -66, -33, -12, -110, -121, -21, -102, -40, -70, -10}, "a549c7"));
        MimoBookmarkView mimoBookmarkView = this.w;
        mimoBookmarkView.f6925a.setPivotX(mimoBookmarkView.g);
        mimoBookmarkView.f6925a.setPivotY(mimoBookmarkView.h);
        mimoBookmarkView.b.setPivotX(mimoBookmarkView.g);
        mimoBookmarkView.b.setPivotY(mimoBookmarkView.h);
        if (mimoBookmarkView.getResources().getConfiguration().orientation == 2) {
            mimoBookmarkView.b.setPivotX(r6.getLayoutParams().width - mimoBookmarkView.g);
            objectAnimator = ObjectAnimator.ofFloat(mimoBookmarkView.f6925a, ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 19, 2, 12, 67, 92, 0, 17, 91, 95, 89, 62}, "facb00"), 0.0f, -w8.a(mimoBookmarkView.getContext(), 14.5f));
            objectAnimator.setDuration(1000L);
            objectAnimator.setInterpolator(new DecelerateInterpolator());
            f = 2.38f;
            f2 = -2.07f;
        } else {
            objectAnimator = null;
            f = 2.7f;
            f2 = -2.9f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mimoBookmarkView.f6925a, ijiami_1011.s.s.s.d(new byte[]{19, 92, 16, 81, Ascii.NAK, 81, 14, 11}, "a3d0a8"), 0.0f, f);
        ofFloat.setDuration(1000L);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mimoBookmarkView.b, ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 12, 69, 7, 16, 8, 14, 11}, "dc1fda"), 0.0f, f2);
        ofFloat2.setDuration(1000L);
        ofFloat2.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        if (objectAnimator != null) {
            animatorSet.playTogether(ofFloat, ofFloat2, objectAnimator);
        } else {
            animatorSet.playTogether(ofFloat, ofFloat2);
        }
        animatorSet.start();
        this.x.a(mimoAdInfo, r3Var, this);
        this.c.setTextColor(Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{Ascii.ESC, 15, 87, 84, 81, 2, 81, 85, 2}, "89ada2")));
    }
}
