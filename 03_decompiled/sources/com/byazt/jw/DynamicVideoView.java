package com.byazt.jw;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.ft.dm;

@com.byazt.od.st(st = {0, 1, 54, 537})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicVideoView extends DynamicBaseWidgetImp implements com.byazt.ez.eb {
    public boolean g;
    public FrameLayout ix;
    public TextView st;

    public DynamicVideoView(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        this.g = false;
        View view = new View(context);
        this.ek = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.st = new TextView(context);
        this.ix = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.byazt.qh.dm.st(context, 40.0f), (int) com.byazt.qh.dm.st(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.st.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.st.setBackground(gradientDrawable);
        this.st.setTextSize(10.0f);
        this.st.setGravity(17);
        this.st.setTextColor(-1);
        this.st.setVisibility(8);
        if (com.byazt.xf.k.st()) {
            addView(this.ix, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.st);
        addView(this.ek, getWidgetLayoutParams());
        if (!com.byazt.xf.k.st()) {
            addView(this.ix, getWidgetLayoutParams());
        }
        dynamicRootView.l = this.ix;
        dynamicRootView.setVideoListener(this);
    }

    private void l(View view) {
        if (view == this.st || view == ((DynamicBaseWidgetImp) this).q) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.byazt.ez.st.re)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            l(viewGroup.getChildAt(i));
            i++;
        }
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        double d = 0.0d;
        double d2 = 0.0d;
        for (dm dmVar = this.t; dmVar != null; dmVar = dmVar.sl()) {
            d2 = (d2 + dmVar.re()) - dmVar.k();
            d = (d + dmVar.mi()) - dmVar.eb();
        }
        try {
            float f = (float) d2;
            int st = (int) com.byazt.qh.dm.st(getContext(), f);
            int st2 = (int) com.byazt.qh.dm.st(getContext(), f + this.eb);
            if (com.byazt.qh.l.st(getContext())) {
                int dynamicWidth = ((DynamicRoot) this.ax.getChildAt(0)).getDynamicWidth();
                int i = dynamicWidth - st2;
                st2 = dynamicWidth - st;
                st = i;
            }
            if ("open_ad".equals(this.ax.getRenderRequest().re())) {
                this.ax.l = this.ix;
            } else {
                float f2 = (float) d;
                ((DynamicRoot) this.ax.getChildAt(0)).st.update(st, (int) com.byazt.qh.dm.st(getContext(), f2), st2, (int) com.byazt.qh.dm.st(getContext(), f2 + this.re));
            }
        } catch (Exception unused) {
        }
        this.ax.st(d2, d, this.eb, this.re, this.sl.ek());
        return true;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public boolean k() {
        return true;
    }

    @Override // com.byazt.ez.eb
    public void setTimeUpdate(int i) {
        if (!this.t.m().eb().or() || i <= 0 || this.g) {
            this.g = true;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                l(getChildAt(i2));
            }
            this.st.setVisibility(8);
            return;
        }
        String str = (i >= 60 ? "0" + (i / 60) : "00") + ":";
        int i3 = i % 60;
        this.st.setText(i3 > 9 ? str + i3 : str + "0" + i3);
        this.st.setVisibility(0);
    }
}
