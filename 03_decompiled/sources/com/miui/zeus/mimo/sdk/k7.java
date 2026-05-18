package com.miui.zeus.mimo.sdk;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.j7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class k7 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j7 f6778a;

    public k7(j7 j7Var) {
        this.f6778a = j7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        ImageView imageView;
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        for (int i = 0; i < this.f6778a.f.size(); i++) {
            j7.b bVar = this.f6778a.f.get(i);
            if (bVar != null && bVar.f6768a != null) {
                int i2 = bVar.d + intValue;
                if (bVar.e + i2 >= 0 && i2 <= this.f6778a.b && (imageView = bVar.b) != null) {
                    imageView.setVisibility(0);
                    imageView.setTranslationX(bVar.c);
                    imageView.setTranslationY(i2);
                }
            }
        }
    }
}
