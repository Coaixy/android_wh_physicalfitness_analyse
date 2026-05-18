package com.miui.zeus.mimo.sdk;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class w7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DownloadButtonICP f6982a;

    public w7(DownloadButtonICP downloadButtonICP) {
        this.f6982a = downloadButtonICP;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        DownloadButtonICP downloadButtonICP = this.f6982a;
        if (downloadButtonICP.n != 1) {
            float f = (floatValue * 0.11f) + 0.89f;
            downloadButtonICP.setScaleX(f);
            this.f6982a.setScaleY(f);
        } else {
            downloadButtonICP.setPivotY(downloadButtonICP.getHeight());
            float f2 = (floatValue * 0.11f) + 0.89f;
            this.f6982a.setScaleY(f2);
            this.f6982a.b.setScaleX(f2);
        }
    }
}
