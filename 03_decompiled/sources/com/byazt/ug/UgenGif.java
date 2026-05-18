package com.byazt.ug;

import android.content.Context;
import com.byazt.gnl.k;
import com.byazt.zp.GifView;

@com.byazt.od.st(st = {0, 1, 893, 894})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UgenGif extends GifView {
    public k st;

    public UgenGif(Context context) {
        super(context);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.re();
        }
    }

    @Override // com.byazt.zp.GifView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(i, i2, i3, i4);
        }
    }

    @Override // com.byazt.zp.GifView, android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k kVar = this.st;
        if (kVar != null) {
            kVar.l();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    public void st(k kVar) {
        this.st = kVar;
    }
}
