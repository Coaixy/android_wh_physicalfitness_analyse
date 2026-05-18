package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class x0 extends w0 {
    public x0(Context context, AttributeSet attributeSet) {
        this(context, null, 0);
    }

    @Override // com.miui.zeus.mimo.sdk.w0, com.miui.zeus.mimo.sdk.j0
    public void a(View view) {
        super.a(view);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(getContext(), 27.0f), w8.a(getContext(), 27.0f));
        layoutParams.addRule(21);
        layoutParams.topMargin = w8.a(getContext(), 10.0f);
        layoutParams.setMarginEnd(w8.a(getContext(), 10.0f));
        this.h.setStyle(5);
        this.h.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(w8.a(getContext(), 27.0f), w8.a(getContext(), 27.0f));
        layoutParams2.addRule(20);
        layoutParams2.topMargin = w8.a(getContext(), 10.0f);
        layoutParams2.setMarginStart(w8.a(getContext(), 10.0f));
        this.f6755a.setLayoutParams(layoutParams2);
    }

    @Override // com.miui.zeus.mimo.sdk.w0, com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        RelativeLayout.LayoutParams layoutParams;
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        this.o.setVisibility(0);
        View view = this.n;
        if (view != null) {
            view.setVisibility(8);
        }
        if (mimoAdInfo.y() && (layoutParams = (RelativeLayout.LayoutParams) this.o.getLayoutParams()) != null) {
            layoutParams.bottomMargin = w8.a(getContext(), 2.2f);
            this.o.setLayoutParams(layoutParams);
        }
        this.c.setTextColor(Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 14, 8, 39, 114, 117, 39, 35, 116}, "671a43")));
        if (activity.getResources().getConfiguration().orientation == 2) {
            this.c.setVisibility(8);
        }
        setOutlineProvider(new o6(w8.a(getContext(), 14.5f)));
        setClipToOutline(true);
        this.b.setOutlineProvider(new o6(w8.a(getContext(), 14.5f)));
        this.b.setClipToOutline(true);
        if (activity.getResources().getConfiguration().orientation == 1 && !mimoAdInfo.I.equals(ijiami_1011.s.s.s.d(new byte[]{71, 92, 75, 16, 95, 6, 0, 9}, "199d6e"))) {
            if (this.b.getVideoLayout().getVisibility() == 0) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams2.topMargin = w8.a(getContext(), 145.0f);
                this.b.getVideoLayout().setLayoutParams(layoutParams2);
            }
            if (this.b.getBackgroundImageView().getVisibility() == 0) {
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams3.topMargin = w8.a(getContext(), 145.0f);
                this.b.getBackgroundImageView().setLayoutParams(layoutParams3);
            }
        }
        if (this.b.getVideoLayout().getVisibility() == 0) {
            ProgressBar progressBar = new ProgressBar(getContext(), null, android.R.attr.progressBarStyleHorizontal);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, w8.a(getContext(), 2.2f));
            layoutParams4.addRule(12);
            progressBar.setLayoutParams(layoutParams4);
            progressBar.setIndeterminate(false);
            progressBar.setMax(100);
            progressBar.setProgressDrawable(ContextCompat.getDrawable(getContext(), a0.W1));
            ((RelativeLayout) findViewById(a0.N4)).addView(progressBar);
            this.b.setCustomProgressView(progressBar);
        }
    }

    public x0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.miui.zeus.mimo.sdk.w0, com.miui.zeus.mimo.sdk.j0
    public void a(MimoAdInfo mimoAdInfo) {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(a0.N4);
        if (relativeLayout != null) {
            relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
