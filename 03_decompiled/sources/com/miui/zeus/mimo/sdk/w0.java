package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class w0 extends j0 {
    public View o;

    public w0(Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.j0
    public void a(View view) {
        super.a(view);
        this.b.setPicStartCountDown(false);
        this.b.setBackgroundScaleType(ImageView.ScaleType.FIT_CENTER);
        this.b.setLooping(true);
        this.o = view.findViewById(a0.m1);
    }

    public void b(String str) {
        this.h.bringToFront();
    }

    @Override // com.miui.zeus.mimo.sdk.j0
    public int getLayoutId() {
        return a0.Q0;
    }

    @Override // com.miui.zeus.mimo.sdk.j0
    public ClickAreaType getVideoCLickAreaType() {
        return ClickAreaType.TYPE_VIDEO;
    }

    @Override // com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        SixElementsView sixElementsView;
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        this.b.a(activity.getResources().getConfiguration().orientation);
        String str = mimoAdInfo.K0;
        List<String> list = mimoAdInfo.L0;
        if (b.g(str) || list == null || list.isEmpty()) {
            return;
        }
        ImageICP imageICP = new ImageICP(getContext());
        imageICP.setClickAreaType(ClickAreaType.TYPE_MOD);
        String str2 = list.get(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(getContext(), 115.2f), w8.a(getContext(), 112.7f));
        if (b.a(str, ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 88, 9, Ascii.SYN, 35, 91, 6, 9, 87}, "f1ebb5"))) {
            imageICP.setScaleType(ImageView.ScaleType.FIT_XY);
            layoutParams.bottomMargin = w8.a(getContext(), 2.2f);
            layoutParams.addRule(8, this.b.getId());
            layoutParams.addRule(7, this.b.getId());
            ((RelativeLayout) this.b.getParent()).addView(imageICP, layoutParams);
            SixElementsView sixElementsView2 = this.c;
            if (sixElementsView2 != null) {
                sixElementsView2.bringToFront();
            }
        } else if (b.a(str, ijiami_1011.s.s.s.d(new byte[]{93, 92, 105, 7, 11, 81, 0, 11, 70}, "429be5"))) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(w8.a(getContext(), 90.0f), w8.a(getContext(), 90.0f));
            layoutParams2.bottomMargin = w8.a(getContext(), 2.2f);
            layoutParams2.addRule(5, this.b.getId());
            if (mimoAdInfo.p0.trim().contains(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 84, Ascii.SYN, 85, 6, 13, 41, 10, SignedBytes.MAX_POWER_OF_TWO, 89, 77, 9, 15, 67, 5, 92, 34, 84}, "a7d0cc")) || mimoAdInfo.p0.trim().contains(ijiami_1011.s.s.s.d(new byte[]{74, 83, 69, 4, 3, 90, 55, 0, SignedBytes.MAX_POWER_OF_TWO, 68, 94, 5, 88, 92, 118, 86}, "907af4")) || (sixElementsView = this.c) == null) {
                layoutParams2.addRule(15);
            } else {
                layoutParams2.addRule(2, sixElementsView.getId());
            }
            ((RelativeLayout) this.b.getParent()).addView(imageICP, layoutParams2);
        } else if (b.a(str, ijiami_1011.s.s.s.d(new byte[]{13, 70, 67, 98, 83, 15, 5, 4, 92, 68}, "b3726a"))) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(6, getId());
            layoutParams3.addRule(8, getId());
            layoutParams3.addRule(21);
            RootICP rootICP = new RootICP(getContext());
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(w8.a(getContext(), 70.0f), w8.a(getContext(), 70.0f));
            layoutParams4.gravity = 17;
            layoutParams3.rightMargin = w8.a(getContext(), -20.0f);
            rootICP.addView(imageICP, layoutParams4);
            ((RelativeLayout) getParent()).addView(rootICP, layoutParams3);
        }
        b(str);
        imageICP.a(str2, this.j);
    }

    public w0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.miui.zeus.mimo.sdk.j0
    public void a(MimoAdInfo mimoAdInfo) {
        super.a(mimoAdInfo);
    }
}
