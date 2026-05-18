package com.jd.ad.sdk.banner.jad_b_an;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.jd.ad.sdk.mdt.servicemediator.JADMediator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_b_dq implements View.OnTouchListener {
    public final /* synthetic */ View jad_b_an;
    public final /* synthetic */ com.jd.ad.sdk.banner.jad_b_bo jad_b_bo;

    public jad_b_dq(com.jd.ad.sdk.banner.jad_b_bo jad_b_boVar, View view) {
        this.jad_b_bo = jad_b_boVar;
        this.jad_b_an = view;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        JADMediator.getInstance().getTouchService().onViewTouch(this.jad_b_an, motionEvent, this.jad_b_bo.jad_b_dq);
        return false;
    }
}
