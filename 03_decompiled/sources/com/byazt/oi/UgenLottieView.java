package com.byazt.oi;

import android.content.Context;
import com.byazt.gnl.k;
import com.byazt.ya.LottieAnimationView;

@com.byazt.od.st(st = {0, 1, 19, 1918})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UgenLottieView extends LottieAnimationView {
    public k st;

    public UgenLottieView(Context context) {
        super(context);
    }

    @Override // com.byazt.ya.LottieAnimationView, android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // com.byazt.ya.LottieAnimationView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.re();
        }
    }

    public void st(k kVar) {
        this.st = kVar;
    }
}
